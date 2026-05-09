@echo off
setlocal

set "MAVEN_VERSION=3.9.15"
set "MAVEN_DIST_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"
set "MAVEN_WRAPPER_DIR=%USERPROFILE%\.m2\wrapper\dists\apache-maven-%MAVEN_VERSION%"
set "MAVEN_HOME=%MAVEN_WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%"
set "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"
set "MAVEN_ZIP=%MAVEN_WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%-bin.zip"

if exist "%MAVEN_CMD%" goto run_maven

echo Downloading Apache Maven %MAVEN_VERSION%...
if not exist "%MAVEN_WRAPPER_DIR%" mkdir "%MAVEN_WRAPPER_DIR%"
powershell -NoProfile -ExecutionPolicy Bypass -Command ^
  "$ErrorActionPreference='Stop';" ^
  "Invoke-WebRequest -Uri '%MAVEN_DIST_URL%' -OutFile '%MAVEN_ZIP%';" ^
  "Expand-Archive -LiteralPath '%MAVEN_ZIP%' -DestinationPath '%MAVEN_WRAPPER_DIR%' -Force"
if errorlevel 1 exit /b 1

:run_maven
call "%MAVEN_CMD%" %*
exit /b %ERRORLEVEL%
