# Deployment Guide

## Local Development Setup

### Prerequisites
- Java 17+
- Maven 3.6+
- Git

### Quick Start
```bash
# Clone and navigate
cd C:\Users\sandh\IdeaProjects\New_Ideas\PPT_Gen_From_Source

# Build
mvn clean package

# Run
mvn spring-boot:run

# Access: http://localhost:8080
```

## Docker Deployment

### Single Container Deployment

```bash
# Build image
docker build -t ppt-generator:latest .

# Run container
docker run -d \
  --name ppt-gen \
  -p 8080:8080 \
  -v $(pwd)/uploads:/app/uploads \
  -e JAVA_OPTS="-Xmx512m -Xms256m" \
  ppt-generator:latest

# Verify
curl http://localhost:8080
```

### Docker Compose Deployment (Recommended)

```bash
# Start services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop services
docker-compose down

# View status
docker-compose ps
```

## Kubernetes Deployment

### Prerequisites
- Kubernetes cluster (1.20+)
- kubectl configured
- Docker registry access

### Create Deployment Resources

**deployment.yaml**
```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: ppt-generator
  labels:
    app: ppt-generator
spec:
  replicas: 3
  selector:
    matchLabels:
      app: ppt-generator
  template:
    metadata:
      labels:
        app: ppt-generator
    spec:
      containers:
      - name: ppt-generator
        image: your-registry/ppt-generator:latest
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_PROFILES_ACTIVE
          value: "kubernetes"
        - name: JAVA_OPTS
          value: "-Xmx1g -Xms512m"
        resources:
          requests:
            memory: "512Mi"
            cpu: "250m"
          limits:
            memory: "1Gi"
            cpu: "500m"
        livenessProbe:
          httpGet:
            path: /
            port: 8080
          initialDelaySeconds: 30
          periodSeconds: 10
        readinessProbe:
          httpGet:
            path: /
            port: 8080
          initialDelaySeconds: 10
          periodSeconds: 5
        volumeMounts:
        - name: uploads
          mountPath: /app/uploads
      volumes:
      - name: uploads
        emptyDir: {}
---
apiVersion: v1
kind: Service
metadata:
  name: ppt-generator-service
spec:
  selector:
    app: ppt-generator
  ports:
  - protocol: TCP
    port: 80
    targetPort: 8080
  type: LoadBalancer
```

### Deploy to Kubernetes

```bash
# Create namespace
kubectl create namespace ppt-gen

# Deploy
kubectl apply -f deployment.yaml -n ppt-gen

# Check deployment
kubectl get pods -n ppt-gen
kubectl logs -f deployment/ppt-generator -n ppt-gen

# Access service
kubectl port-forward service/ppt-generator-service 8080:80 -n ppt-gen
```

## Cloud Platform Deployments

### AWS Elastic Beanstalk

```bash
# Install EB CLI
pip install awsebcli

# Initialize
eb init -p "Docker running on 64bit Amazon Linux 2" ppt-generator

# Create environment
eb create ppt-gen-env

# Deploy
eb deploy

# Open application
eb open
```

### AWS ECS with Fargate

```bash
# Push image to ECR
aws ecr get-login-password | docker login --username AWS --password-stdin your-account.dkr.ecr.region.amazonaws.com
docker tag ppt-generator:latest your-account.dkr.ecr.region.amazonaws.com/ppt-generator:latest
docker push your-account.dkr.ecr.region.amazonaws.com/ppt-generator:latest

# Create Fargate task definition (use ECS console or CLI)
# Deploy service
```

### Azure Container Instances

```bash
# Login to Azure
az login

# Create resource group
az group create --name ppt-gen-rg --location eastus

# Deploy container
az container create \
  --resource-group ppt-gen-rg \
  --name ppt-generator \
  --image your-registry/ppt-generator:latest \
  --ports 8080 \
  --environment-variables JAVA_OPTS="-Xmx512m"

# Get IP
az container show --resource-group ppt-gen-rg --name ppt-generator \
  --query ipAddress.ip --output tsv
```

### Heroku Deployment

```bash
# Login
heroku login

# Create app
heroku create ppt-generator-app

# Add Procfile
echo "web: java -Dserver.port=\$PORT \$JAVA_OPTS -jar target/ppt-generator-*.jar" > Procfile

# Deploy
git push heroku main

# View logs
heroku logs --tail
```

## Production Configuration

### Environment Variables

Create `.env.production`:
```bash
SPRING_PROFILES_ACTIVE=production
SPRING_DATASOURCE_URL=jdbc:postgresql://db-server:5432/pptgen
SPRING_DATASOURCE_USERNAME=pptgen
SPRING_DATASOURCE_PASSWORD=secure_password
PPTGEN_UPLOAD_DIR=/data/uploads
JAVA_OPTS=-Xmx2g -Xms1g
```

### Database Setup (PostgreSQL)

```sql
-- Connect as admin
CREATE DATABASE pptgen;
CREATE USER pptgen WITH PASSWORD 'secure_password';
GRANT ALL PRIVILEGES ON DATABASE pptgen TO pptgen;

-- Enable required extensions (if using advanced features)
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
```

### SSL/TLS Configuration

Add to `application-production.yml`:
```yaml
server:
  ssl:
    key-store: /etc/ssl/ppt-generator.jks
    key-store-password: ${SSL_KEYSTORE_PASSWORD}
    key-store-type: PKCS12
  port: 443
```

### Nginx Reverse Proxy

```nginx
upstream ppt_generator {
    server localhost:8080;
}

server {
    listen 80;
    server_name ppt-generator.example.com;
    return 301 https://$server_name$request_uri;
}

server {
    listen 443 ssl;
    server_name ppt-generator.example.com;

    ssl_certificate /etc/letsencrypt/live/ppt-generator.example.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/ppt-generator.example.com/privkey.pem;

    ssl_protocols TLSv1.2 TLSv1.3;
    ssl_ciphers HIGH:!aNULL:!MD5;

    client_max_body_size 100M;

    gzip on;
    gzip_types text/plain text/css application/json application/javascript;

    location / {
        proxy_pass http://ppt_generator;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
        proxy_connect_timeout 60s;
        proxy_send_timeout 60s;
        proxy_read_timeout 60s;
    }

    location /health {
        access_log off;
        proxy_pass http://ppt_generator;
    }
}
```

### Systemd Service (Linux)

Create `/etc/systemd/system/ppt-generator.service`:
```ini
[Unit]
Description=PPT Generator Application
After=network.target

[Service]
Type=simple
User=pptgen
WorkingDirectory=/opt/ppt-generator
Environment="SPRING_PROFILES_ACTIVE=production"
Environment="JAVA_OPTS=-Xmx2g -Xms1g"
ExecStart=/usr/bin/java -jar ppt-generator-1.0.0.jar
Restart=on-failure
RestartSec=10

[Install]
WantedBy=multi-user.target
```

Enable and start:
```bash
sudo systemctl daemon-reload
sudo systemctl enable ppt-generator
sudo systemctl start ppt-generator
sudo systemctl status ppt-generator
```

## Monitoring & Logging

### Application Metrics

Add Spring Boot Actuator (already in pom.xml):
```bash
# Access metrics
curl http://localhost:8080/actuator/metrics

# JVM memory
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

### Log Aggregation (ELK Stack)

**logback-spring.xml** (add to resources):
```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <springProperty name="LOG_FILE" source="logging.file.name"/>
    
    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>${LOG_FILE}</file>
        <encoder>
            <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
        <rollingPolicy class="ch.qos.logback.core.rolling.SizeAndTimeBasedRollingPolicy">
            <fileNamePattern>${LOG_FILE}.%d{yyyy-MM-dd}.%i.gz</fileNamePattern>
            <maxFileSize>10MB</maxFileSize>
            <maxHistory>30</maxHistory>
        </rollingPolicy>
    </appender>

    <root level="INFO">
        <appender-ref ref="FILE"/>
    </root>
</configuration>
```

### Health Checks

```bash
# Liveness probe
curl http://localhost:8080/

# Detailed health
curl http://localhost:8080/actuator/health
```

## Backup & Recovery

### Database Backup

```bash
# PostgreSQL backup
pg_dump -U pptgen pptgen > backup_$(date +%Y%m%d_%H%M%S).sql

# Restore
psql -U pptgen pptgen < backup.sql
```

### File Backup

```bash
# Backup generated presentations
tar -czf presentations_backup_$(date +%Y%m%d).tar.gz uploads/

# Restore
tar -xzf presentations_backup.tar.gz
```

## Troubleshooting

### Check Application Status
```bash
# Docker
docker ps -a
docker logs ppt-generator

# Kubernetes
kubectl get pods
kubectl describe pod ppt-generator-xxx
kubectl logs ppt-generator-xxx

# Local
curl http://localhost:8080/actuator/health
```

### Performance Issues
```bash
# Check memory usage
docker stats ppt-generator

# Increase memory limit
docker update --memory 2g ppt-generator

# Kubernetes - update resources
kubectl set resources deployment ppt-generator -c=ppt-generator --limits=memory=2Gi
```

### Database Connection Issues
```bash
# Test connection
telnet db-server 5432

# Check logs
docker logs ppt-generator | grep -i database
```

## Scaling

### Horizontal Scaling (Multiple Instances)

With Docker Compose:
```bash
docker-compose up --scale ppt-generator=3
```

With Kubernetes:
```bash
kubectl scale deployment ppt-generator --replicas=5
```

### Load Balancing
- Use Docker Swarm for simple load balancing
- Use Kubernetes Service for automatic load balancing
- Use nginx/HAProxy for external load balancing

## Disaster Recovery Plan

1. **Backup Schedule**: Daily automated backups
2. **Retention**: Keep 30 days of backups
3. **Testing**: Monthly restore tests
4. **RTO**: 1 hour maximum
5. **RPO**: Last 24 hours of data

## Checklist for Production Deployment

- [ ] Database configured and tested
- [ ] SSL/TLS certificates installed
- [ ] Backup strategy implemented
- [ ] Monitoring and logging enabled
- [ ] Load balancer configured
- [ ] Health checks passing
- [ ] Performance tested under load
- [ ] Security audit completed
- [ ] Documentation updated
- [ ] Team trained on operations

