#!/bin/bash
# Maven Wrapper installation script for Windows PowerShell
# This script sets up Maven wrapper so you don't need to install Maven separately

$MAVEN_VERSION = "3.9.6"
$WRAPPER_DIR = "$(pwd)\.mvn\wrapper"

# Create .mvn/wrapper directory if it doesn't exist
New-Item -ItemType Directory -Force -Path $WRAPPER_DIR | Out-Null

# Download Maven wrapper JAR
$url = "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/$MAVEN_VERSION/maven-wrapper-$MAVEN_VERSION.jar"
$output = "$WRAPPER_DIR\maven-wrapper.jar"

Write-Host "Downloading Maven Wrapper JAR..."
try {
    Invoke-WebRequest -Uri $url -OutFile $output -ErrorAction Stop
    Write-Host "Downloaded successfully to $output"
} catch {
    Write-Host "Failed to download Maven Wrapper"
    exit 1
}

Write-Host "Maven wrapper installed successfully!"
Write-Host "You can now run: .\mvnw.cmd clean package"

