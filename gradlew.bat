@echo off
setlocal
set DIRNAME=%~dp0
set APP_HOME=%DIRNAME%
set GRADLE_HOME=%APP_HOME%\.gradle\wrapper
set GRADLE_WRAPPER_JAR=%GRADLE_HOME%\gradle-wrapper.jar
set GRADLE_USER_HOME=%USERPROFILE%\.gradle
if exist "%GRADLE_WRAPPER_JAR%" goto execute
echo Gradle wrapper jar not found. Downloading...
powershell -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri 'https://services.gradle.org/distributions/gradle-8.1.0-bin.zip' -OutFile '%APP_HOME%gradle-8.1.0-bin.zip'"
powershell -Command "Expand-Archive -Path '%APP_HOME%gradle-8.1.0-bin.zip' -DestinationPath '%APP_HOME%gradle-wrapper-temp'"
if exist "%APP_HOME%gradle-wrapper-temp\gradle-8.1.0\lib\gradle-wrapper.jar" (
    mkdir "%GRADLE_HOME%" >nul 2>nul
    copy "%APP_HOME%gradle-wrapper-temp\gradle-8.1.0\lib\gradle-wrapper.jar" "%GRADLE_WRAPPER_JAR%" >nul
    rmdir /s /q "%APP_HOME%gradle-wrapper-temp"
    del "%APP_HOME%gradle-8.1.0-bin.zip"
) else (
    echo Failed to download Gradle wrapper jar.
    exit /b 1
)
:execute
java -jar "%GRADLE_WRAPPER_JAR%" %*
