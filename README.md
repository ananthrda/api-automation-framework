# API Test Automation Suite (DMARC Analyser)

### 🧩 Overview
This project is an **API automation framework** built using **Java**, **REST Assured**, and **JUnit/TestNG**.  
It validates DMARC report ingestion, retrieval, and metadata workflows through mocked endpoints using **WireMock**.

The suite demonstrates **real-world API behaviors** like pagination, validation, idempotency, authentication, and rate limiting — with rich HTML and Surefire reports for analysis.

---

### 🧱 Tech Stack
| Component | Purpose |
|------------|----------|
| **Java 11+** | Core programming language |
| **REST Assured** | API automation and validation |
| **JUnit 5 / TestNG** | Test orchestration |
| **WireMock** | Mock server to simulate backend API responses |
| **Maven Surefire Plugin** | Generates HTML + XML test reports |

---
## 🗂️ Project Structure

```.
├── pom.xml
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       └── mc
    │   │           └── apitests
    │   │               └── App.java
    │   └── resources
    │       ├── config.properties
    │       ├── contracts
    │       │   └── openapi.yaml
    │       └── wiremock
    │           ├── __files
    │           │   ├── get-domains-200.json
    │           │   ├── get-reports-page1-200.json
    │           │   └── get-reports-page2-200.json
    │           └── mappings
    │               ├── get-domains-200.json
    │               ├── get-reports-400.json
    │               ├── get-reports-missing-params.json
    │               ├── get-reports-page1-200.json
    │               ├── get-reports-page2-200.json
    │               ├── metadata-get-nonexistent-404.json
    │               ├── post-reports-idempotency-key-1-201.json
    │               ├── post-reports-idempotency-key-2-201.json
    │               ├── post-reports-invalidtoken-403.json
    │               ├── post-reports-unauthorized-401.json
    │               ├── rate-limit-1-200.json
    │               ├── rate-limit-2-200.json
    │               ├── rate-limit-3-200.json
    │               ├── rate-limit-4-429.json
    │               ├── reports-delete-success-204.json
    │               ├── reports-ingest-malformed-400.json
    │               ├── reports-ingest-missingfield-400.json
    │               └── reports-ingest-success-201.json
    └── test
        └── java
            └── com
                └── mc
                    └── apitests
                        ├── AppTest.java
                        ├── base
                        │   └── BaseTest.java
                        ├── ingestion
                        ├── metadata
                        ├── mock
                        │   └── WireMockServerSetup.java
                        ├── serving
                        ├── tests
                        │   ├── DomainApiTest.java
                        │   ├── MetadataApiTest.java
                        │   ├── RateLimitTest.java
                        │   └── ReportsApiTest.java
                        └── utils
```

### 🚀 Key Test Scenarios

#### **Reports API**
- ✅ Pagination and boundary validation  
- ✅ Invalid page number → `400 Bad Request`  
- ✅ Missing required field → `400 Validation error`  
- ✅ Malformed JSON → `400 Malformed request`  
- ✅ Valid ingestion → `201 Created`  
- ✅ Idempotency using `Idempotency-Key` header → same response for retries  
- ✅ Delete report → `204 No Content`  

#### **Rate Limiting**
- ✅ Allows first 3 requests → `200 OK`  
- ✅ 4th request triggers limit → `429 Too Many Requests` with `Retry-After` header  

#### **Authentication & Authorization**
- ✅ Missing token → `401 Unauthorized`  
- ✅ Invalid token → `403 Forbidden`

#### **Metadata API**
- ✅ Non-existent metadata ID → `404 Not Found`

#### **Domain API**
- ✅ Returns list of available domains → `200 OK`

### 🧪 How to Run Tests

#### 🪜 Step 1: Clone the project repository
```bash
git clone https://github.com/<your-username>/api-test-automation.git
cd api-test-automation

Step 2: Run all tests

mvn clean test
mvn -Dapi.base=http://localhost:8080 test

Step 3: View results

HTML report: target/surefire-reports/emailable-report.html

XML report: target/surefire-reports/TEST-*.xml


📊 Sample Surefire Report

After running tests, you’ll see a detailed HTML report summarizing:

✅ Total tests executed

🟢 Passed / 🔴 Failed counts
