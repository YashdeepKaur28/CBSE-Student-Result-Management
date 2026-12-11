# CBSE Result Portal

A full-stack web application for managing CBSE student results. The application is built with **Java and Spring MVC** and follows the **Model-View-Controller (MVC)** pattern. It provides separate flows for authentication, student result management, and result export.

**Note:** This project uses **Spring MVC with JSP views** and AJAX-based frontend interactions. 

---

## Features

- Student result management (add/update/view student results)
- Session-based authentication
- Cookie-based “Remember Me” functionality
- AJAX-based frontend interactions for data submission and rendering without full page reloads
- Excel export for result data
- Layered application structure using Spring MVC controllers, service layer, and JSP views
- Database connectivity using JDBC
- Deployment on Oracle WebLogic Server using JNDI DataSources

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java |
| Web Framework | Spring MVC |
| View Layer | JSP, HTML, CSS, JavaScript |
| Frontend Interaction | AJAX |
| Database | Oracle XE |
| Data Access | JDBC |
| Server | Oracle WebLogic Server |
| Build Tool | Maven |
| Data Source | JNDI DataSource (container-managed) |

---

## Architecture

The application follows the MVC pattern:

- **Controller layer:** Spring MVC `@Controller` classes handle HTTP requests using `@RequestMapping`.
- **Service layer:** Contains business logic for authentication and result management.
- **View layer:** JSP pages render the UI.
- **Data access layer:** JDBC is used to interact with Oracle XE.
- **Deployment:** The application is packaged as a WAR and deployed on Oracle WebLogic Server.
