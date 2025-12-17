@REM Apache Maven Wrapper startup script for Windows
@REM Copyright 2015-2023 the original author or authors.

@echo off
setlocal enableextensions enabledelayedexpansion

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.

pushd %DIRNAME%
setlocal

if not exist ".mvn\wrapper\maven-wrapper.properties" (
    echo Error: Maven wrapper properties file not found
    exit /b 1
)

for /F "tokens=1* delims==" %%A in (.mvn\wrapper\maven-wrapper.properties) do (
    if "%%A"=="distributionUrl" set DOWNLOAD_URL=%%B
    if "%%A"=="wrapperVersion" set WRAPPER_VERSION=%%B
)

if not defined DOWNLOAD_URL (
    set "DOWNLOAD_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"
)

setlocal enabledelayedexpansion

set WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar
if not exist "!WRAPPER_JAR!" (
    echo Downloading Maven Wrapper...
    powershell -Command "(New-Object System.Net.ServicePointManager).SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; (New-Object System.Net.WebClient).DownloadFile('%DOWNLOAD_URL%', '!WRAPPER_JAR!')"
    if errorlevel 1 (
        echo Failed to download Maven Wrapper
        exit /b 1
    )
)

if not defined MAVEN_EXECLEVEL (
    set "MAVEN_EXECLEVEL=0"
)

java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed
    exit /b 1
)

java %MAVEN_OPTS% -classpath "!WRAPPER_JAR!" org.apache.maven.wrapper.MavenWrapperMain %*
exit /b %ERRORLEVEL%

