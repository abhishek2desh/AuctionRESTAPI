# 🔨 AuctionApp v1.0 🚀

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.0-brightgreen?logo=spring)
![Java](https://img.shields.io/badge/Java-21_LTS-orange?logo=openjdk)
![PostgreSQL](https://img.shields.io/badge/Database-PostgreSQL-blue?logo=postgresql)
![Nginx](https://img.shields.io/badge/Proxy-Nginx_SSL-green?logo=nginx)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

A professional-grade, real-time auction system designed for high concurrency and security. This application leverages **Spring Boot 3.4** and **Java 21** to handle the critical "Bid Race" problem and protect against API abuse using a custom rate-limiting infrastructure.

---

## 🏗️ System Architecture

The application is deployed as a micro-ecosystem using Docker, ensuring that the backend is isolated from direct public exposure.

**Traffic Flow:**
`Client` $\xrightarrow{\text{HTTPS (Port 443)}}$ `Nginx (SSL Termination)` $\xrightarrow{\text{HTTP (Port 8080)}}$ `Spring Boot App` $\xrightarrow{\text{SQL}}$ `PostgreSQL`

### 🛠️ Tech Stack
| Component | Technology | Purpose |
| :--- | :--- | :--- |
| **Runtime** | Java 21 (LTS) | High-performance execution & Virtual Threads |
| **Framework** | Spring Boot 3.4 | Core REST API & Dependency Injection |
| **Database** | PostgreSQL 15 | Persistent, ACID-compliant storage |
| **Proxy/SSL** | Nginx | SSL Termination & Reverse Proxying |
| **Documentation**| Swagger UI (OpenAPI 3)| Interactive API testing & documentation |
| **Testing** | Apache Benchmark | Load testing & Rate-limit verification |
| **Deployment** | Docker Compose | Container orchestration |

---

## 🛡️ Engineering Highlights

### ⚡ Optimistic Locking (The "Bid Race" Fix)
I implemented **Optimistic Locking** using the `@Version` annotation in the `Auction` entity.
- The system tracks the version of the `Auction` entity.
- If two requests try to update the price simultaneously, the first one succeeds and increments the version.
- The second request is rejected with a `409 Conflict`, preventing double-wins.

### 🚦 API Rate Limiting
A custom `RateLimitInterceptor` protects the system from abuse.
- **Limit:** 60 requests per minute per IP address.
- **X-Forwarded-For Integration:** Extracts the **real client IP** from Nginx headers to ensure fair limiting.
- **Response:** Returns `HTTP 429 Too Many Requests` when the limit is exceeded.

### 🔒 Secure SSL Termination
Security is handled at the infrastructure level via **Nginx**.
- **SSL Termination:** Nginx handles the HTTPS handshake, reducing CPU load on the Java app.
- **Secret Handshake:** The app only accepts requests containing a shared secret header from Nginx, blocking direct port 8080 access.

---

## 🚀 Getting Started

### Prerequisites
- **JDK 21**
- **Docker & Docker Compose**
- **OpenSSL** (Installed by default on WSL/Linux/Mac)
- **Maven 3.9+**

### Installation & Setup

#### 1. Clone the repository
```bash
git clone https://github.com/yourusername/auction-app.git
cd auction-app
```

#### 2. Generate SSL Certificates (Crucial)
Nginx requires certificates to enable HTTPS. Run this command in your WSL/Git Bash terminal. 
Note: MSYS_NO_PATHCONV=1 is used to prevent path conversion errors in Windows.
```bash
mkdir -p certs
MSYS_NO_PATHCONV=1 openssl req -x509 -nodes -days 365 -newkey rsa:2048 \
  -keyout certs/nginx-selfsigned.key \
  -out certs/nginx-selfsigned.crt \
  -subj "/C=US/ST=NewYork/L=NewYork/O=AuctionApp/CN=localhost"
```

#### 3. Launch the System
Build the project and start the entire stack (App, Database, and Proxy) in detached mode:
```bash
docker compose up --build -d
```


### Testing

#### Load Testing with ab
Verify the rate limiter and system throughput:
```bash
# Send 100 requests with 5 concurrent users
ab -n 100 -c 5 https://localhost/v1/items
1
```


#### Functional Test Suit
Execute the automated test suite to verify the end-to-end bidding flow:
```bash
chmod +x scripts/test_auction.sh
./scripts/test_auction.sh
```


🤝 Contributing
Fork the project $\rightarrow$ Create Feature Branch $\rightarrow$ Commit changes $\rightarrow$ Push to Branch $\rightarrow$ Open Pull Request.
