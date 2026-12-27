# Senior Steps

A Java-based, multi-layer ordering platform designed to support **food, pharmacy, and supermarket providers** through consumer, provider, and administration workflows.

The repository is also a practical implementation study of Java enterprise application architecture. It contains a traditional Hibernate-based stack, a Spring-managed stack, REST API implementations, and server-rendered web applications using Servlet/JSP and Spring MVC.

> **Repository status:** This repository contains multiple implementation tracks rather than one unified Maven multi-module build. Some modules are older or experimental alternatives, and their dependency/bootstrap configuration still needs alignment before every module can be built and deployed consistently. See [Implementation notes](#implementation-notes) before choosing a module.

---

## Table of contents

- [Project overview](#project-overview)
- [Business domain](#business-domain)
- [Architecture](#architecture)
- [Repository structure](#repository-structure)
- [Main workflows](#main-workflows)
- [Technology stack](#technology-stack)
- [Database configuration](#database-configuration)
- [Build order](#build-order)
- [Running and deployment](#running-and-deployment)
- [Implementation notes](#implementation-notes)
- [Future improvements](#future-improvements)

## Project overview

Senior Steps models a multi-provider ordering system. A consumer can discover providers serving a particular area, browse a provider's products, place an order through one of its branches, and follow the order status. Providers manage their branches, delivery coverage, catalog, provider users, and incoming orders. Administrators maintain the platform's core provider and account data.

The intended service categories are:

- Food ordering
- Pharmacy ordering
- Supermarket ordering

The project brief and initial functional scope are documented in [`requirements`](requirements).

## Business domain

The main domain concepts represented in the code are:

| Domain concept | Responsibility |
|---|---|
| **Provider** | A business offering products and services. A provider can operate multiple branches and has a hotline. |
| **Branch** | A provider's physical location, with its own contact information and working hours. |
| **City / Area** | Geographic lookup data used to organize branches and delivery coverage. |
| **Delivery Area** | Connects a branch to an area it serves and stores the delivery fee. |
| **Category** | Organizes a provider's catalog. The project brief calls for a two-level category structure. |
| **Product** | An item offered by a provider, with descriptive, pricing, and activation data. |
| **Consumer** | A customer account that can maintain multiple delivery addresses and place orders. |
| **Consumer Address** | A saved address owned by a consumer. |
| **Order / Order Item** | An order placed with a branch and its requested products and quantities. |
| **Provider User** | A provider-side account associated with a provider and branch. |
| **Admin User** | An administration account for platform management. |

### Important business rules

The original requirements describe these rules:

1. Providers have fixed business locations and may have more than one branch.
2. Each branch has its own phone number and working hours; the provider has a 24/7 hotline.
3. Products are organized into two levels of categories.
4. Each branch delivers to explicitly configured areas.
5. Delivery fees depend on the branch and destination area.
6. An order belongs to a consumer and a specific provider branch.

The Spring business layer's order workflow also validates that the selected address belongs to the consumer, that the branch serves the selected area, and that the requested products are valid for that provider before completing the order.

## Architecture

The repository follows a layered design:

```text
Presentation / API
       |
       v
Business Layer (Managers + Gateway)
       |
       v
Data Access Layer (Repositories)
       |
       v
Hibernate / MySQL
```

Shared beans and constants are kept in `senior-common`. The presentation modules call a business gateway instead of directly accessing Hibernate entities or repositories.

There are two parallel versions of the lower layers:

- **Traditional stack:** `senior-dal` + `senior-bll`
- **Spring stack:** `senior-spring-dal` + `senior-spring-bl`

Likewise, the repository contains more than one presentation/API implementation. These are alternatives and learning tracks, not a single application that must all be deployed together.

## Repository structure

| Module / path | Layer | Purpose |
|---|---|---|
| [`senior-common`](senior-common) | Shared | Shared JavaBeans/DTOs and application constants used across layers. |
| [`senior-dal`](senior-dal) | Traditional DAL | Hibernate entities, repositories, connection/session management, annotation mappings, and Hibernate XML mapping files. |
| [`senior-bll`](senior-bll) | Traditional BLL | Business managers, transformers, validation/exceptions, password hashing, and `SeniorBLGateway`. |
| [`senior-spring-dal`](senior-spring-dal) | Spring DAL | Spring-configured Hibernate entities and repositories, database properties, and XML-based persistence/transaction wiring. |
| [`senior-spring-bl`](senior-spring-bl) | Spring BLL | Spring-managed managers and transformers, transactional business operations, and `SeniorBLGateway`. |
| [`senior-restful-api`](senior-restful-api) | REST API (JAX-RS) | Earlier JAX-RS/Jersey resource-based API using the traditional business layer. |
| [`senior-spring-restful`](senior-spring-restful) | REST API (Spring MVC) | Spring MVC REST controllers, XML application context, annotation-based configuration, JSON handling, and request security components. |
| [`senior-spring-mvc`](senior-spring-mvc) | Web presentation | Spring MVC application with controllers, interceptors, JSP views, and JSTL. |
| [`senior-web-app`](senior-web-app) | Web presentation (Servlet) | Servlet-based administration/provider/consumer web application with JSP views and shared CRUD servlet logic. |
| [`requirements`](requirements) | Documentation | Initial product scope, business rules, and consumer/provider/admin requirements. |

### Traditional stack

- `senior-dal` contains Hibernate persistence code. Its `hibernate.cfg.xml` currently registers the annotated entity classes; Hibernate mapping XML files are also present in the module.
- `senior-bll` implements business operations through manager interfaces and implementations. `SeniorBLGateway` provides a single facade for presentation code.
- `senior-restful-api` and `senior-web-app` are the presentation options associated with this stack.

### Spring stack

- `senior-spring-dal` defines Spring XML configuration for the data source, Hibernate session factory, repositories, and transaction advice.
- `senior-spring-bl` uses Spring component scanning, dependency injection, and `@Transactional` business services. Its `SeniorBLGateway` is the facade used by the Spring presentation modules.
- `senior-spring-restful` exposes REST-style endpoints through Spring MVC controllers.
- `senior-spring-mvc` provides server-rendered MVC pages using JSP.

## Main workflows

### Consumer

The intended consumer journey is:

1. Register an account and sign in using an email address or phone number.
2. Browse providers serving the consumer's area.
3. View a provider's catalog and available products.
4. Select a branch, delivery area, address, products, and quantities.
5. Submit an order and review its items, fees, and total.
6. Follow the order as its status changes.

Consumer-related business operations include registration, authentication, profile lookup/update, address management, order creation, order lookup, and consumer cancellation.

### Provider

A provider user can:

1. Sign in.
2. View orders associated with the provider/branch.
3. Inspect order details and items.
4. Update the order status through the provider workflow.
5. Manage provider data such as branches, delivery areas, categories, products, and provider users, subject to the exposed application permissions.

The order status values used by the Spring business implementation are:

`PENDING`, `CONFIRMED`, `PREPARING`, `OUT_FOR_DELIVERY`, `DELIVERED`, and `CANCELLED`.

### Administrator

Administration operations represented in the business layer include managing admin accounts, providers, branches, provider users, and geographic lookup data such as cities and areas.

## Technology stack

The exact versions differ between modules; the following technologies are visible in the module build files and source code.

| Area | Technologies |
|---|---|
| Language / build | Java, Maven |
| Persistence | Hibernate ORM |
| Database | MySQL |
| Traditional web | Java Servlet API, JSP, JSTL |
| Spring web | Spring MVC |
| Spring configuration | XML bean configuration and annotation-based component/configuration classes |
| Business layer | Java service/manager classes, Spring dependency injection, transaction management |
| REST | JAX-RS/Jersey in the earlier API; Spring MVC controllers in the Spring API |
| JSON | Jackson in the Spring REST module |
| Security | Password hashing, role-aware authentication/authorization components, token/session-based web security components |
| Testing | JUnit dependencies are declared in the Maven modules |

## Database configuration

The application uses a MySQL database named `senior_steps_db`.

### Traditional Hibernate module

Edit:

`senior-dal/src/main/resources/hibernate.cfg.xml`

The current local-development configuration points to:

```text
jdbc:mysql://localhost:3306/senior_steps_db?createDatabaseIfNotExist=true
```

### Spring Hibernate module

Edit:

`senior-spring-dal/src/main/resources/db.properties`

The current properties file contains the database driver, JDBC URL, username, password, Hibernate dialect, schema-generation setting, and SQL logging setting.

**Before running locally:** make sure MySQL is running, create or allow Hibernate to create the database, and update the credentials to match your local MySQL installation. The credentials currently committed in the configuration files are development defaults; do not use them in a production environment.

Both Hibernate configurations currently use `hibernate.hbm2ddl.auto=update`. This is convenient during development, but production deployments should use a controlled schema migration strategy rather than relying on automatic schema updates.

## Build order

There is currently **no root/parent `pom.xml`** that builds all modules as one Maven reactor. Build and install the required modules individually, in dependency order.

Prerequisites:

- A JDK compatible with the selected module's compiler configuration.
- Apache Maven.
- MySQL for database-backed execution.

### 1. Build shared and traditional modules

Run each command from the repository root:

```bash
cd senior-common
mvn clean install
cd ..

cd senior-dal
mvn clean install
cd ..

cd senior-bll
mvn clean install
cd ..
```

### 2. Build the Spring business stack

```bash
cd senior-spring-dal
mvn clean install
cd ..

cd senior-spring-bl
mvn clean install
cd ..
```

### 3. Build the presentation module you want to work with

Choose the module matching the stack you want to run:

```bash
# Traditional JAX-RS API
cd senior-restful-api
mvn clean package
cd ..

# Traditional Servlet/JSP web application
cd senior-web-app
mvn clean package
cd ..

# Spring MVC REST API
cd senior-spring-restful
mvn clean package
cd ..

# Spring MVC + JSP web application
cd senior-spring-mvc
mvn clean package
cd ..
```

These commands describe the intended dependency/build sequence. They are not a claim that every module currently builds successfully; review the known integration issues below and resolve them for the module you select.

## Running and deployment

The presentation modules are packaged as web applications or API modules, but they do not all share the same servlet namespace or bootstrap configuration.

- `senior-web-app` is the traditional Servlet/JSP application and uses the older `javax.servlet` ecosystem.
- `senior-spring-mvc` is the Spring MVC/JSP application and uses the newer `jakarta.servlet` ecosystem.
- `senior-restful-api` is the earlier JAX-RS/Jersey implementation. Its JAX-RS application is mounted at `/api`.
- `senior-spring-restful` is the Spring MVC REST implementation and is packaged as a WAR.

Deploy a selected WAR to a servlet container compatible with that module's Servlet/Jakarta API version. Do not place the `javax.servlet` and `jakarta.servlet` applications into the same deployment configuration without first aligning their dependencies and container requirements.

For token-based REST authentication, the token implementation reads `API_TOKEN_SECRET` from the environment and requires a secret of at least 32 characters. The Spring REST web configuration also reads `CORS_ORIGIN` to configure an allowed browser origin when it is set.

The exact deployment context path depends on the WAR name and servlet-container configuration.

## Implementation notes

The repository contains useful parallel implementations, but a few integration details should be addressed before treating it as a production-ready, one-command build:

1. **Maven structure:** there is no root aggregator POM, so modules are built individually and their dependencies must be installed in the local Maven repository first.
2. **Java and framework versions:** compiler targets and framework versions vary across modules. Standardizing the Java release and aligning Spring, Hibernate, Servlet, and JSTL versions would make the project easier to build and maintain.
3. **Servlet namespaces:** the traditional web module uses `javax.servlet`, while the Spring MVC modules use `jakarta.servlet`. These APIs are not interchangeable.
4. **Traditional JAX-RS dependencies:** `senior-restful-api` currently declares Jersey dependencies from different major generations alongside Java EE/`javax` APIs. Align the JAX-RS implementation and namespace before relying on this module.
5. **Spring DAL wiring:** review the Spring ORM bean class names in `dal-spring-context.xml` and align the connection-pool dependency with the configured `BasicDataSource` class. The XML currently refers to DBCP2 while the POM declares the older DBCP 1.x artifact.
6. **Spring REST integration:** review the security class packages/imports and component scanning in `senior-spring-restful`, and verify the web application bootstrap configuration before deployment.
7. **Database credentials and schema management:** move credentials out of committed configuration and introduce a migration tool for controlled database changes.
8. **Repository hygiene:** keep generated `target/` output and IDE-specific workspace files out of future source commits.

The project should be built and smoke-tested one selected stack at a time. A successful build of one presentation module does not establish that the alternative implementations are also buildable.

## Future improvements

Potential next steps for the repository:

- Add a parent Maven POM and a consistent dependency/version-management strategy.
- Choose and document one primary application stack while retaining the other implementations as clearly labeled alternatives.
- Standardize on one Servlet namespace and compatible container baseline per application.
- Fix and automate builds with Maven Wrapper and CI.
- Add integration tests for consumer registration, provider ownership, delivery-area validation, order totals, and order-status transitions.
- Externalize database credentials and introduce Flyway or Liquibase migrations.
- Document the REST endpoints with OpenAPI and provide example requests.
- Add deployment profiles and environment-specific configuration.

---

## License

No license file is currently present in the repository. Add a `LICENSE` file if you intend to grant others explicit rights to use, modify, and distribute the project.
