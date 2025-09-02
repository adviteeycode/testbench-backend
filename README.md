# Testbench Backend

A backend service built with **Spring Boot** providing secure APIs for competitive programming contests.  
It supports **JWT authentication**, contest creation, question management, solution submission, and testcase handling, all powered by a **MySQL database**.

---

## 🚀 Features

- **Authentication & Authorization**
  - Spring Security with **JWT-based login**
  - Role-based access (e.g., Admin, User)

- **Contest Management**
  - Create contests
  - Manage contest timelines

- **Question Management**
  - Add programming questions
  - Link questions to contests

- **Testcase Management**
  - Store input/output testcases in MySQL
  - Validate user solutions against predefined testcases

---

## 🛠️ Tech Stack

- **Backend Framework**: Spring Boot  
- **Security**: Spring Security + JWT  
- **Database**: MySQL (with JPA/Hibernate)  
- **Build Tool**: Maven  
- **Java Version**: 21+  

---

## ⚙️ Installation & Setup

### 1. Clone the repository
```bash
git clone https://github.com/adviteeycode/testbench-backend.git
cd testbench-backend
