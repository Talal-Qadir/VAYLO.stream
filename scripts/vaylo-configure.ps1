param(
    [switch]$ValidateOnly
)

$ErrorActionPreference = "Stop"
$root = Split-Path -Parent $PSScriptRoot
$localProperties = Join-Path $root "local.properties"

Write-Host "VAYLO owner configuration validator"

if (-not (Test-Path $localProperties)) {
    Write-Host "Missing local.properties. Create it from docs/configuration/ENVIRONMENT_SETUP.md."
    if ($ValidateOnly) { exit 1 }
}

$required = @(
    "TMDB_API_KEY",
    "VAYLO_RELEASE_STORE_FILE",
    "VAYLO_RELEASE_STORE_PASSWORD",
    "VAYLO_RELEASE_KEY_ALIAS",
    "VAYLO_RELEASE_KEY_PASSWORD"
)

$values = @{}
if (Test-Path $localProperties) {
    Get-Content $localProperties | Where-Object { $_ -match "=" -and $_ -notmatch "^#" } | ForEach-Object {
        $parts = $_.Split("=", 2)
        $values[$parts[0].Trim()] = $parts[1].Trim()
    }
}

$missing = @()
foreach ($key in $required) {
    if (-not $values.ContainsKey($key) -or [string]::IsNullOrWhiteSpace([string]$values[$key])) {
        $missing += $key
    }
}

if ($missing.Count -gt 0) {
    Write-Host "Missing or empty values:"
    $missing | ForEach-Object { Write-Host "  $_" }
    exit 1
}

if (-not (Test-Path ([string]$values["VAYLO_RELEASE_STORE_FILE"]))) {
    Write-Host "Keystore file not found: $($values["VAYLO_RELEASE_STORE_FILE"])"
    exit 1
}

Write-Host "Owner configuration is complete enough to sign and build."
