# Logistics Services Architecture

## Overview

LogisticsServices is a logistics management platform with a Spring Boot
microservice backend, an Angular frontend, and a MySQL database.

The repository is organized around independently runnable backend services and
a single Angular UI:

```text
LogisticsServices/
  backend/
    apigateway/
    auth/
    billing/
    customer/
    discovery/
    master/
    office/
    parcel/
    tracking/
    transport/
    bcrypt/
  database/
    schema/
    seed-data/
  docs/
  frontend/
    logistics-ui/
```

## High-Level Flow

```text
Angular UI
   |
   | HTTP requests with JWT bearer token
   v
API Gateway :8080
   |
   | Route by URL path
   v
Backend services
   |
   | JPA repositories
   v
MySQL logistics_services_db
```

## Backend Architecture

The backend uses a microservice-style layout. Each service owns a focused
domain area and follows the common Spring Boot layering pattern:

```text
controller -> service -> repository -> entity -> MySQL
```

Most services also include DTOs, exceptions, configuration classes, mappers, or
inter-service clients depending on their responsibility.

### Core Infrastructure

| Module | Purpose |
|---|---|
| `discovery` | Eureka service registry running on port `8761`. |
| `apigateway` | Spring Cloud Gateway running on port `8080`. Routes frontend traffic to backend services. |
| `auth` | Authentication, JWT generation, users, roles, permissions. |

### Domain Services

| Module | Port | Responsibility |
|---|---:|---|
| `parcel` | `8091` | Parcel booking, dispatch, arrival, movement, delivery, dashboards. |
| `tracking` | `8092` | Parcel tracking lookup by parcel ID or tracking number. |
| `office` | `8093` | Regional office and branch office management. |
| `billing` | `8094` | Billing calculation, payments, invoices. |
| `master` | `8095` | Master data such as articles, statuses, rate cards, slabs, zones. |
| `customer` | `8097` | Customer records and search. |
| `transport` | `8099` | Drivers, vehicles, trips, parcel-trip mapping. |

### Utility

| Module | Purpose |
|---|---|
| `bcrypt` | Utility project for BCrypt generation. |

## Frontend Architecture

The frontend is an Angular 19 application located at:

```text
frontend/logistics-ui
```

It uses standalone Angular bootstrapping:

```text
main.ts -> app.config.ts -> app.routes.ts -> app.component
```

The app shell renders:

```text
NavbarComponent
RouterOutlet
```

The frontend is organized into:

| Folder | Purpose |
|---|---|
| `core/` | API services, guards, interceptors, models. |
| `features/` | Feature screens grouped by business area. |
| `shared/` | Shared UI components reused across features. |

## API Gateway Routing

The gateway routes requests by path:

| Gateway Path | Target Service |
|---|---|
| `/auth/**` | `auth` |
| `/api/v1/users/**` | `auth` |
| `/api/v1/roles/**` | `auth` |
| `/api/v1/parcels/**` | `parcel` |
| `/api/v1/billing/**` | `billing` |
| `/api/v1/master/**` | `master` |
| `/api/v1/office/**` | `office` |
| `/api/tracking/**` | `tracking` |
| `/api/v1/customers/**` | `customer` |

Some frontend services currently call individual backend ports directly. A
future cleanup should route all frontend API calls through the gateway.

## Security Flow

```text
User login
   |
   v
Auth service validates credentials
   |
   v
JWT returned to Angular UI
   |
   v
Angular stores token and attaches Authorization header
   |
   v
Gateway validates token
   |
   v
Gateway forwards user context headers to backend services
```

Forwarded headers include:

- `X-UserId`
- `X-User`
- `X-Role`
- `X-Branch`
- `X-Region`

## Database Architecture

The backend services use MySQL database:

```text
logistics_services_db
```

Schema scripts are stored under:

```text
database/schema
```

Seed scripts are stored under:

```text
database/seed-data
```

Most services use Spring Data JPA repositories to access tables directly.
Several services map the same shared tables into local entity classes.
