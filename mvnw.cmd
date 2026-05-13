@REM ----------------------------------------------------------------------------
@REM Maven Wrapper startup batch script.
@REM ----------------------------------------------------------------------------
@ECHO OFF
SETLOCAL

SET "MAVEN_VERSION=3.9.9"
SET "MAVEN_ROOT=%~dp0.mvn"
SET "WRAPPER_DIR=%MAVEN_ROOT%\wrapper"
SET "MAVEN_HOME=%MAVEN_ROOT%\apache-maven-%MAVEN_VERSION%"
SET "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"
SET "MAVEN_ZIP=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%-bin.zip"
SET "MAVEN_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"

IF NOT EXIST "%WRAPPER_DIR%" (
    MKDIR "%WRAPPER_DIR%"
)

IF NOT EXIST "%MAVEN_CMD%" (
    ECHO Downloading Apache Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -UseBasicParsing -Uri '%MAVEN_URL%' -OutFile '%MAVEN_ZIP%'"
    IF ERRORLEVEL 1 (
        ECHO Failed to download Maven from %MAVEN_URL%
        EXIT /B 1
    )

    ECHO Extracting Apache Maven %MAVEN_VERSION%...
    powershell -NoProfile -ExecutionPolicy Bypass -Command "Expand-Archive -Force -Path '%MAVEN_ZIP%' -DestinationPath '%MAVEN_ROOT%'"
    IF ERRORLEVEL 1 (
        ECHO Failed to extract %MAVEN_ZIP%
        EXIT /B 1
    )
)

"%MAVEN_CMD%" %*
ENDLOCAL
