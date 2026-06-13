# API Layers

## API Layer Overview

The application exposes APIs through multiple layers:

```text
Angular service
   |
   v
HTTP client with auth interceptor
   |
   v
API Gateway :8080
   |
   v
Backend controller
   |
   v
Backend service
   |
   v
Repository/JPA
   |
   v
MySQL
```

## Frontend API Layer

Frontend API calls are defined in:

```text
frontend/logistics-ui/src/app/core/services
```

| Frontend Service | Backend Area |
|---|---|
| `auth.service.ts` | Auth, users, roles. |
| `parcel.service.ts` | Parcel lifecycle. |
| `billing.service.ts` | Billing, invoices, payments. |
| `customer.service.ts` | Customer CRUD/search. |
| `master.service.ts` | Master and office lookups. |
| `office.service.ts` | Regional and branch offices. |
| `transport.service.ts` | Drivers and vehicles. |

The auth interceptor attaches:

```text
Authorization: Bearer <token>
```

to requests when a valid JWT exists.

## Gateway API Layer

Gateway module:

```text
backend/apigateway
```

Gateway port:

```text
8080
```

Gateway routes:

| Path | Destination |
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

## Backend Controller Layer

Controllers receive HTTP requests and delegate business logic to service
classes.

Major controller groups:

| Backend Module | Main API Prefixes |
|---|---|
| `auth` | `/auth`, `/api/v1/users`, `/api/v1/roles`, `/permissions`, `/role-permissions` |
| `parcel` | `/api/v1/parcels`, `/api/cache` |
| `tracking` | `/api/tracking` |
| `office` | `/api/v1/office/regional-offices`, `/api/v1/office/branch-offices` |
| `billing` | `/api/v1/billing`, `/api/v1/billing/invoices`, `/api/v1/payments` |
| `master` | `/api/v1/master/...` |
| `customer` | `/api/v1/customers` |
| `transport` | `/api/v1/drivers`, `/api/v1/vehicles` |

## Service Layer

The service layer contains business rules such as:

- User login and token creation
- Customer search
- Parcel booking
- Parcel dispatch and arrival
- Parcel branch/regional movement
- Delivery status updates
- Billing calculation
- Invoice generation
- Master data maintenance
- Office management
- Driver and vehicle management

## Repository Layer

Repositories are Spring Data JPA interfaces, usually extending
`JpaRepository`.

They provide persistence operations for tables such as:

- `parcel`
- `parcel_tracking`
- `customer`
- `customer_invoice`
- `payment`
- `regional_office`
- `branch_office`
- `article`
- `status_master`
- `rate_card`
- `weight_slab`
- `zone_master`
- `user_account`
- `role`
- `permission`
- `driver`
- `vehicle`
- `trip`

## Authentication And Authorization

### Login

```text
POST /auth/login
```

The auth service validates credentials and returns a JWT.

### Frontend Route Protection

Angular uses:

- `authGuard` for logged-in checks
- `roleGuard` for route role checks

### Gateway Protection

The gateway JWT filter:

1. Allows `/auth/login`.
2. Requires `Authorization: Bearer <token>` for other routes.
3. Validates token.
4. Adds user context headers.
5. Forwards request to the target service.

## API Standardization Opportunities

Current observations:

- Some frontend calls use gateway port `8080`.
- Some frontend calls use service ports directly.
- Transport endpoints are called directly and are not currently represented in
  the gateway route list.
- API base URLs are hardcoded in Angular services.

Recommended target:

```text
All browser traffic -> API Gateway -> backend services
```

Recommended frontend config:

```text
apiBaseUrl = http://localhost:8080
```
