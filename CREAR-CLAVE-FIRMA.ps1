$ErrorActionPreference = 'Stop'
$alias = 'g0dm0d3-test'
$keystore = Join-Path $PSScriptRoot 'g0dm0d3-test-signing.jks'

$keytool = Get-Command keytool -ErrorAction SilentlyContinue
if (-not $keytool) {
    $candidates = @(
        "$env:ProgramFiles\Android\Android Studio\jbr\bin\keytool.exe",
        "$env:ProgramFiles\Android\Android Studio\jre\bin\keytool.exe",
        "$env:JAVA_HOME\bin\keytool.exe"
    )
    foreach ($candidate in $candidates) {
        if (Test-Path $candidate) { $keytool = @{ Source = $candidate }; break }
    }
}
if (-not $keytool) {
    Write-Host 'No encuentro keytool. Instala JDK 17 o Android Studio y vuelve a ejecutar este archivo.' -ForegroundColor Red
    exit 1
}
if (Test-Path $keystore) {
    Write-Host "Ya existe $keystore. No lo sobrescribo para no cambiar la firma de tus APK." -ForegroundColor Yellow
} else {
    Write-Host 'Vas a crear una clave de firma de PRUEBA. Guarda la contraseña en un lugar seguro.' -ForegroundColor Cyan
    & $keytool.Source -genkeypair -v -keystore $keystore -storetype JKS -alias $alias -keyalg RSA -keysize 3072 -validity 10000
    if ($LASTEXITCODE -ne 0) { throw 'No se pudo crear la clave.' }
}
$b64 = [Convert]::ToBase64String([IO.File]::ReadAllBytes($keystore))
Set-Clipboard -Value $b64
Write-Host ''
Write-Host 'La clave Base64 está copiada al portapapeles.' -ForegroundColor Green
Write-Host 'En GitHub > Settings > Secrets and variables > Actions crea estos secretos:' -ForegroundColor Cyan
Write-Host 'G0DM0D3_KEYSTORE_BASE64 = pega el contenido del portapapeles'
Write-Host 'G0DM0D3_KEYSTORE_PASSWORD = contraseña del almacén (la primera que escribiste)'
Write-Host 'G0DM0D3_KEY_ALIAS = g0dm0d3-test'
Write-Host 'G0DM0D3_KEY_PASSWORD = contraseña de la clave (la segunda que escribiste; puede ser la misma)'
Write-Host ''
Write-Host 'IMPORTANTE: no subas el archivo .jks al repositorio ni lo compartas.' -ForegroundColor Yellow
