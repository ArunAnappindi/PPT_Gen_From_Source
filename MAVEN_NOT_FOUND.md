# Maven Is Not Available - HERE'S WHAT TO DO

**Status**: Maven not found in system PATH  
**Java**: ✅ Available (17.0.11)  
**Solution**: 3 options below  

---

## 🎯 You Have 3 Options

### OPTION 1: Use Docker (EASIEST - Recommended)

**No Maven installation needed!**

```bash
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
docker-compose up --build
```

**Requirements**: Docker Desktop  
**Time**: 2-3 minutes  
**Benefit**: Docker handles Maven internally  

**Get Docker**: https://www.docker.com/products/docker-desktop

---

### OPTION 2: Install Maven (Best for Development)

#### Quick Install with Chocolatey (Windows)
```powershell
# If you have Chocolatey (check: choco --version)
choco install maven

# Verify
mvn --version
```

#### Manual Installation (Step by Step)

1. **Download Maven**
   - Visit: https://maven.apache.org/download.cgi
   - Download: apache-maven-3.9.6-bin.zip

2. **Extract**
   - Extract to: `C:\Apache\maven`

3. **Add to System PATH**
   - Open: System Properties → Environment Variables
   - New System Variable:
     - Name: `MAVEN_HOME`
     - Value: `C:\Apache\maven`
   - Edit: `Path` variable
     - Add: `%MAVEN_HOME%\bin`
   - Click: OK, OK

4. **Verify Installation**
   - Open new PowerShell
   - Type: `mvn --version`
   - Should show Maven version

5. **Build Project**
   ```bash
   cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
   mvn clean package
   mvn spring-boot:run
   ```

**Time**: 10-15 minutes  
**Benefit**: Full development control  

---

### OPTION 3: Skip Build (Use Pre-Built)

After someone builds it:

```bash
java -jar C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source\target\ppt-generator-from-source-1.0.0.jar
```

**Requirements**: Pre-built JAR file  
**Time**: Immediate  

---

## 🚀 RECOMMENDED PATH

**For Fastest Start**: Use Docker (Option 1)
- ✅ No maven needed
- ✅ 5 minutes to working app
- ✅ Production-like environment

**For Development**: Install Maven (Option 2)
- ✅ Better for changes
- ✅ Direct debugging
- ✅ Faster feedback

**For Testing Only**: Use Pre-Built (Option 3)
- ✅ Simplest
- ✅ After someone builds it

---

## 🐳 Docker Method (Easiest)

**Step 1**: Install Docker Desktop
- Visit: https://www.docker.com/products/docker-desktop
- Run installer
- Restart computer
- Open Docker Desktop app

**Step 2**: Run Command
```bash
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
docker-compose up --build
```

**Step 3**: Wait 2-3 minutes

**Step 4**: Open Browser
- Go to: http://localhost:8080

**That's it!** 🎉

---

## 🛠️ Maven Installation Method

**Step 1**: Install Maven
```powershell
# Via Chocolatey (easiest)
choco install maven

# OR manual (see section above)
```

**Step 2**: Verify
```bash
mvn --version
# Should show: Apache Maven 3.9.6
```

**Step 3**: Build Project
```bash
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
mvn clean package
```
(First time: 2-3 minutes to download dependencies)

**Step 4**: Run Project
```bash
mvn spring-boot:run
```

**Step 5**: Open Browser
- Go to: http://localhost:8080

---

## 🚦 QUICK DECISION TABLE

| Criteria | Docker | Maven | Pre-Built |
|----------|--------|-------|-----------|
| **Install Time** | 5 min | 10 min | 0 min |
| **Run Time** | 2 min | 1 min | 1 min |
| **Difficulty** | ⭐ Easy | ⭐⭐ Medium | ⭐ Easy |
| **Good For** | Quick test | Development | Testing |
| **Requires** | Docker | Maven | JAR built |

---

## ✅ VERIFICATION AFTER SETUP

Once running, verify it works:

```bash
# Test 1: Open in browser
http://localhost:8080

# Test 2: Test API
curl http://localhost:8080/api/presentations

# Test 3: Check health
curl http://localhost:8080/actuator/health
```

Should all return responses.

---

## 🆘 TROUBLESHOOTING

### Docker Won't Start
```bash
# Check if Docker is running
docker --version

# If "not found", install Docker Desktop
# https://www.docker.com/products/docker-desktop
```

### Maven Won't Start
```bash
# Check if Maven is in PATH
mvn --version

# If "not recognized", install Maven
# See MAVEN_SETUP.md in project
```

### Port 8080 Already in Use
```bash
# Find what's using it
netstat -ano | findstr :8080

# Kill the process
taskkill /PID <PID> /F

# Or use different port
java -jar target/*.jar --server.port=8081
```

### Application Won't Load
```bash
# Check logs
cat logs/ppt-generator.log

# Try to access directly
curl http://localhost:8080/

# Check Java version
java --version
# Should be 17+
```

---

## 📚 MORE HELP

**See In Project**:
- START_HERE.md - Quick start
- MAVEN_SETUP.md - Maven installation
- BUILD_AND_RUN.md - Build instructions
- QUICK_REFERENCE.md - Quick commands

---

## 💡 RECOMMENDATION

**Go with Docker!** Here's why:
1. ✅ Fastest to get running (5 minutes)
2. ✅ No Maven installation needed
3. ✅ No system configuration needed
4. ✅ Easy to stop/restart
5. ✅ Production-like environment
6. ✅ Self-contained and isolated

**Just one command**:
```bash
docker-compose up --build
```

Then: http://localhost:8080

---

## 🎯 IMMEDIATE ACTION

**Pick One Now**:

### Path A: Docker (Recommended)
1. Download Docker Desktop
2. Run: `docker-compose up --build`
3. Done!

### Path B: Maven
1. Install Maven (via Chocolatey or manual)
2. Run: `mvn spring-boot:run`
3. Done!

### Path C: Wait
1. Ask someone to build it
2. Get the JAR
3. Run it

---

**Your Java is ready!** ✅
**Now install either Docker or Maven.** 🚀

See BUILD_AND_RUN.md for detailed steps.

