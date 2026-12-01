# Online Real Estate Management System

A role-based Java web application for managing property listings, rental applications, agreements and tenant communication.

## Technology

- Java 26 and Maven
- Jakarta Servlet 6 and JSP 3.1
- Apache Tomcat 10.1
- MySQL 8 and JDBC
- jBCrypt password hashing for registration and sign-in

## Roles and features

- **Admin:** manage accounts, review property listings, settings and activity.
- **Manager:** create property listings, process applications, manage agreements and communicate with tenants.
- **Tenant:** search approved properties, apply, view agreements and messages, and manage a profile.

The server enforces role checks for admin tools, property submissions and application status changes. Prepared JDBC statements handle user-supplied identifiers and values.

## Requirements

- JDK 26
- Maven 3.9+
- MySQL 8
- Tomcat 10.1

## Database setup

1. Start MySQL and run [`database/schema.sql`](database/schema.sql) to create the database and tables.
2. Set the database environment variables in the same environment used to start Tomcat. PowerShell example:

   ```powershell
   $env:REAL_ESTATE_DB_URL = "jdbc:mysql://localhost:3306/real_estate_db?useSSL=false&serverTimezone=UTC"
   $env:REAL_ESTATE_DB_USER = "root"
   $env:REAL_ESTATE_DB_PASSWORD = "your-local-mysql-password"
   ```

   `REAL_ESTATE_DB_URL` defaults to the local `real_estate_db` URL, `REAL_ESTATE_DB_USER` defaults to `root`, and `REAL_ESTATE_DB_PASSWORD` defaults to an empty string. Set the password for your local MySQL installation. Do not commit real credentials.

## Build and run

1. From the project folder, package the web application:

   ```powershell
   mvn clean package
   ```

2. Copy `target/real-estate-management.war` to Tomcat's `webapps` folder.
3. Start Tomcat in an environment containing the database variables above.
4. Open `http://localhost:8080/real-estate-management/`.

## Demo accounts

The schema includes demo accounts for local testing. Do not rely on demo accounts in a deployed environment.

## Repository

[GitHub repository](https://github.com/Manish-Rawat-8068/Online-Real-Estate-Management-System-Final)

## Repository structure

See [`docs/PROJECT_STRUCTURE.md`](docs/PROJECT_STRUCTURE.md) for the request flow and database relationships. Review 2 presentation and evidence notes are in [`docs/REVIEW2.md`](docs/REVIEW2.md).

## Review 2

This repository contains the project structure, MySQL schema/JDBC integration, role-based JSP screens and responsive CSS. New registrations store BCrypt hashes. Existing local demo passwords are upgraded to BCrypt after a successful sign-in.

## Verification

`mvn clean package` builds the WAR and runs 5 unit tests successfully. The application was also deployed to Tomcat 10.1 with a temporary MySQL 8.0 test database. Registration, BCrypt password storage, role-based access, listing creation and approval, tenant application, agreement creation, notifications and messaging were exercised. Browser checks confirmed the stylesheet loads and the sign-in layout responds at 390px and 1280px widths. The end-to-end run exposed and fixed a JSP compile conflict, a property `price`/`rent` column mismatch, and a root servlet mapping that shadowed static assets. Use the team's own database settings for the live review.
