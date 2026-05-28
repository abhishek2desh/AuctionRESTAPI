# 🔨 AuctionApp v1 🚀

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen?logo=spring)
![Java](https://img.shields.io/badge/Java-17+-orange?logo=openjdk)
![H2 Database](https://img.shields.io/badge/Database-H2_In--Memory-blue?logo=h2)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

A high-performance, real-time auction system built with **Spring Boot**. This application allows users to list items, manage auction lifecycles, and place bids with built-in protections against race conditions and API abuse.

---

## 🛠️ Tech Stack & Tools

| Component | Technology | Purpose |
| :--- | :--- | :--- |
| **Backend** | Java 17 / Spring Boot 3 | Core business logic and REST API |
| **Persistence** | Spring Data JPA | ORM for database management |
| **Database** | H2 In-Memory DB | Fast development and testing environment |
| **Documentation** | Swagger UI (OpenAPI 3) | Interactive API exploration |
| **Testing** | Apache Benchmark (ab) | Performance and Rate-Limit testing |
| **Tooling** | IntelliJ IDEA / Maven | IDE and Dependency Management |

---

## 📐 Database Schema

The system uses a relational model to ensure data integrity and ACID compliance.

### Entity Relationship Overview
- **Users** $\rightarrow$ Can list multiple **Items** (Sellers) and place multiple **Bids** (Buyers).
- **Items** $\rightarrow$ Belong to a **Category** and are linked to one **Auction**.
- **Auctions** $\rightarrow$ Track the current highest bid and the timing state (`PENDING`, `ACTIVE`, `CLOSED`).
- **Bids** $\rightarrow$ A historical log of all bid attempts linked to a user and an auction.
- **Transactions** $\rightarrow$ Finalized payments after an auction concludes.

### Schema Table Detail
| Table | Key Responsibility | Critical Columns |
| :--- | :--- | :--- |
| `Users` | Identity & Roles | `username`, `email`, `role` |
| `Items` | Product Details | `starting_price`, `reserve_price` |
| `Auctions` | Event Timing | `current_bid`, `status`, `version` |
| `Bids` | Bid History | `bid_amount`, `bid_time` |
| `Transactions` | Payment Log | `amount`, `payment_status` |

---

## 🛡️ Engineering Highlights

### 1. Concurrency Control (Optimistic Locking)
To prevent the **"Bid Race"** (where two users bid the same amount at the exact same millisecond), I implemented **Optimistic Locking** using the `@Version` annotation in the `Auction` entity.
- If two requests attempt to update the `currentBid` simultaneously, Hibernate detects the version mismatch.
- The first request succeeds, and the second is rejected, forcing the user to bid higher.

### 2. API Rate Limiting
To protect the server from DDoS attacks or script abuse, a custom `RateLimitInterceptor` was implemented.
- **Limit:** 60 requests per minute per IP address.
- **Mechanism:** Uses a `ConcurrentHashMap` to track request counts and a `@Scheduled` task to reset the counters every 60 seconds.
- **Response:** Returns `HTTP 429 Too Many Requests` when the limit is exceeded.

---

## 🚀 Getting Started

### Prerequisites
- JDK 17 or higher
- Maven 3.6+

### Installation
1. **Clone the repo**
   ```bash
   git clone https://github.com/yourusername/auction-app.git
   cd auction-app
