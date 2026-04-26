# Font Installation Script for MathWiz App
# This script copies and renames font files from downloaded Google Fonts to the app's font directory

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  MathWiz Font Installation Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Define the target directory
$targetDir = "app/src/main/res/font"

# Create the font directory if it doesn't exist
if (-not (Test-Path $targetDir)) {
    New-Item -ItemType Directory -Path $targetDir -Force | Out-Null
    Write-Host "✓ Created font directory: $targetDir" -ForegroundColor Green
} else {
    Write-Host "✓ Font directory exists: $targetDir" -ForegroundColor Green
}

Write-Host ""
Write-Host "Please follow these steps:" -ForegroundColor Yellow
Write-Host "1. Download Baloo 2 from: https://fonts.google.com/specimen/Baloo+2" -ForegroundColor White
Write-Host "2. Download Quicksand from: https://fonts.google.com/specimen/Quicksand" -ForegroundColor White
Write-Host "3. Extract both ZIP files to a folder" -ForegroundColor White
Write-Host ""

# Ask for the extracted fonts location
$fontsPath = Read-Host "Enter the path where you extracted the fonts (or drag the folder here)"
$fontsPath = $fontsPath.Trim('"')

if (-not (Test-Path $fontsPath)) {
    Write-Host "✗ Error: Path not found: $fontsPath" -ForegroundColor Red
    Write-Host "Press any key to exit..."
    $null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
    exit 1
}

Write-Host ""
Write-Host "Searching for font files..." -ForegroundColor Cyan

# Define font mappings (source filename -> target filename)
$fontMappings = @{
    # Baloo 2 fonts
    "Baloo2-Regular.ttf" = "baloo2_regular.ttf"
    "Baloo2-Medium.ttf" = "baloo2_medium.ttf"
    "Baloo2-SemiBold.ttf" = "baloo2_semibold.ttf"
    "Baloo2-Bold.ttf" = "baloo2_bold.ttf"
    "Baloo2-ExtraBold.ttf" = "baloo2_extrabold.ttf"
    
    # Quicksand fonts
    "Quicksand-Light.ttf" = "quicksand_light.ttf"
    "Quicksand-Regular.ttf" = "quicksand_regular.ttf"
    "Quicksand-Medium.ttf" = "quicksand_medium.ttf"
    "Quicksand-SemiBold.ttf" = "quicksand_semibold.ttf"
    "Quicksand-Bold.ttf" = "quicksand_bold.ttf"
}

$copiedCount = 0
$missingFiles = @()

# Search and copy fonts
foreach ($sourceFile in $fontMappings.Keys) {
    $targetFile = $fontMappings[$sourceFile]
    $targetPath = Join-Path $targetDir $targetFile
    
    # Search for the source file recursively
    $foundFiles = Get-ChildItem -Path $fontsPath -Filter $sourceFile -Recurse -ErrorAction SilentlyContinue
    
    if ($foundFiles) {
        $sourcePath = $foundFiles[0].FullName
        Copy-Item -Path $sourcePath -Destination $targetPath -Force
        Write-Host "✓ Copied: $sourceFile -> $targetFile" -ForegroundColor Green
        $copiedCount++
    } else {
        Write-Host "✗ Not found: $sourceFile" -ForegroundColor Red
        $missingFiles += $sourceFile
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Installation Summary" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Fonts copied: $copiedCount / 10" -ForegroundColor $(if ($copiedCount -eq 10) { "Green" } else { "Yellow" })

if ($missingFiles.Count -gt 0) {
    Write-Host ""
    Write-Host "Missing files:" -ForegroundColor Red
    foreach ($file in $missingFiles) {
        Write-Host "  - $file" -ForegroundColor Red
    }
    Write-Host ""
    Write-Host "Please make sure you:" -ForegroundColor Yellow
    Write-Host "1. Downloaded both Baloo 2 AND Quicksand fonts" -ForegroundColor White
    Write-Host "2. Extracted the ZIP files completely" -ForegroundColor White
    Write-Host "3. Provided the correct path to the extracted folder" -ForegroundColor White
} else {
    Write-Host ""
    Write-Host "✓ All fonts installed successfully!" -ForegroundColor Green
    Write-Host ""
    Write-Host "Next steps:" -ForegroundColor Cyan
    Write-Host "1. In Android Studio: Build -> Clean Project" -ForegroundColor White
    Write-Host "2. Build -> Rebuild Project" -ForegroundColor White
    Write-Host "3. Run the app to see the new fonts!" -ForegroundColor White
}

Write-Host ""
Write-Host "Press any key to exit..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
