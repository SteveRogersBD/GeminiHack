param(
    [string]$message = "Auto-push $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')"
)

Write-Host "Checking for changes..." -ForegroundColor Cyan
$status = git status --porcelain
if (-not $status) {
    Write-Host "No changes to commit." -ForegroundColor Yellow
    exit
}

Write-Host "Adding changes..." -ForegroundColor Cyan
git add .

Write-Host "Committing with message: $message" -ForegroundColor Cyan
git commit -m "$message"

Write-Host "Pushing to remote..." -ForegroundColor Cyan
git push

Write-Host "Success!" -ForegroundColor Green
