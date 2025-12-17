# Maven Installation Guide

## Quick Setup for Windows

### Option 1: Download Maven Directly (Recommended)

1. **Download Maven 3.9.6**
   - Visit: https://maven.apache.org/download.cgi
   - Download: apache-maven-3.9.6-bin.zip
   
2. **Extract the archive**
   - Extract to: `C:\Apache\maven` (or any preferred location)
   
3. **Set Environment Variables**
   - Open System Properties → Environment Variables
   - Create new System Variable:
     - Variable Name: `MAVEN_HOME`
     - Variable Value: `C:\Apache\maven`
   - Edit Path variable and add: `%MAVEN_HOME%\bin`
   
4. **Verify Installation**
   ```powershell
   mvn --version
   ```

### Option 2: Using Chocolatey (Windows Package Manager)

```powershell
# Install Chocolatey if not already installed
# See: https://chocolatey.org/install

# Install Maven
choco install maven

# Verify
mvn --version
```

### Option 3: Using Windows Subsystem for Linux (WSL)

```bash
# Update package manager
sudo apt-get update

# Install Maven
sudo apt-get install maven

# Verify
mvn --version
```

---

## After Maven Installation

Once Maven is installed and available in PATH:

```powershell
# Navigate to project directory
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run

# Access: http://localhost:8080
```

---

## Troubleshooting

### "mvn is not recognized"

1. **Check if Maven is in PATH**
   ```powershell
   $env:Path -split ';' | Select-String maven
   ```

2. **Manually add to PATH**
   ```powershell
   $env:Path += ";C:\Apache\maven\bin"
   # Or set permanently in System Environment Variables
   ```

3. **Verify JAVA_HOME**
   ```powershell
   echo $env:JAVA_HOME
   ```

### "JAVA_HOME is not set"

```powershell
# Set temporarily
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"

# Or set in System Environment Variables permanently
```

---

## Next Steps

After Maven is installed:

1. **Build project**: `mvn clean package`
2. **Run app**: `mvn spring-boot:run`
3. **Access UI**: http://localhost:8080
4. **API docs**: See API.md file

---

## Docker Alternative (No Maven Required)

If you don't want to install Maven locally, use Docker:

```powershell
docker-compose up --build
```

This will handle everything including Maven build inside the container.

