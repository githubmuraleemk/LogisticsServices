# Project Structure

## Root Layout

```text
LogisticsServices/
  .gitignore
  README.md
  backend/
  database/
  docs/
  frontend/
```

## Backend Layout

```text
backend/
  apigateway/
  auth/
  billing/
  bcrypt/
  customer/
  discovery/
  master/
  office/
  parcel/
  tracking/
  transport/
```

Each service is an independent Maven project with this general shape:

```text
service-name/
  pom.xml
  mvnw
  mvnw.cmd
  src/
    main/
      java/
        com/logistics/<service>/
      resources/
        application.properties
    test/
      java/
```

Common Java package folders include:

| Folder | Role |
|---|---|
| `controller` | HTTP REST endpoints. |
| `service` | Business logic. |
| `service/impl` | Service interface implementations where used. |
| `repository` | Spring Data JPA repository interfaces. |
| `entity` | JPA entity mappings. |
| `dto` | Request and response payload objects. |
| `mapper` | Entity/DTO conversion helpers. |
| `exception` | Custom exceptions and global exception handlers. |
| `client` | Inter-service HTTP clients. |
| `config` | Spring configuration. |
| `security` | JWT/user context classes. |
| `util` | Utility classes. |

## Frontend Layout

```text
frontend/logistics-ui/
  angular.json
  package.json
  tsconfig.json
  public/
  src/
    index.html
    main.ts
    styles.css
    app/
      app.component.*
      app.config.ts
      app.routes.ts
      core/
      features/
      shared/
```

## Database Layout

```text
database/
  schema/
  seed-data/
```

`schema/` contains table creation scripts. `seed-data/` contains starter data
for master and reference tables.

## Documentation Layout

```text
docs/
  architecture.md
  project-structure.md
  frontend-modules.md
  backend-modules.md
  api-layers.md
  shared-components.md
  database-integration-flow.md
  run-services-order.md
  release-notes/
```
