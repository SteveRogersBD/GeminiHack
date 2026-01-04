package com.example.caloriechase;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class Map3DExperimentActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private FusedLocationProviderClient fusedLocationClient;
    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1;
    
    private SeekBar tiltSeekBar;
    private SeekBar headingSeekBar;
    private SeekBar zoomSeekBar;
    private TextView tiltValueText;
    private TextView headingValueText;
    private TextView zoomValueText;
    private MaterialButton toggleModeButton;
    private MaterialButton flyToButton;
    private MaterialButton mapTypeButton;
    private FloatingActionButton myLocationButton;
    
    private boolean is3DEnabled = true;
    private int currentMapType = GoogleMap.MAP_TYPE_HYBRID; // Start with hybrid
    private float currentTilt = 60f;
    private float currentHeading = 0f;
    private float currentZoom = 18f;
    private LatLng currentLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map_3d_experiment);
        
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        
        // Initialize UI components
        tiltSeekBar = findViewById(R.id.tiltSeekBar);
        headingSeekBar = findViewById(R.id.headingSeekBar);
        zoomSeekBar = findViewById(R.id.zoomSeekBar);
        tiltValueText = findViewById(R.id.tiltValueText);
        headingValueText = findViewById(R.id.headingValueText);
        zoomValueText = findViewById(R.id.zoomValueText);
        toggleModeButton = findViewById(R.id.toggleModeButton);
        flyToButton = findViewById(R.id.flyToButton);
        mapTypeButton = findViewById(R.id.mapTypeButton);
        myLocationButton = findViewById(R.id.myLocationButton);
        
        // Setup seekbars
        setupSeekBars();
        
        // Setup buttons
        toggleModeButton.setOnClickListener(v -> toggle3DMode());
        flyToButton.setOnClickListener(v -> flyToLocation());
        mapTypeButton.setOnClickListener(v -> cycleMapType());
        myLocationButton.setOnClickListener(v -> moveToCurrentLocation());
        
        // Initialize map
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    private void setupSeekBars() {
        // Tilt SeekBar (0-90 degrees)
        tiltSeekBar.setMax(90);
        tiltSeekBar.setProgress(60);
        tiltValueText.setText("60°");
        
        tiltSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentTilt = progress;
                tiltValueText.setText(progress + "°");
                if (mMap != null && currentLocation != null) {
                    updateCamera(false);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        // Heading SeekBar (0-360 degrees)
        headingSeekBar.setMax(360);
        headingSeekBar.setProgress(0);
        headingValueText.setText("0°");
        
        headingSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentHeading = progress;
                headingValueText.setText(progress + "°");
                if (mMap != null && currentLocation != null) {
                    updateCamera(false);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        // Zoom SeekBar (15-21)
        zoomSeekBar.setMax(60); // 15-21 = 6 levels * 10
        zoomSeekBar.setProgress(30); // 18 default
        zoomValueText.setText("18");
        
        zoomSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                currentZoom = 15f + (progress / 10f);
                zoomValueText.setText(String.format("%.1f", currentZoom));
                if (mMap != null && currentLocation != null) {
                    updateCamera(false);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        
        // Enable 3D buildings
        mMap.setBuildingsEnabled(true);
        mMap.setIndoorEnabled(true);
        
        // Use HYBRID mode for realistic satellite imagery with labels
        mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
        
        // DON'T apply dark theme - use real colors from satellite imagery
        // This makes buildings look more realistic with actual textures
        
        // Enable gestures
        mMap.getUiSettings().setZoomControlsEnabled(false);
        mMap.getUiSettings().setMyLocationButtonEnabled(false);
        mMap.getUiSettings().setCompassEnabled(true);
        mMap.getUiSettings().setRotateGesturesEnabled(true);
        mMap.getUiSettings().setTiltGesturesEnabled(true);
        
        Toast.makeText(this, "🎮 Realistic 3D Map Ready!", Toast.LENGTH_LONG).show();
        
        // Enable location if permission granted
        enableMyLocation();
    }

    private void enableMyLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST_CODE);
            return;
        }
        
        mMap.setMyLocationEnabled(true);
        
        // Get current location and move camera
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        currentLocation = new LatLng(location.getLatitude(), location.getLongitude());
                        updateCamera(true);
                    } else {
                        // Default to Empire State Building (iconic 3D location)
                        currentLocation = new LatLng(40.748817, -73.985428);
                        updateCamera(true);
                        Toast.makeText(this, "Using Empire State Building as demo", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateCamera(boolean animate) {
        if (mMap == null || currentLocation == null) return;
        
        CameraPosition cameraPosition = new CameraPosition.Builder()
                .target(currentLocation)
                .zoom(currentZoom)
                .tilt(currentTilt)
                .bearing(currentHeading)
                .build();
        
        if (animate) {
            mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition), 500, null);
        } else {
            mMap.moveCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
        }
    }

    private void flyToLocation() {
        if (mMap == null || currentLocation == null) return;
        
        CameraPosition cameraPosition = new CameraPosition.Builder()
                .target(currentLocation)
                .zoom(currentZoom)
                .tilt(currentTilt)
                .bearing(currentHeading)
                .build();
        
        mMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition), 2000, null);
        Toast.makeText(this, "Flying to location...", Toast.LENGTH_SHORT).show();
    }

    private void toggle3DMode() {
        is3DEnabled = !is3DEnabled;
        
        if (is3DEnabled) {
            // Enable 3D
            mMap.setBuildingsEnabled(true);
            currentTilt = 60f;
            tiltSeekBar.setProgress(60);
            toggleModeButton.setText("Switch to 2D");
            Toast.makeText(this, "3D Mode: Buildings Enabled", Toast.LENGTH_SHORT).show();
        } else {
            // Disable 3D (flat view)
            mMap.setBuildingsEnabled(false);
            currentTilt = 0f;
            tiltSeekBar.setProgress(0);
            toggleModeButton.setText("Switch to 3D");
            Toast.makeText(this, "2D Mode: Flat View", Toast.LENGTH_SHORT).show();
        }
        
        updateCamera(true);
    }

    private void cycleMapType() {
        if (mMap == null) return;
        
        // Cycle through: Hybrid -> Satellite -> Normal -> Terrain -> Hybrid
        switch (currentMapType) {
            case GoogleMap.MAP_TYPE_HYBRID:
                currentMapType = GoogleMap.MAP_TYPE_SATELLITE;
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
                mapTypeButton.setText("Satellite");
                Toast.makeText(this, "Satellite: Real imagery only", Toast.LENGTH_SHORT).show();
                break;
            case GoogleMap.MAP_TYPE_SATELLITE:
                currentMapType = GoogleMap.MAP_TYPE_NORMAL;
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
                mapTypeButton.setText("Normal");
                Toast.makeText(this, "Normal: Standard map", Toast.LENGTH_SHORT).show();
                break;
            case GoogleMap.MAP_TYPE_NORMAL:
                currentMapType = GoogleMap.MAP_TYPE_TERRAIN;
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
                mapTypeButton.setText("Terrain");
                Toast.makeText(this, "Terrain: Topographic", Toast.LENGTH_SHORT).show();
                break;
            case GoogleMap.MAP_TYPE_TERRAIN:
                currentMapType = GoogleMap.MAP_TYPE_HYBRID;
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
                mapTypeButton.setText("Hybrid");
                Toast.makeText(this, "Hybrid: Satellite + labels (Best!)", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void moveToCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
                != PackageManager.PERMISSION_GRANTED) {
            return;
        }
        
        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        currentLocation = new LatLng(location.getLatitude(), location.getLongitude());
                        flyToLocation();
                    }
                });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                enableMyLocation();
            }
        }
    }
}
