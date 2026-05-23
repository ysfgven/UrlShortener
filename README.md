# URL Shortener System
[![Java](https://img.shields.io/badge/Java-23-orange)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0%2B-blue)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.8%2B-red)](https://maven.apache.org/)
[![HikariCP](https://img.shields.io/badge/HikariCP-5.1.0-green)](https://github.com/brettwooldridge/HikariCP)
[![License](https://img.shields.io/badge/License-MIT-yellow)](https://choosealicense.com/licenses/mit/)

A lightweight, backend-focused URL shortener built from scratch using **Java 23** and **MySQL**. The project implements custom Base62 mathematical conversions for URL shortening and adheres to clean architecture principles (DAO pattern, HikariCP connection pooling, externalized configuration).

> **Current State:** CLI-based prototype. A web layer and REST API are planned for future iterations.

---

## Features

* **Custom Base62 Encoding/Decoding:** Converts auto-incremented database IDs into unique, compact short codes (e.g., `1` becomes `b`, `1847` becomes `eT`) and reverses them instantaneously without losing precision.
* **HikariCP Connection Pooling:** Thread-safe connection management ready for multi-threaded environments such as a future REST API layer.
* **Robust Database Integration:** Utilizes MySQL for persistent data storage with optimal data indexing.
* **SQL Injection Prevention:** Implements `PreparedStatement` across all database transactions to ensure complete security against malicious inputs.
* **Automated Key Management:** Safely retrieves auto-incremented primary keys natively using JDBC's `RETURN_GENERATED_KEYS` flag.
* **Flexible Input Parsing:** Accepts both bare short codes (`eT`) and full links (`yusuf.link/eT`) when resolving URLs.
* **Externalized Credentials:** Database credentials loaded from `config.properties`, never hardcoded in source files.
* **Clean & Scalable Architecture:** Decouples business logic, database abstraction, and connection configurations into dedicated layers (`UrlShortener`, `UrlDao`, `DatabaseManager`).

---

## System Architecture

The application follows a modular workflow to achieve a strict separation of concerns:

1. **Database Connection:** Managed globally via `DatabaseManager` using HikariCP for thread-safe pooling.
2. **Data Access Object (DAO):** The `UrlDao` handles all `INSERT` and `SELECT` query executions.
3. **Core Logic:** The `UrlShortener` handles the mathematical abstractions of Base62 encoding and decoding.
4. **Presentation Layer:** An interactive CLI-based `Main` class acting as the orchestrator.

---

## Database Schema

Run the following script in your MySQL instance to prepare the database layer:

```sql
DROP DATABASE IF EXISTS UrlShortenerDB;
CREATE DATABASE UrlShortenerDB;
USE UrlShortenerDB;

CREATE TABLE urls (
    id INT AUTO_INCREMENT PRIMARY KEY,
    LongLink VARCHAR(2048) NOT NULL
);
```

---

## Tech Stack & Dependencies

Language: Java 23

Database: MySQL 8.0+ / 9.0+

Build Tool: Maven

Dependencies:

* `mysql-connector-j` (v9.1.0) — Official JDBC driver for MySQL ecosystem.
* `HikariCP` (v5.1.0) — High-performance JDBC connection pool.
* `slf4j-simple` (v1.7.36) — Logging implementation for HikariCP.

---

## Installation & Setup

**1. Clone the repository:**
```bash
git clone https://github.com/ysfgven/UrlShortener.git
cd UrlShortener
```

**2. Set up the database:**
```bash
mysql -u root -p < schema.sql
```

**3. Configure credentials:**

Open `src/main/resources/config.properties` and fill in your values:
```properties
db.url=jdbc:mysql://localhost:3306/UrlShortenerDB
db.user=your_mysql_user
db.password=your_mysql_password
db.pool.size=10
```

**4. Build & Run:**
```bash
mvn clean package
java -jar target/url-shortener-1.0.0.jar
```

Or run `Main.java` directly from IntelliJ IDEA.

---

## Usage Demonstration

Upon launching the application, an interactive command-line interface handles all operations:

```
[main] INFO com.zaxxer.hikari.HikariDataSource - UrlShortener-Pool - Start completed.
>> Database connection successfully established!

--- URL SHORTENER SYSTEM ---
1. Shorten Long URL
2. Resolve Short Code
3. Exit
Your choice: 1

Enter the long URL to shorten: https://example.com/example/example
>> URL successfully shortened!
>> Short Code : eT
>> Short Link : yusuf.link/eT

Your choice: 2
Enter short code or full link (e.g. yusuf.link/abc): yusuf.link/eT
>> Original URL Found: https://example.com/example/example

Your choice: 3
Exiting system... Goodbye!
```

---

## Known Limitations

* No URL format validation
* No duplicate URL detection
* No click tracking
* No URL expiry
* No unit tests

---

## Future Plans

* Wrap with **Spring Boot** to expose a REST API (`POST /shorten`, `GET /{code}` redirect)
* Simple web interface to shorten and copy links from a browser
* Click tracking and basic analytics
* Docker support for easy deployment

---
**Contact:** [LinkedIn](https://www.linkedin.com/in/yusuf-g%C3%BCven/) | [yusuf.guven0@hotmail.com](mailto:yusuf.guven0@hotmail.com)

---
## License
[MIT](https://choosealicense.com/licenses/mit/)
