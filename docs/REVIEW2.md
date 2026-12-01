# Review 2 Evidence

## Project

Online Real Estate Management System — Java Web Based Project.

GitHub repository: <https://github.com/Manish-Rawat-8068/Online-Real-Estate-Management-System-Final>

## Review 2 coverage

- **Structure:** Servlet/JSP request flow with model, DAO, service, servlet, filter and view folders.
- **Database:** MySQL schema for users, properties, rental applications, agreements, messages, notifications, activity logs and system settings.
- **Connectivity:** JDBC connection through `DBConnection`; connection settings come from `REAL_ESTATE_DB_URL`, `REAL_ESTATE_DB_USER` and `REAL_ESTATE_DB_PASSWORD`.
- **Account handling:** registration stores BCrypt hashes, login verifies hashes, and legacy local seed passwords upgrade after a successful login. Invalid registration data is rejected before database access.
- **Access control:** authenticated routes include agreement, message, notification and profile pages. Admin tools, manager listings and application decisions check the user's role and ownership on the server.
- **UI:** JSP screens cover login/registration, dashboards, properties, applications, agreements, messages, notifications and profiles.
- **Responsive styling:** `src/main/webapp/assets/style.css` includes a `max-width: 700px` breakpoint for navigation, forms and page spacing.
- **Automated checks:** `mvn clean package` succeeds and runs 5 unit tests.
- **Integration checks:** deployed the WAR to Tomcat 10.1 against a temporary MySQL 8.0 database; verified schema migration, tenant registration and BCrypt persistence, role-based pages, manager listing creation, admin approval, tenant application, admin status review, agreement creation, notification persistence and messaging. Tenant property-write access was denied with HTTP 403. All exercised pages returned HTTP 200 after the fixes. Browser checks confirmed CSS loads and the sign-in page fits at 390px and 1280px viewports.

## Evidence files

- `submission/Review2_Online_Real_Estate_Management_System_Final.pptx` — final presentation with architecture and ER diagrams plus earlier UI captures.
- `docs/PROJECT_STRUCTURE.md` — editable Mermaid source for architecture and relationship diagrams.
- `database/schema.sql` — table definitions and constraints.
- `src/test/java/com/manishrawat/realestate/PasswordUtilTest.java` — hash, match, malformed value and missing password cases.
- `src/test/java/com/manishrawat/realestate/AuthServiceTest.java` — registration and login input validation.

## Before submitting

- The local integration run used a temporary test database and test accounts. Run the application with the team's own MySQL settings before the live review.
- The current presentation screenshots are from the Review 1 evidence deck; replace them with Review 2 screenshots if the team decides to update the presentation.
- Confirm the exact team contributions with each member in `docs/TEAM_CONTRIBUTIONS.md`.
- Confirm the GitHub repository is accessible to reviewers and contains the latest commit.
- Upload the Review 2 presentation and repository link in the submission form before **5 Dec 2026, 12:59 PM**.

The screenshots in the presentation come from the Review 1 evidence deck. Automated unit tests, WAR packaging, Tomcat deployment, the database-backed role workflow and desktop/mobile viewport behavior were verified on 1 Dec 2026. Confirm actual team contributions with the members before submission.
