@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.
@setlocal
@set ERROR_CODE=0

@if not "%MAVEN_PROJECTBASEDIR%"=="" goto gotBaseDir
@set "MAVEN_PROJECTBASEDIR=%~dp0"
@if "%MAVEN_PROJECTBASEDIR:~-1%"=="\" set "MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%"

:gotBaseDir
@set "WRAPPER_PROPERTIES=%MAVEN_PROJECTBASEDIR%\.mvn\wrapper\maven-wrapper.properties"
@if not exist "%WRAPPER_PROPERTIES%" (
  echo Error: Could not find %WRAPPER_PROPERTIES%
  set ERROR_CODE=1
  goto end
)

@set "DISTRIBUTION_URL="
@for /f "usebackq tokens=1,* delims==" %%A in ("%WRAPPER_PROPERTIES%") do (
  @if "%%A"=="distributionUrl" set "DISTRIBUTION_URL=%%B"
)

@if "%DISTRIBUTION_URL%"=="" (
  echo Error: distributionUrl not found in %WRAPPER_PROPERTIES%
  set ERROR_CODE=1
  goto end
)

@for %%F in ("%DISTRIBUTION_URL%") do @set "ZIP_NAME=%%~nxF"
@set "DIST_NAME=%ZIP_NAME:-bin.zip=%"
@set "WRAPPER_DIR=%USERPROFILE%\.m2\wrapper\dists\%DIST_NAME%"
@set "MAVEN_HOME=%WRAPPER_DIR%\%DIST_NAME%"
@set "ZIP_PATH=%WRAPPER_DIR%\%ZIP_NAME%"

@if exist "%MAVEN_HOME%\bin\mvn.cmd" goto runMvn

@if not exist "%WRAPPER_DIR%" mkdir "%WRAPPER_DIR%"
@if not exist "%ZIP_PATH%" (
  echo Downloading Maven distribution from %DISTRIBUTION_URL%
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri '%DISTRIBUTION_URL%' -OutFile '%ZIP_PATH%'"
  @if errorlevel 1 (
    echo Error: Failed to download Maven distribution.
    set ERROR_CODE=1
    goto end
  )
)

@if not exist "%MAVEN_HOME%" (
  echo Extracting %ZIP_NAME%...
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$$ProgressPreference='SilentlyContinue'; Expand-Archive -Path '%ZIP_PATH%' -DestinationPath '%WRAPPER_DIR%' -Force"
  @if errorlevel 1 (
    echo Error: Failed to extract Maven distribution.
    set ERROR_CODE=1
    goto end
  )
)

:runMvn
@set "PATH=%JAVA_HOME%\bin;%PATH%"
@call "%MAVEN_HOME%\bin\mvn.cmd" %*
@set ERROR_CODE=%ERRORLEVEL%

:end
@endlocal & exit /b %ERROR_CODE%
