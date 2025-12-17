# Quick Reference Guide

## 📌 Essential Information

**Project**: PPT Generator from Web Sources  
**Status**: ✅ Production Ready  
**Language**: Java 17  
**Framework**: Spring Boot 3.2  
**Total Files**: 49

---

## 🚀 Start Application (3 Options)

### Option A: Docker Compose (Easiest)
```bash
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
docker-compose up --build
# Open: http://localhost:8080
```

### Option B: Local Build (Requires Maven)
```bash
# Install Maven first (see MAVEN_SETUP.md)
mvn clean package
mvn spring-boot:run
# Open: http://localhost:8080
```

### Option C: Run Compiled JAR
```bash
java -jar target/ppt-generator-from-source-1.0.0.jar
# Open: http://localhost:8080
```

---

## 📖 Documentation Files (Read These)

| File | Purpose |
|------|---------|
| **README.md** | Complete project overview |
| **BUILD_AND_RUN.md** | How to build and run the app |
| **API.md** | REST API documentation |
| **DEPLOYMENT.md** | Production deployment strategies |
| **MAVEN_SETUP.md** | Maven installation guide |
| **PROJECT_SUMMARY.md** | This project's complete summary |

---

## 💻 Key URLs

- **Web UI**: http://localhost:8080
- **API Base**: http://localhost:8080/api
- **Health Check**: http://localhost:8080/actuator/health
- **H2 Console** (dev): http://localhost:8080/h2-console
  - URL: `jdbc:h2:mem:pptgen`
  - User: `sa`
  - Password: (empty)

---

## 📁 Project Structure

```
src/main/
├── java/com/pptgen/
│   ├── controller/          # REST & Web endpoints
│   ├── service/             # Business logic
│   ├── model/               # Database entities
│   ├── dto/                 # Data transfer objects
│   ├── repository/          # Database access
│   ├── exception/           # Custom exceptions
│   └── config/              # Global config
└── resources/
    ├── application.yml      # Configuration
    └── templates/           # HTML templates

pom.xml                       # Maven dependencies
Dockerfile                    # Container image
docker-compose.yml           # Multi-container setup
```

---

## 🔧 Common Commands

### Build
```bash
mvn clean package           # Full build
mvn clean package -DskipTests  # Skip tests
mvn clean install           # Install to local repo
```

### Run
```bash
mvn spring-boot:run         # Run with Maven
java -jar target/*.jar      # Run compiled JAR
docker-compose up           # Run with Docker
```

### Test
```bash
mvn test                    # Run unit tests
curl http://localhost:8080  # Test API
```

### Logs
```bash
tail -f logs/ppt-generator.log   # View logs
docker-compose logs -f           # Docker logs
docker logs ppt-generator        # Single container logs
```

---

## 🌐 API Endpoints

| Method | Endpoint | Purpose |
|--------|----------|---------|
| **POST** | `/api/presentations/generate` | Create PPT |
| **GET** | `/api/presentations` | List all |
| **GET** | `/api/presentations/{id}` | Get details |
| **GET** | `/api/presentations/status/{status}` | Filter by status |
| **GET** | `/api/presentations/{id}/download` | Download PPT |

### Example Request
```bash
curl -X POST http://localhost:8080/api/presentations/generate \
  -H "Content-Type: application/json" \
  -d '{
    "urls": ["https://example.com"],
    "title": "My Presentation"
  }'
```

---

## 🐛 Troubleshooting

### Maven not found
```bash
# Check version
mvn --version

# If not found, install from: https://maven.apache.org/download.cgi
# Or use Docker instead: docker-compose up --build
```

### Port 8080 in use
```bash
# Find process
netstat -ano | findstr :8080

# Kill it
taskkill /PID <PID> /F

# Or use different port
java -jar target/*.jar --server.port=8081
```

### Application won't start
```bash
# Check logs
cat logs/ppt-generator.log

# Check Java version
java --version
# Should be 17+

# Check database
curl http://localhost:8080/actuator/health
```

### Docker build fails
```bash
# Clean build
docker-compose down
docker system prune -a
docker-compose up --build
```

---

## 📊 Features

✅ Extract content from URLs  
✅ Intelligent summarization  
✅ Professional PPT generation  
✅ Automatic glossary creation  
✅ References slide generation  
✅ Async processing  
✅ Web UI and REST API  
✅ Docker support  
✅ Production logging  
✅ Error handling  

---

## 🔐 Configuration

**Development** (default):
```yaml
Database: H2 (in-memory)
Debug: Enabled
Uploads: ./uploads
```

**Production**:
```yaml
Database: PostgreSQL
Debug: Disabled
Uploads: /data/uploads
SSL: Enabled
```

See `application.yml` to customize.

---

## 🚀 Deployment

### Quick Cloud Deploy
- **Docker**: `docker-compose up`
- **Kubernetes**: See DEPLOYMENT.md
- **AWS**: `eb deploy`
- **Heroku**: `git push heroku main`
- **Azure**: `az container create ...`

---

## 📞 Getting Help

1. **Check README.md** - Overview and features
2. **Check BUILD_AND_RUN.md** - Installation help
3. **Check API.md** - API reference
4. **Check DEPLOYMENT.md** - Deployment help
5. **Check logs** - Application logs for errors

---

## ✨ Next Steps

1. ✅ Review BUILD_AND_RUN.md
2. ✅ Install Maven or Docker
3. ✅ Run application
4. ✅ Access http://localhost:8080
5. ✅ Test with sample URLs
6. ✅ Deploy to production (see DEPLOYMENT.md)

---

## 📋 File Manifest

### Java Source Files (20)
- Application entry point
- 2 Controllers (REST + Web)
- 4 Services (Core logic)
- 1 Entity (Database model)
- 3 DTOs (Data transfer)
- 1 Repository (Database)
- 4 Exceptions (Error types)
- 1 Global exception handler

### Frontend (3 HTML files)
- Home page with generation form
- Presentations list view
- Presentation details page

### Configuration (4 files)
- pom.xml (Maven)
- application.yml (Spring Boot)
- Dockerfile (Container)
- docker-compose.yml (Multi-container)

### Documentation (6 files)
- README.md
- BUILD_AND_RUN.md
- API.md
- DEPLOYMENT.md
- MAVEN_SETUP.md
- PROJECT_SUMMARY.md

### DevOps (3 files)
- .gitignore
- .dockerignore
- Maven wrapper files

---

## 🎯 Success Criteria

✅ Application builds successfully  
✅ Runs on localhost:8080  
✅ Web UI loads and is responsive  
✅ API endpoints respond correctly  
✅ Can generate presentations from URLs  
✅ Downloads PPT files successfully  
✅ Error messages are clear and helpful  
✅ Logs are comprehensive  
✅ Docker images build and run  
✅ Documentation is complete  

---

**Last Updated**: December 2024  
**Version**: 1.0.0  
**Status**: Production Ready ✅

