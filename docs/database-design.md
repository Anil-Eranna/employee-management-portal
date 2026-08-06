# Employee Management Portal - Database Design

## Overview

Each microservice owns its own database.

No microservice is allowed to access another service's database directly.

Communication between services happens through REST APIs or Kafka events.

---

# Databases

| Microservice | Database |
|--------------|----------|
| Auth Service | auth_db |
| Employee Service | employee_db |
| Audit Service | audit_db |

---

# Auth Service Database

Database Name: auth_db

Tables:

1. users
2. roles
3. user_roles
4. refresh_tokens

---

# Employee Service Database

Database Name: employee_db

Tables:

1. employees

---

# Audit Service Database

Database Name: audit_db

Tables:

1. audit_logs

---

# Design Principles

- Every microservice owns its own data.
- No shared database.
- No cross-database joins.
- Passwords are stored as BCrypt hashes.
- JWT tokens are never stored.
- Refresh Tokens are stored securely.
- Primary Keys use BIGINT AUTO_INCREMENT.
- Every table contains created_at and updated_at.

roles
-------------------------
id
role_name
description
created_at
updated_at

user_roles
-------------------------
id
user_id
role_id
created_at

refresh_tokens
-------------------------
id
user_id
token
expiry_date
revoked
created_at

auth_db
│
├── users
├── roles
├── user_roles
└── refresh_tokens

employee_db
│
└── employees

audit_db
│
└── audit_logs