Set-Location $PSScriptRoot

$jdk23 = Get-ChildItem "$env:USERPROFILE\.jdks" -Directory -ErrorAction SilentlyContinue |
    Where-Object { $_.Name -match '^(openjdk|corretto|temurin|jdk)-23' } |
    Sort-Object Name -Descending |
    Select-Object -First 1

if ($jdk23) {
    $env:JAVA_HOME = $jdk23.FullName
    $env:Path = "$env:JAVA_HOME\bin;$env:Path"
}

.\mvnw.cmd compile
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp target\classes server.Server
