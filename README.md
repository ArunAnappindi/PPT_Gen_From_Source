# PPT Generator from Web Sources

A production-ready Java-based application that automatically generates professional PowerPoint presentations from web sources, videos, and audio content.

## Features

✨ **Core Features**
- 🌐 Extract content from multiple web sources (URLs)
- 📺 Support for YouTube video URLs (metadata extraction)
- 🎤 Audio content analysis (when available)
- 📊 Intelligent content summarization
- 🎨 Professional slide generation with Apache POI
- 📚 Automatic glossary creation
- 📖 References slide with source attribution
- ⚡ Async processing for large jobs
- 💾 Local file storage with database tracking

🔧 **Technical Features**
- Spring Boot 3.2 with REST API
- Thymeleaf-based responsive web UI
- H2 in-memory database (replaceable)
- Asynchronous job processing
- Comprehensive error handling
- Structured logging (SLF4J/Logback)
- Production-ready configuration
- Docker & Docker Compose support

## Architecture

```
ppt-generator/
├── src/main/java/com/pptgen/
│   ├── PptGeneratorApplication.java       # Main entry point
│   ├── controller/
│   │   ├── PresentationController.java    # REST API
│   │   └── WebController.java             # Web UI
│   ├── service/
│   │   ├── PresentationService.java       # Orchestration
│   │   ├── ContentFetcherService.java     # Web scraping
│   │   ├── ContentSummarizerService.java  # Content analysis
│   │   └── PresentationGeneratorService.java # PPT generation
│   ├── model/
│   │   └── Presentation.java              # Database entity
│   ├── dto/
│   │   ├── GeneratePresentationRequest.java
│   │   ├── PresentationResponse.java
│   │   └── ExtractedContent.java
│   ├── repository/
│   │   └── PresentationRepository.java    # Data access
│   ├── exception/
│   │   ├── PptGeneratorException.java
│   │   ├── ContentExtractionException.java
│   │   ├── InvalidUrlException.java
│   │   └── PresentationGenerationException.java
│   └── config/
│       └── GlobalExceptionHandler.java    # Error handling
├── src/main/resources/
│   ├── application.yml                    # Configuration
│   └── templates/
│       ├── index.html                     # Home page
│       ├── presentations.html             # List view
│       └── presentation-details.html      # Details page
├── pom.xml                                # Maven dependencies
├── Dockerfile                             # Container image
└── docker-compose.yml                     # Multi-container setup
```

## Prerequisites

- **Java**: OpenJDK 17 or higher
- **Maven**: 3.6+
- **Docker**: (optional) 20.10+
- **Docker Compose**: (optional) 1.29+

## Installation

### Local Development

1. **Clone the repository**
   ```bash
   cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source
   ```

2. **Build the project**
   ```bash
   mvn clean package
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Web UI: http://localhost:8080
   - API Documentation: http://localhost:8080/api/presentations
   - H2 Console (Development): http://localhost:8080/h2-console

### Docker Deployment

#### Option 1: Docker Compose (Recommended for Production)

```bash
# Navigate to project directory
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source

# Build and start containers
docker-compose up --build

# Access application
# http://localhost:8080

# View logs
docker-compose logs -f ppt-generator

# Stop services
docker-compose down
```

#### Option 2: Manual Docker Build

```bash
# Build image
docker build -t ppt-generator:latest .

# Run container
docker run -d \
  --name ppt-generator \
  -p 8080:8080 \
  -v $(pwd)/uploads:/app/uploads \
  -v $(pwd)/logs:/app/logs \
  ppt-generator:latest

# View logs
docker logs -f ppt-generator

# Stop container
docker stop ppt-generator
docker rm ppt-generator
```

## Configuration

### Application Configuration (`application.yml`)

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:pptgen      # Change to PostgreSQL for production
    driver-class-name: org.h2.Driver

server:
  port: 8080

pptgen:
  upload-dir: ./uploads           # PPT storage location
  max-urls-per-request: 10        # Maximum URLs per request
  content-fetch-timeout: 15000    # Timeout in milliseconds
  max-content-length: 1000000     # Max content size in bytes
```

### Environment-Specific Configuration

Create `application-{profile}.yml` files for different environments:

**production.yml**
```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate
  datasource:
    url: jdbc:postgresql://db-server:5432/pptgen
    username: ${DB_USER}
    password: ${DB_PASSWORD}

server:
  port: 8080

pptgen:
  upload-dir: /data/uploads
```

**docker.yml**
```yaml
spring:
  datasource:
    url: jdbc:h2:file:/app/data/pptgen
```

## Usage

### Web Interface

1. **Home Page**: Navigate to `http://localhost:8080`
2. **Enter URLs**: Input one or more web URLs to extract content from
3. **Configure Options**: Choose whether to include summary, glossary, and references
4. **Generate**: Click "Generate Presentation" button
5. **Download**: Once processing completes, download the generated PPT

### REST API

#### Generate Presentation
```bash
curl -X POST http://localhost:8080/api/presentations/generate \
  -H "Content-Type: application/json" \
  -d '{
    "urls": [
      "https://example.com/article1",
      "https://example.com/article2"
    ],
    "title": "My Awesome Presentation",
    "description": "Generated from web sources",
    "includeSummary": true,
    "includeGlossary": true,
    "includeReferences": true
  }'
```

Response:
```json
{
  "id": 1,
  "title": "My Awesome Presentation",
  "status": "PENDING",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

#### Get Presentation Status
```bash
curl http://localhost:8080/api/presentations/1
```

#### Get All Presentations
```bash
curl http://localhost:8080/api/presentations
```

#### Get Presentations by Status
```bash
curl http://localhost:8080/api/presentations/status/COMPLETED
```

#### Download Presentation
```bash
curl http://localhost:8080/api/presentations/1/download -o presentation.pptx
```

## Error Handling

The application implements comprehensive error handling:

- **Invalid URL**: Returns `400 Bad Request` with detailed message
- **Content Extraction Failure**: Partial failures are handled gracefully
- **Generation Timeout**: Jobs timeout after 5 minutes
- **Database Errors**: Detailed error messages logged and returned to user
- **File System Errors**: Automatic cleanup of incomplete files

Example Error Response:
```json
{
  "timestamp": "2024-01-15T10:35:22",
  "status": 400,
  "error": "Invalid URL",
  "message": "Invalid URL provided: not-a-valid-url"
}
```

## Slide Structure

Generated presentations include:

1. **Title Slide**: Presentation title and generation timestamp
2. **Content Slides**: One per URL containing:
   - Title and description
   - Key points extracted from content
   - Content summary
3. **Overview Slide**: Summary of all sources
4. **Glossary Slides**: Important terms and definitions (if enabled)
5. **References Slide**: List of all source URLs (if enabled)
6. **Conclusion Slide**: Thank you slide with closing remarks

## Performance Considerations

### Optimization Tips

- **Batch Processing**: Use async processing for multiple URLs
- **Caching**: Implemented at service layer
- **Content Limits**: Configurable max content length
- **Memory Management**: Spring Boot default heap settings (~512MB)

### Scaling

For production deployments:

1. **Database**: Replace H2 with PostgreSQL or MySQL
2. **File Storage**: Use cloud storage (AWS S3, Azure Blob)
3. **Load Balancer**: Use nginx or AWS ALB
4. **Caching**: Add Redis for session/presentation caching
5. **Queue**: Consider Apache Kafka for job distribution

## Logging

Logs are configured with SLF4J and Logback:

- **Console Logs**: Real-time output for debugging
- **File Logs**: Persistent logs in `logs/ppt-generator.log`
- **Rotation**: Automatic log rotation at 10MB
- **Retention**: 30 days of historical logs

View logs:
```bash
# Local development
tail -f logs/ppt-generator.log

# Docker container
docker-compose logs -f ppt-generator

# Filter by log level
grep ERROR logs/ppt-generator.log
```

## Database

The application uses H2 database by default (suitable for development).

### Production Database Migration to PostgreSQL

1. **Update pom.xml**:
```xml
<dependency>
  <groupId>org.postgresql</groupId>
  <artifactId>postgresql</artifactId>
  <version>42.7.0</version>
</dependency>
```

2. **Update application-production.yml**:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/pptgen
    username: postgres
    password: your_password
    driver-class-name: org.postgresql.Driver
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQL10Dialect
    hibernate:
      ddl-auto: validate
```

3. **Create database**:
```sql
CREATE DATABASE pptgen;
CREATE USER pptgen WITH PASSWORD 'secure_password';
GRANT ALL PRIVILEGES ON DATABASE pptgen TO pptgen;
```

## Development

### Running Tests

```bash
mvn test
```

### Building for Production

```bash
# Build executable JAR
mvn clean package -DskipTests

# Run with production profile
java -Dspring.profiles.active=production -jar target/ppt-generator-from-source-1.0.0.jar
```

### Code Quality

```bash
# Check code style
mvn spotbugs:check

# Run integration tests
mvn verify
```

## Troubleshooting

### Common Issues

**Issue**: "Cannot connect to URL"
- **Solution**: Check internet connection, URL accessibility, and firewall rules

**Issue**: "Out of Memory Error"
- **Solution**: Increase heap size in `JAVA_OPTS`: `-Xmx1g -Xms512m`

**Issue**: "Upload directory not writable"
- **Solution**: Ensure proper permissions: `chmod 777 uploads`

**Issue**: "Database locked"
- **Solution**: Restart application or check for concurrent access

### Debug Mode

Enable debug logging:
```bash
export LOGGING_LEVEL_COM_PPTGEN=DEBUG
mvn spring-boot:run
```

Or set in application.yml:
```yaml
logging:
  level:
    com.pptgen: DEBUG
```

## Security Considerations

- **URL Validation**: All URLs are validated before processing
- **Content Sanitization**: HTML is stripped of potentially harmful content
- **File Storage**: Generated files stored in isolated directory
- **Timeout Protection**: Configurable timeouts prevent hanging requests
- **Rate Limiting**: Consider implementing rate limiting in production

### Production Security Checklist

- [ ] Use HTTPS/TLS for all communications
- [ ] Implement authentication (OAuth2/JWT)
- [ ] Enable CORS restrictions
- [ ] Use environment variables for sensitive config
- [ ] Regular security scanning (OWASP Dependency Check)
- [ ] Implement audit logging
- [ ] Setup firewalls and VPCs

## Support & Contributing

For issues, feature requests, or contributions:
1. Check existing GitHub issues
2. Create detailed issue with steps to reproduce
3. Fork repository and submit pull requests
4. Follow code style guidelines

## License

MIT License - See LICENSE file for details

## Roadmap

- [ ] Advanced summarization with LLMs (OpenAI/Hugging Face)
- [ ] Video transcript extraction (YouTube API)
- [ ] Audio file transcription
- [ ] Template customization
- [ ] Export to PDF, Word formats
- [ ] Collaborative editing
- [ ] Presentation scheduling
- [ ] Analytics dashboard

## Version History

### v1.0.0 (2024-01-15)
- ✅ Initial release
- ✅ Web scraping functionality
- ✅ PPT generation with professional styling
- ✅ REST API
- ✅ Web UI
- ✅ Docker support
- ✅ Comprehensive error handling

