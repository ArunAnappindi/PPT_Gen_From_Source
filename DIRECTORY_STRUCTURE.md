# Project Directory Structure

## Complete File Organization

```
PPT_Gen_From_Source/                    # Root directory
│
├── 📚 DOCUMENTATION FILES (Read These First!)
│   ├── START_HERE.md                   # ⭐ Begin here
│   ├── QUICK_REFERENCE.md              # Quick commands & URLs
│   ├── BUILD_AND_RUN.md                # How to build & run
│   ├── README.md                       # Full project overview
│   ├── API.md                          # REST API documentation
│   ├── DEPLOYMENT.md                   # Production deployment
│   ├── MAVEN_SETUP.md                  # Maven installation
│   └── PROJECT_SUMMARY.md              # Complete specifications
│
├── 🔧 BUILD & CONFIGURATION
│   ├── pom.xml                         # Maven project config
│   ├── Dockerfile                      # Container image
│   ├── docker-compose.yml              # Multi-container setup
│   ├── .dockerignore                   # Docker build ignore
│   ├── .gitignore                      # Git ignore patterns
│   └── .mvn/wrapper/                   # Maven wrapper files
│       ├── mvnw                        # Linux Maven wrapper
│       ├── mvnw.cmd                    # Windows Maven wrapper
│       └── maven-wrapper.properties    # Wrapper configuration
│
├── 📦 MAIN SOURCE CODE
│   └── src/main/java/com/pptgen/       # Main source directory
│       │
│       ├── PptGeneratorApplication.java       # Entry point
│       │
│       ├── 🌐 CONTROLLERS (REST & Web)
│       │   ├── PresentationController.java    # REST API endpoints
│       │   └── WebController.java            # Web UI routes
│       │
│       ├── ⚙️ SERVICES (Business Logic)
│       │   ├── PresentationService.java      # Orchestration
│       │   ├── ContentFetcherService.java    # URL content extraction
│       │   ├── ContentSummarizerService.java # Content analysis
│       │   └── PresentationGeneratorService.java # PPT creation
│       │
│       ├── 📊 DATA LAYER
│       │   ├── model/
│       │   │   └── Presentation.java         # Database entity
│       │   ├── dto/                          # Data Transfer Objects
│       │   │   ├── GeneratePresentationRequest.java
│       │   │   ├── PresentationResponse.java
│       │   │   └── ExtractedContent.java
│       │   └── repository/
│       │       └── PresentationRepository.java # Database access
│       │
│       ├── ⚠️ ERROR HANDLING
│       │   ├── exception/                    # Custom exceptions
│       │   │   ├── PptGeneratorException.java
│       │   │   ├── ContentExtractionException.java
│       │   │   ├── InvalidUrlException.java
│       │   │   └── PresentationGenerationException.java
│       │   └── config/
│       │       └── GlobalExceptionHandler.java # Global error handler
│       │
│       └── 🔧 CONFIGURATION
│
├── 📋 TEMPLATES & RESOURCES
│   └── src/main/resources/
│       ├── application.yml              # Spring Boot configuration
│       └── templates/                   # Thymeleaf HTML templates
│           ├── index.html               # Home page & generation form
│           ├── presentations.html       # Presentations list view
│           └── presentation-details.html # Presentation details page
│
├── 🧪 TEST SOURCE CODE
│   └── src/test/java/                  # Unit tests (to be added)
│       └── com/pptgen/
│
├── 📁 RUNTIME DIRECTORIES (Created at runtime)
│   ├── uploads/                         # Generated PPT files
│   ├── logs/                            # Application logs
│   │   └── ppt-generator.log            # Main log file
│   ├── target/                          # Build output
│   │   └── ppt-generator-from-source-1.0.0.jar
│   └── .mvn/repository/                 # Maven dependencies cache
│
└── 🛠️ HELPER FILES
    ├── install-maven-wrapper.ps1        # Maven setup script
    ├── .idea/                           # IDE configuration
    └── .git/                            # Git repository


```

## 📊 File Statistics

| Category | Count | Files |
|----------|-------|-------|
| **Java Source** | 20 | Controllers, Services, Models, Exceptions |
| **HTML Templates** | 3 | index.html, presentations.html, details.html |
| **Configuration** | 4 | pom.xml, application.yml, Dockerfile, docker-compose.yml |
| **Documentation** | 8 | README.md, API.md, DEPLOYMENT.md, etc. |
| **Build/DevOps** | 6 | Maven wrapper, .dockerignore, .gitignore, etc. |
| **Total** | **41+** | (Plus runtime-generated files) |

---

## 📂 Directory Purpose Guide

### `src/main/java/com/pptgen/`
Contains all backend Java code organized by functionality.

### `src/main/resources/`
Contains configuration and template files.

### `uploads/`
Generated PowerPoint files are stored here (created at runtime).

### `logs/`
Application logs are written here (created at runtime).

### `target/`
Build output directory (created after `mvn package`).

---

## 🔄 Key Connections

```
User Request (Web/API)
    ↓
PresentationController / WebController
    ↓
PresentationService (orchestration)
    ↓
ContentFetcherService (extract URLs)
    ↓
ContentSummarizerService (analyze)
    ↓
PresentationGeneratorService (create PPT)
    ↓
PresentationRepository (save to DB)
    ↓
Presentation entity (database)
    ↓
Generated PPT file (uploads/ folder)
    ↓
User downloads file
```

---

## 🎯 Which Files to Read

### For Getting Started
1. **START_HERE.md** - Read first
2. **QUICK_REFERENCE.md** - Quick commands
3. **BUILD_AND_RUN.md** - Installation
4. Open http://localhost:8080

### For Understanding the Code
1. **README.md** - Architecture overview
2. **src/main/java/com/pptgen/** - Explore source
3. Browse controller → service → model layers

### For API Integration
1. **API.md** - Endpoints & examples
2. Test with curl/Postman
3. Integrate into your app

### For Production Deployment
1. **DEPLOYMENT.md** - Choose deployment method
2. Follow cloud-specific instructions
3. Configure environment variables
4. Deploy and monitor

---

## 🔍 File Relationships

```
pom.xml
    ↓
    Defines all dependencies
    ├→ Spring Boot 3.2
    ├→ Apache POI (PPT generation)
    ├→ Jsoup (web scraping)
    ├→ Thymeleaf (templates)
    └→ H2 Database

application.yml
    ↓
    Configures Spring Boot
    ├→ Database settings
    ├→ Server port
    ├→ Logging
    └→ Custom properties

Java Source Files
    ↓
    Controllers → Services → Repositories → Database
    
Templates (HTML)
    ↓
    Rendered by Thymeleaf
    └→ Served to browser

Dockerfile
    ↓
    Container image
    └→ Used by docker-compose.yml

docker-compose.yml
    ↓
    Orchestrates containers
    └→ Sets up network & volumes
```

---

## 🚀 From Setup to Deployment

```
1. Clone/Setup
   ├─ Read START_HERE.md
   └─ Choose method (Docker or Maven)

2. Build
   ├─ Maven: mvn clean package
   └─ Docker: docker-compose up --build

3. Test
   ├─ Access http://localhost:8080
   ├─ Test API endpoints
   └─ Generate sample presentation

4. Configure
   ├─ Edit application.yml if needed
   ├─ Set environment variables
   └─ Configure database (prod)

5. Deploy
   ├─ Choose platform (see DEPLOYMENT.md)
   ├─ Follow specific guide
   └─ Monitor & maintain

6. Maintain
   ├─ Check logs
   ├─ Monitor performance
   └─ Apply updates
```

---

## 💾 Database Schema

Generated automatically by Hibernate (JPA).

### Presentation Table
```sql
CREATE TABLE presentations (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description VARCHAR(2000),
    status VARCHAR(50) NOT NULL,
    file_path VARCHAR(500),
    source_urls VARCHAR(5000),
    error_message VARCHAR(5000),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 🔐 Security & Access

- **Java files**: All in `src/main/java` with package protection
- **Resources**: All in `src/main/resources` with restricted access
- **Uploads**: Stored in `uploads/` with permissions control
- **Logs**: Stored in `logs/` with restricted access
- **Database**: H2 in-memory or PostgreSQL with credentials

---

## 📱 Frontend Structure

### index.html (Home Page)
- URL input form (support multiple URLs)
- Presentation options (summary, glossary, references)
- Recent presentations list
- Statistics display

### presentations.html (List Page)
- All presentations table
- Filter by status
- View and download options
- Creation date sorting

### presentation-details.html (Details Page)
- Presentation metadata
- Source URLs
- Status and progress
- Download button
- Error messages (if any)

---

## 🔧 Configuration Layers

1. **Default** (application.yml)
   - Base configuration
   - Development settings

2. **Profile-Specific** (application-{profile}.yml)
   - environment-specific overrides
   - dev, test, prod, docker profiles

3. **Environment Variables**
   - Override application.yml
   - Set at deployment time
   - Secure credentials

4. **System Properties**
   - Command-line overrides
   - Runtime adjustments

---

## 📈 Project Growth Path

```
v1.0.0 (Current)
├─ Web content extraction
├─ Basic summarization
├─ PPT generation
└─ Web UI & API

v1.1.0 (Future)
├─ YouTube transcript support
├─ Better NLP summarization
└─ PDF export

v2.0.0 (Future)
├─ Template customization
├─ Batch processing
├─ Authentication
└─ Advanced analytics
```

---

## ✅ Deliverables Checklist

- ✅ 20+ Java source files
- ✅ 3 HTML templates
- ✅ 8 documentation files
- ✅ Docker support
- ✅ Maven configuration
- ✅ Database layer
- ✅ REST API
- ✅ Web UI
- ✅ Error handling
- ✅ Logging
- ✅ Configuration management
- ✅ Deployment guides

---

## 🎓 Learning Resources by File

- **Controllers**: How HTTP requests are handled
- **Services**: Business logic implementation
- **Repository**: Database operations
- **DTOs**: Data structure patterns
- **Exceptions**: Error handling patterns
- **Templates**: MVC patterns with Thymeleaf
- **Configuration**: Spring Boot setup
- **pom.xml**: Dependency management

---

**Project Structure Version**: 1.0.0  
**Last Updated**: December 2024  
**Status**: ✅ Complete & Production Ready

