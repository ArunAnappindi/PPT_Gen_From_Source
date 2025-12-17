# START HERE 👋

Welcome to the **PPT Generator from Web Sources** project!

This is a production-ready Java application that generates professional PowerPoint presentations from web content.

## 🚀 Get Started in 5 Minutes

### Step 1: Choose Your Method

**Option A: Docker (Easiest - Recommended)**
```bash
docker-compose up --build
# Open: http://localhost:8080
```

**Option B: Local Java Build**
```bash
mvn clean package
mvn spring-boot:run
# Open: http://localhost:8080
```

**Option C: Run Built JAR**
```bash
java -jar target/ppt-generator-from-source-1.0.0.jar
# Open: http://localhost:8080
```

### Step 2: Test the Application
1. Open http://localhost:8080 in your browser
2. Enter a URL (e.g., https://en.wikipedia.org/wiki/Artificial_intelligence)
3. Click "Generate Presentation"
4. Wait for processing (1-2 minutes)
5. Download your PPT file

### Step 3: Explore the API
```bash
# Generate presentation via API
curl -X POST http://localhost:8080/api/presentations/generate \
  -H "Content-Type: application/json" \
  -d '{"urls":["https://example.com"],"title":"My Presentation"}'

# Check status
curl http://localhost:8080/api/presentations/1

# Download PPT
curl -o presentation.pptx http://localhost:8080/api/presentations/1/download
```

---

## 📖 Documentation

Read these files in order:

1. **QUICK_REFERENCE.md** ⭐ - 2 min read
   - Essential commands and URLs
   - Common troubleshooting

2. **BUILD_AND_RUN.md** - 5 min read
   - Detailed setup instructions
   - Maven installation guide
   - Troubleshooting

3. **README.md** - 10 min read
   - Full project overview
   - Architecture explanation
   - Features and capabilities

4. **API.md** - For API integration
   - Complete endpoint documentation
   - Request/response examples

5. **DEPLOYMENT.md** - For production
   - Cloud deployment guides
   - Kubernetes setup
   - Database configuration

6. **PROJECT_SUMMARY.md** - Complete reference
   - Everything delivered
   - Technical specifications

---

## ⚡ Quick Troubleshooting

### Maven not installed?
→ See **BUILD_AND_RUN.md** Section "Install Maven"

### Port 8080 in use?
→ See **QUICK_REFERENCE.md** Section "Port in use"

### Application won't start?
→ Check **logs/ppt-generator.log**

### Want to use Docker?
→ Just run: `docker-compose up --build`

### Need API docs?
→ See **API.md** file

---

## 🎯 What This Application Does

**Input**: Web URLs  
**Process**: Extract content → Summarize → Generate slides  
**Output**: Professional PowerPoint (.pptx) file  

## Features

✨ Extract content from multiple web URLs  
✨ Intelligent content summarization  
✨ Professional slide generation (Apache POI)  
✨ Automatic glossary creation  
✨ Source attribution and references  
✨ Web UI and REST API  
✨ Async processing  
✨ Docker support  
✨ Production logging  
✨ Comprehensive error handling  

---

## 📋 Project Contents

**49 Files Including:**
- ✅ 20 Java source files
- ✅ 3 HTML templates
- ✅ Configuration & deployment files
- ✅ 6 comprehensive documentation files

---

## 💡 Prerequisites

- **Java 17+** ✅ (You have this)
- **Maven 3.6+** (Need to install - see BUILD_AND_RUN.md)
  
OR

- **Docker & Docker Compose** (For easier setup)

---

## 🔧 System Requirements

- **OS**: Windows, Linux, macOS
- **RAM**: 512MB minimum (1GB+ recommended)
- **Disk**: 500MB for build + dependencies
- **Internet**: For downloading dependencies and web scraping

---

## 📊 Architecture

```
┌─────────────────────────┐
│    Web Browser          │ ← Access: http://localhost:8080
├─────────────────────────┤
│  Spring Boot REST API   │ ← /api/presentations
├─────────────────────────┤
│   Service Layer         │ ← Content extraction, summarization
├─────────────────────────┤
│  Database (H2/PgSQL)    │ ← Presentation tracking
├─────────────────────────┤
│    File Storage         │ ← Generated PPT files
└─────────────────────────┘
```

---

## 🚦 Next Steps

### For Beginners
1. Read **QUICK_REFERENCE.md** (2 min)
2. Run `docker-compose up --build`
3. Test at http://localhost:8080
4. Read **README.md** for details

### For Developers
1. Read **BUILD_AND_RUN.md**
2. Install Maven
3. Run `mvn clean package`
4. Explore code in `src/main/java/com/pptgen/`

### For DevOps/Deployment
1. Read **DEPLOYMENT.md**
2. Choose deployment method
3. Configure for your environment
4. Deploy and monitor

### For API Integration
1. Read **API.md**
2. Use endpoint examples
3. Test with cURL or Postman
4. Integrate into your system

---

## 🆘 Getting Help

**Quick Questions?**
→ Check **QUICK_REFERENCE.md**

**Setup Issues?**
→ Check **BUILD_AND_RUN.md** troubleshooting section

**API Questions?**
→ Check **API.md** with examples

**Deployment Questions?**
→ Check **DEPLOYMENT.md**

**Still Stuck?**
→ Check **logs/ppt-generator.log** for error messages

---

## 🎓 Technology Stack

- **Backend**: Java 17 + Spring Boot 3.2
- **Frontend**: Thymeleaf + Bootstrap 5
- **Database**: H2 (dev) / PostgreSQL (prod)
- **PPT Generation**: Apache POI 5.2.3
- **Web Scraping**: Jsoup 1.16.1
- **Containerization**: Docker & Docker Compose
- **Build Tool**: Maven 3.9.6

---

## 📞 Common Commands

```bash
# Build
mvn clean package

# Run
mvn spring-boot:run

# With Docker
docker-compose up --build

# View logs
tail -f logs/ppt-generator.log

# Test API
curl http://localhost:8080/api/presentations

# Stop (if running in terminal)
Ctrl+C
```

---

## ✨ Production Checklist

✅ Source code complete  
✅ REST API implemented  
✅ Web UI functional  
✅ Error handling comprehensive  
✅ Logging configured  
✅ Docker support ready  
✅ Documentation complete  
✅ API documented  
✅ Deployment guides provided  
✅ Security best practices included  

---

## 🎉 Ready to Build?

### Option 1: Easiest (Docker)
```bash
docker-compose up --build
```

### Option 2: Classic (Maven)
```bash
mvn clean package && mvn spring-boot:run
```

### Option 3: Quick JAR
```bash
java -jar target/ppt-generator-from-source-1.0.0.jar
```

Then open: **http://localhost:8080** 🎊

---

## 📝 File Guide

| File | Read First? | Purpose |
|------|-----------|---------|
| START_HERE.md | ⭐ Yes | This file |
| QUICK_REFERENCE.md | ⭐ Yes | Essential info |
| BUILD_AND_RUN.md | ⭐ Before building | Setup instructions |
| README.md | After setup | Full documentation |
| API.md | For API use | Endpoint reference |
| DEPLOYMENT.md | For production | Deploy guide |
| PROJECT_SUMMARY.md | For reference | Complete specs |

---

## 🏁 You're All Set!

Everything you need is included. Pick your preferred method and start building!

**Questions?** Check the documentation files above.

**Ready?** → See **BUILD_AND_RUN.md**

---

**Project**: PPT Generator from Web Sources  
**Status**: ✅ Production Ready  
**Version**: 1.0.0  
**Created**: December 2024  

Happy building! 🚀

