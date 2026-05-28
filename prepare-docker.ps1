Set-Location $PSScriptRoot

Write-Host "Compilando JAR (bootJar copia automaticamente a docker\app.jar)..."
.\gradlew.bat clean bootJar -x test --no-daemon

$jar = Get-Item docker\app.jar
Write-Host "Listo: docker\app.jar ($([math]::Round($jar.Length / 1MB, 1)) MB)"
