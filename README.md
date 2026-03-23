# HTTP Response Analyzer

Analyze any URL's performance, compression, caching, and security headers. Get a grade (A-F) with actionable recommendations. Built with **Java 21 and Spring Boot**.

**Live Demo:** [jawadali.dev/tools/http-analyzer](https://jawadali.dev/tools/http-analyzer)

## What It Analyzes

| Category | Checks |
|----------|--------|
| **Timing** | DNS lookup, TCP connect, TLS handshake, TTFB, total response time |
| **Compression** | GZIP/Brotli/Deflate enabled, response size |
| **Caching** | Cache-Control, ETag, Keep-Alive |
| **Security** | HSTS, Content-Security-Policy, X-Frame-Options, X-Content-Type-Options |
| **Score** | Weighted A-F grade based on all factors |

## How It Works

1. User enters a URL
2. Spring Boot's `HttpClient` makes a real HTTP request from the server
3. Measures timing with `System.nanoTime()`
4. Inspects all response headers
5. Scores against performance and security best practices
6. Returns results via HTMX (no page reload)

## Tech Stack

| Layer | Tech |
|-------|------|
| HTTP Client | Java 21 `java.net.http.HttpClient` |
| Backend | Spring Boot 3.2, Thymeleaf |
| Frontend | HTMX, Tailwind CSS |

## Safety

- **5-second timeout** per request
- **Private IP blocking** — localhost, 10.x, 172.x, 192.168.x are rejected
- **Single request only** — not a load tester, won't DDoS anything

## Run Locally

```bash
mvn spring-boot:run
# Open http://localhost:8082
```

## Scoring

| Score | Grade | Meaning |
|-------|-------|---------|
| 90-100 | A | Excellent — fast, compressed, cached, secure |
| 80-89 | B | Good — minor improvements possible |
| 70-79 | C | Fair — missing caching or security headers |
| 60-69 | D | Poor — slow response or no compression |
| 0-59 | F | Failing — multiple critical issues |

## Project Structure

```
src/main/java/dev/jawad/httpanalyzer/
├── HttpAnalyzerApplication.java
├── controller/
│   └── AnalyzerController.java     # Web UI endpoint
├── model/
│   ├── HttpAnalysis.java           # Full analysis result
│   └── AnalysisFinding.java        # Individual finding
└── service/
    └── HttpAnalyzerService.java    # Core analysis engine
```
