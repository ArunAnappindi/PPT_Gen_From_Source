# Build and Run Guide

## Quick Start (Choose One Method)

### Method 1: Docker Compose (Easiest - No Java/Maven Required)

#### Prerequisites
- Docker Desktop installed (https://www.docker.com/products/docker-desktop)
- Docker Compose available (included with Docker Desktop)

#### Steps
```powershell
# Navigate to project directory
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source

# Start the application
docker-compose up --build

# Wait for container to start (2-3 minutes on first run)
# Access: http://localhost:8080

# View logs
docker-compose logs -f

# Stop
docker-compose down
```

✅ **Advantages**: No local setup needed, production-like environment
❌ **Disadvantages**: Requires Docker installation

---

### Method 2: Local Java Build (Recommended for Development)

#### Prerequisites
- Java 17+ (you have this: ✅ version 17.0.11)
- Maven 3.6+ (need to install)

#### Install Maven

**Windows (using Chocolatey)**
```powershell
# If you have Chocolatey installed
choco install maven

# Verify
mvn --version
```

**Windows (Manual)**
1. Download: https://maven.apache.org/download.cgi (apache-maven-3.9.6-bin.zip)
2. Extract to: `C:\Apache\maven`
3. Add to System PATH:
   - Open Environment Variables
   - Add: `C:\Apache\maven\bin`
4. Verify: Open new PowerShell, type `mvn --version`

**Or use this quick PowerShell command**
```powershell
# Set JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"

# Download Maven
$url = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
$output = "C:\Temp\maven.zip"
$maven_dir = "C:\Apache\maven"

New-Item -ItemType Directory -Path "C:\Temp" -Force | Out-Null
New-Item -ItemType Directory -Path "C:\Apache" -Force | Out-Null

# Download
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
(New-Object System.Net.WebClient).DownloadFile($url, $output)

# Extract
Expand-Archive -Path $output -DestinationPath "C:\Apache" -Force

# Add to PATH
$env:Path += ";C:\Apache\apache-maven-3.9.6\bin"

# Verify
mvn --version
```

#### Build and Run

```powershell
# Navigate to project
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source

# Build (downloads dependencies - first run takes 2-3 minutes)
mvn clean package

# Start the application
mvn spring-boot:run

# In another terminal, access: http://localhost:8080
```

Or run the built JAR directly:

```powershell
# After build completes
java -jar target/ppt-generator-from-source-1.0.0.jar

# Access: http://localhost:8080
```

✅ **Advantages**: Direct control, easier debugging, faster development iteration
❌ **Disadvantages**: Requires Maven installation

---

### Method 3: IDE Integration (IntelliJ IDEA)

#### Prerequisites
- IntelliJ IDEA Community or Ultimate Edition
- Java 17 configured in IDE

#### Steps
1. Open project folder in IntelliJ
2. Wait for indexing to complete
3. Maven should be auto-detected
4. Right-click `pom.xml` → Maven → Reload projects
5. Run → Edit Configurations
   - Add new Spring Boot configuration
   - Main class: `com.pptgen.PptGeneratorApplication`
6. Click Run ▶️
7. Access: http://localhost:8080

✅ **Advantages**: Integrated debugging, excellent IDE support
❌ **Disadvantages**: Requires IDE installation

---

## Verify Installation

After starting the application, verify it's working:

### Check Application is Running
```powershell
# Test 1: Direct access
curl http://localhost:8080
# Should return HTML home page

# Test 2: API health
curl http://localhost:8080/actuator/health
# Should return: {"status":"UP"}

# Test 3: API endpoint
curl http://localhost:8080/api/presentations
# Should return: []
```

Or open browser: http://localhost:8080

---

## Troubleshooting

### "mvn is not recognized"

```powershell
# Check if Maven is in PATH
$env:Path -split ';' | findstr maven

# If not found, add it:
$env:Path += ";C:\Apache\apache-maven-3.9.6\bin"
```

### "Java not found"

```powershell
# Check Java version
java --version

# If not found, install from: https://www.oracle.com/java/technologies/downloads/#java17

# Or set JAVA_HOME explicitly
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
```

### Build fails: "Cannot download dependencies"

```powershell
# Check internet connection
ping google.com

# Clear Maven cache and retry
mvn clean package -o # offline mode (uses cached files)

# Or full rebuild with fresh download
rd -r %USERPROFILE%\.m2\repository
mvn clean package
```

### Port 8080 already in use

```powershell
# Find process using port 8080
netstat -ano | findstr :8080

# Kill the process (replace PID with actual number)
taskkill /PID <PID> /F

# Or use different port
java -jar target/ppt-generator-from-source-1.0.0.jar --server.port=8081
```

### Application starts but page won't load

```powershell
# Check if firewall is blocking
# Add Java to firewall exceptions or use Docker instead

# Check logs
cat logs/ppt-generator.log
```

---

## Development Workflow

### For Local Development

```powershell
# Initial setup (one time)
mvn clean install

# Daily development
mvn spring-boot:run

# Make code changes - they'll be recompiled automatically

# Stop with Ctrl+C

# Run tests
mvn test

# Full build
mvn clean package
```

### For Production Build

```powershell
# Build optimized JAR
mvn clean package -DskipTests -P production

# Run with production settings
java -Dspring.profiles.active=production -Xmx2g -Xms1g -jar target/ppt-generator-from-source-1.0.0.jar

# Or use Docker
docker-compose up --build
```

---

## Performance Tips

### Development Mode
```powershell
# Faster with spring-boot-devtools
mvn spring-boot:run
# Changes to files automatically reload
```

### Production Mode
```powershell
# Increase memory for better performance
$env:JAVA_OPTS = "-Xmx2g -Xms1g -XX:+UseG1GC"
mvn spring-boot:run
```

### Docker Mode
```powershell
# View resource usage
docker stats ppt-generator

# Increase memory limit
docker-compose down
# Edit docker-compose.yml - adjust memory limits
docker-compose up --build
```

---

## Next Steps After Running

1. **Access Web UI**: http://localhost:8080
2. **Test API**: See API.md for endpoint examples
3. **View Logs**: `logs/ppt-generator.log`
4. **Database**: H2 Console at http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:pptgen`
   - User: `sa`
   - Password: (blank)

---

## Getting Help

- **Java Issues**: Check JAVA_HOME and version
- **Maven Issues**: See MAVEN_SETUP.md
- **Docker Issues**: Check Docker Desktop is running
- **Application Issues**: Check logs/ppt-generator.log
- **Deployment**: See DEPLOYMENT.md
- **API Help**: See API.md

