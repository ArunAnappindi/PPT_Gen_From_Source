# API Documentation

## Base URL
```
http://localhost:8080/api
```

## Authentication
Currently, the API is open without authentication. For production, implement OAuth2 or JWT.

## Error Handling

All error responses follow this format:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Error Type",
  "message": "Detailed error message",
  "fields": {} // Optional: validation errors
}
```

### HTTP Status Codes
- `200 OK`: Successful GET request
- `201 Created`: Resource created successfully
- `202 Accepted`: Request accepted for async processing
- `400 Bad Request`: Invalid input parameters
- `404 Not Found`: Resource not found
- `422 Unprocessable Entity`: Content extraction failed
- `500 Internal Server Error`: Server error

## Endpoints

### 1. Generate Presentation

**POST** `/presentations/generate`

Generate a new presentation from web sources.

**Request Body**:
```json
{
  "urls": [
    "https://en.wikipedia.org/wiki/Machine_Learning",
    "https://example.com/ai-trends"
  ],
  "title": "Artificial Intelligence Overview",
  "description": "A comprehensive overview of AI and ML",
  "includeSummary": true,
  "includeGlossary": true,
  "includeReferences": true
}
```

**Parameters**:
- `urls` (array, required): List of URLs to extract content from
  - Must be valid HTTP(S) URLs
  - Maximum 10 URLs per request
  - Minimum 1 URL
- `title` (string, required): Presentation title
  - Maximum 255 characters
- `description` (string, optional): Presentation description
- `includeSummary` (boolean, optional): Add overview slide (default: true)
- `includeGlossary` (boolean, optional): Add glossary slides (default: true)
- `includeReferences` (boolean, optional): Add references slide (default: true)

**Response**: `202 Accepted`
```json
{
  "id": 1,
  "title": "Artificial Intelligence Overview",
  "description": "A comprehensive overview of AI and ML",
  "status": "PENDING",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

**Error Examples**:

Invalid URL:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Invalid URL",
  "message": "Invalid URL provided: not-a-url"
}
```

No valid URLs:
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "No valid URLs provided in the request"
}
```

**Example cURL**:
```bash
curl -X POST http://localhost:8080/api/presentations/generate \
  -H "Content-Type: application/json" \
  -d '{
    "urls": ["https://example.com"],
    "title": "My Presentation"
  }'
```

---

### 2. Get Presentation by ID

**GET** `/presentations/{id}`

Retrieve presentation details including status and metadata.

**Path Parameters**:
- `id` (integer, required): Presentation ID

**Response**: `200 OK`
```json
{
  "id": 1,
  "title": "Artificial Intelligence Overview",
  "description": "A comprehensive overview of AI and ML",
  "status": "PROCESSING",
  "downloadUrl": "/api/presentations/1/download",
  "errorMessage": null,
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:35:00"
}
```

**Status Values**:
- `PENDING`: Waiting to be processed
- `PROCESSING`: Currently generating presentation
- `COMPLETED`: Successfully generated
- `FAILED`: Generation failed

**Error Response**: `404 Not Found`
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Presentation not found with ID: 999"
}
```

**Example cURL**:
```bash
curl http://localhost:8080/api/presentations/1
```

---

### 3. Get All Presentations

**GET** `/presentations`

Retrieve all presentations with pagination support (optional in future).

**Query Parameters**: None (pagination to be added)

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "title": "AI Overview",
    "status": "COMPLETED",
    "downloadUrl": "/api/presentations/1/download",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:35:00"
  },
  {
    "id": 2,
    "title": "Web Development Trends",
    "status": "PROCESSING",
    "downloadUrl": null,
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": "2024-01-15T11:05:00"
  }
]
```

**Example cURL**:
```bash
curl http://localhost:8080/api/presentations
```

---

### 4. Get Presentations by Status

**GET** `/presentations/status/{status}`

Filter presentations by their current status.

**Path Parameters**:
- `status` (string, required): One of `PENDING`, `PROCESSING`, `COMPLETED`, `FAILED`

**Response**: `200 OK`
```json
[
  {
    "id": 1,
    "title": "AI Overview",
    "status": "COMPLETED",
    "downloadUrl": "/api/presentations/1/download",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:35:00"
  }
]
```

**Error Response**: `400 Bad Request`
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid status: INVALID_STATUS"
}
```

**Example cURL**:
```bash
# Get all completed presentations
curl http://localhost:8080/api/presentations/status/COMPLETED

# Get all failed presentations
curl http://localhost:8080/api/presentations/status/FAILED
```

---

### 5. Download Presentation

**GET** `/presentations/{id}/download`

Download the generated PowerPoint file.

**Path Parameters**:
- `id` (integer, required): Presentation ID

**Prerequisites**:
- Presentation status must be `COMPLETED`
- File must exist on the server

**Response**: `200 OK` with binary file data
```
Content-Type: application/vnd.openxmlformats-officedocument.presentationml.presentation
Content-Disposition: attachment; filename="ai-overview_20240115_103000.pptx"
```

**Error Responses**:

Not Found (404):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Presentation not found with ID: 999"
}
```

Still Processing (400):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Presentation ID 1 is not ready for download. Status: PROCESSING"
}
```

File Missing (404):
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "File not found for presentation"
}
```

**Example cURL**:
```bash
# Download and save file
curl -o my_presentation.pptx \
  -H "Content-Type: application/json" \
  http://localhost:8080/api/presentations/1/download

# With progress indicator
curl --progress-bar -o my_presentation.pptx \
  http://localhost:8080/api/presentations/1/download
```

---

## Request/Response Examples

### Complete Workflow Example

#### Step 1: Create Presentation Request
```bash
curl -X POST http://localhost:8080/api/presentations/generate \
  -H "Content-Type: application/json" \
  -d '{
    "urls": [
      "https://en.wikipedia.org/wiki/Cloud_computing",
      "https://aws.amazon.com/what-is-cloud-computing/"
    ],
    "title": "Cloud Computing Essentials",
    "description": "Understanding cloud computing technology",
    "includeSummary": true,
    "includeGlossary": true,
    "includeReferences": true
  }'
```

Response:
```json
{
  "id": 5,
  "title": "Cloud Computing Essentials",
  "description": "Understanding cloud computing technology",
  "status": "PENDING",
  "createdAt": "2024-01-15T14:00:00",
  "updatedAt": "2024-01-15T14:00:00"
}
```

#### Step 2: Poll Status
```bash
curl http://localhost:8080/api/presentations/5
```

Response (while processing):
```json
{
  "id": 5,
  "title": "Cloud Computing Essentials",
  "status": "PROCESSING",
  "updatedAt": "2024-01-15T14:00:15"
}
```

Response (after completion):
```json
{
  "id": 5,
  "title": "Cloud Computing Essentials",
  "status": "COMPLETED",
  "downloadUrl": "/api/presentations/5/download",
  "updatedAt": "2024-01-15T14:01:30"
}
```

#### Step 3: Download File
```bash
curl -o cloud-computing.pptx \
  http://localhost:8080/api/presentations/5/download
```

---

## Rate Limiting (Future)

Currently no rate limiting. For production, implement:
- 100 requests per hour per IP
- 10 concurrent presentations per user
- 5 minute job timeout

## Versioning

API Version: `v1` (implied in base URL `/api`)

Future versions will be at `/api/v2/`, etc.

## Pagination (Future)

Will support:
- `?page=0&size=20`
- `?sort=createdAt,desc`

## Filtering (Future)

Will support:
- `?title=keyword`
- `?status=COMPLETED`
- `?createdAfter=2024-01-01`

