# PagePulse

PagePulse is a Spring Boot REST API that audits a webpage and returns useful information.

## Features

- Accepts a URL
- Fetches webpage content
- Returns HTTP status code
- Returns page title
- Calculates response time
- Returns content length
- Handles invalid URLs and connection errors

## Technologies

- Java 17
- Spring Boot 3.2.5
- Maven
- Jsoup

## API

### POST /api/audit

Request

```json
{
  "url": "https://google.com"
}
```

Response

```json
{
  "url": "https://google.com",
  "statusCode": 200,
  "title": "Google",
  "responseTime": 145,
  "contentLength": 18234,
  "timestamp": "2026-07-24T19:45:00"
}
```

## Run

```bash
mvn spring-boot:run
```

Server:

```
http://localhost:8080
```

Built for Digital Heroes Training Task