A Java-based Spring Boot application demonstrating the integration and usage of **Apache Ignite 3** as an In-Memory Data Grid (IMDG).this project simulates a telecom subscriber management system utilizing Ignite's Thin Client API and pure SQL queries.

## 🚀 Features

- **In-Memory Data Grid Integration:** Connects to a local Apache Ignite 3 node via the Thin Client API (Port 10800).
- **Automated Schema Management:** Dynamically drops and creates the `Subscriber` table upon execution.
- **Telecom Usage Simulation:** 
  - Inserts dummy subscribers with initial zero usage.
  - Simulates real-world network activity by adding random Data (MB), SMS, and Call (minutes) usage.
  - Updates records entirely in memory for ultra-low latency.
- **Pure SQL Implementation:** Avoids Object-Relational mapping mismatches by using pure SQL for `CREATE`, `INSERT`, `UPDATE`, and `SELECT` operations.

## 🛠️ Tech Stack

- **Java 21**
- **Spring Boot 3.x**
- **Apache Ignite 3.0.0**
- **Docker**

## 📦 Prerequisites

Before running the application, ensure you have the following installed:
- [Docker](https://www.docker.com/get-started)
- [Java 21 JDK](https://adoptium.net/)
- [Maven](https://maven.apache.org/)

## ⚙️ Local Environment Setup

The application requires an active Apache Ignite 3 node. We will run this using Docker.

1. Open your terminal and start the Ignite 3 container by exposing the Thin Client port (`10800`) and the REST API management port (`10300`):

```bash
docker run -d --name my-ignite3-node -p 10800:10800 -p 10300:10300 apacheignite/ignite:3.0.0
