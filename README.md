## Chat Storage Microservice With Java 8, MySQL  ##

Backend microservice to store and manage chat sessions/messages for a AI chatbot.

## Apllication Features  ## 
  Create/list/rename/favorite/delete chat sessions
  Add/list messages with optional retrieved context
  API key auth via `X-API-KEY`
  Centralized logging & global error handling
  **Swagger UI** (`/swagger-ui.html`), **Health** (`/actuator/health`)
  **CORS** configurable via env
  **Pagination** on list endpoints

## DB (MySQL)
Need JDK8, MAVEN, MySQL 8 DB

## DB_URL="jdbc:mysql://localhost:3306/chat" DB_USER="root" DB_PASSWORD="password" API_KEY="nidhiyakey" mvn spring-boot:run

App: http://localhost:8080  
Swagger: http://localhost:8080/swagger-ui.html  
Health: http://localhost:8080/actuator/health

## Propery file
See `application.yml` for variables you can set:
- `DB_URL`, `DB_USER`, `DB_PASSWORD`
- `API_KEY`
- `PORT`
- `ALLOWED_ORIGINS`

## API (examples)
### Create session
```
POST /api/sessions
{"userId":"u1","title":"First chat"}
```

### List sessions
```
GET /api/sessions?userId=u1&page=0&size=20
```

### Rename session
```
PATCH /api/sessions/{id}/title?userId=u1
{"title":"New title"}
```

### Favorite toggle
```
PATCH /api/sessions/{id}/favorite?userId=u1
{"favorite":true}
```

### Delete session
```
DELETE /api/sessions/{id}?userId=u1
```

### Add message
```
POST /api/sessions/{id}/messages?userId=u1
{"sender":"USER","content":"Hi","context":"retrieved docs..."}
```

### List messages
```
GET /api/sessions/{id}/messages?userId=u1&page=0&size=50
```

## Tests
```bash
mvn test
```
