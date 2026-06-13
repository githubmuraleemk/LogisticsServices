# Backend Modules

## Backend Stack

The backend uses Java 17, Spring Boot, Spring Cloud, Spring Data JPA, MySQL,
JWT, Eureka, and Spring Cloud Gateway.

Each backend service is independently runnable and has its own Maven build.

## Service Inventory

| Module | Port | Type | Responsibility |
|---|---:|---|---|
| `discovery` | `8761` | Infrastructure | Eureka service registry. |
| `apigateway` | `8080` | Infrastructure | Gateway routing and JWT request filtering. |
| `auth` | `8096` | Core | Login, JWT, users, roles, permissions. |
| `parcel` | `8091` | Domain | Parcel booking, movement, delivery, dashboards. |
| `tracking` | `8092` | Domain | Tracking lookup. |
| `office` | `8093` | Domain | Regional and branch offices. |
| `billing` | `8094` | Domain | Billing calculation, payments, invoices. |
| `master` | `8095` | Domain | Master/reference data. |
| `customer` | `8097` | Domain | Customer CRUD and search. |
| `transport` | `8099` | Domain | Drivers, vehicles, trips. |
| `bcrypt` | n/a | Utility | BCrypt generation utility. |

## Module Details

### discovery

Path:

```text
backend/discovery
```

Purpose:

- Runs Eureka server.
- Other services register with it.
- Gateway can route to registered services with `lb://service-name`.

### apigateway

Path:

```text
backend/apigateway
```

Purpose:

- Public backend entry point on port `8080`.
- Routes API paths to backend services.
- Validates JWT token through a global gateway filter.
- Adds user context headers before forwarding requests.

Important packages:

- `config`
- `filter`
- `security`

### auth

Path:

```text
backend/auth
```

Purpose:

- Validates user credentials.
- Generates JWT tokens.
- Manages users, roles, permissions, and role-permission mappings.

Important packages:

- `controller`
- `service`
- `repository`
- `entity`
- `dto`
- `security`
- `config`
- `exception`

### parcel

Path:

```text
backend/parcel
```

Purpose:

- Main parcel operations service.
- Handles booking, dispatch, arrivals, region/branch movement, delivery, and
  dashboard counts.
- Calls master and billing services through Feign clients.

Important packages:

- `controller`
- `service`
- `repository`
- `entity`
- `dto`
- `client`
- `config`
- `security`
- `util`

### tracking

Path:

```text
backend/tracking
```

Purpose:

- Provides tracking lookup APIs.
- Reads parcel and parcel tracking records.
- Uses user context interceptor/configuration.

### office

Path:

```text
backend/office
```

Purpose:

- Manages regional offices.
- Manages branch offices.
- Provides dropdown and filtered branch APIs.

### billing

Path:

```text
backend/billing
```

Purpose:

- Calculates billing.
- Handles payment requests.
- Creates and reads customer invoices.
- Uses `RestTemplate` clients for related customer/parcel lookups.

### master

Path:

```text
backend/master
```

Purpose:

- Manages reference/master data.
- Exposes lookup endpoints used by other services.

Domains:

- Articles
- Statuses
- Rate cards
- Weight slabs
- Zone master
- Customer/branch/regional/status/article lookup views

### customer

Path:

```text
backend/customer
```

Purpose:

- Customer creation.
- Customer lookup by ID, mobile, email, or search filters.
- Customer listing.

### transport

Path:

```text
backend/transport
```

Purpose:

- Driver management.
- Vehicle management.
- Trip and trip-parcel mapping entities.

### bcrypt

Path:

```text
backend/bcrypt
```

Purpose:

- Utility project for generating BCrypt values.

## Common Backend Layering

Most domain services follow this structure:

```text
Controller
   |
   v
Service
   |
   v
Repository
   |
   v
JPA Entity
   |
   v
MySQL table
```

DTOs are used for request and response payloads. Exception packages provide
custom exceptions and global exception handling.

## Inter-Service Communication

Inter-service calls use a mix of:

- Spring Cloud Gateway routing
- Eureka service discovery
- OpenFeign clients
- `RestTemplate`
- Direct localhost service URLs

Recommended future direction is to standardize service-to-service calls through
either discovery-aware Feign clients or gateway/service-name routing.
