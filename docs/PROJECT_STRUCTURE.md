# Project Structure and Data Design

## Java web request flow

```mermaid
flowchart LR
    B[Browser] --> V[JSP views]
    V --> C[Servlet controllers]
    C --> S[Services]
    S --> D[DAO layer]
    D --> J[JDBC connection]
    J --> M[(MySQL)]
    C --> F[AuthFilter]
    D -->|domain objects| S
    S -->|view data| C
```

The project follows a servlet/JSP web structure. Servlets handle requests, service classes hold business rules, DAOs run JDBC queries, and model classes represent users and rental data. `AuthFilter` protects authenticated routes. JSP files render the screens under `src/main/webapp/WEB-INF/views`.

## Source folders

| Path | Responsibility |
| --- | --- |
| `src/main/java/.../model` | User, property and application domain classes |
| `src/main/java/.../dao` | JDBC queries and persistence |
| `src/main/java/.../service` | Authentication and property rules |
| `src/main/java/.../servlet` | Web request handlers |
| `src/main/java/.../filter` | Authentication checks |
| `src/main/java/.../config` and `util` | Database configuration and shared utilities |
| `src/main/java/.../thread` | Notification worker lifecycle |
| `src/main/webapp/WEB-INF/views` | JSP pages for user workflows |
| `src/main/webapp/assets` | Stylesheets and static assets |
| `database` | Schema and migration scripts |
| `docs` | Project and review documentation |

## Main database relationships

```mermaid
erDiagram
    users ||--o{ properties : manages
    users ||--o{ rental_applications : submits
    properties ||--o{ rental_applications : receives
    rental_applications ||--o| rental_agreements : creates
    users ||--o{ messages : sends
    users ||--o{ messages : receives
    users ||--o{ notifications : receives
    users ||--o{ activity_logs : generates
```

`system_settings` stores application key/value settings. The complete table definitions, columns and constraints live in [`../database/schema.sql`](../database/schema.sql).
