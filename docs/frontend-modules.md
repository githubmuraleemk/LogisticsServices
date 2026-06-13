# Frontend Modules

## Frontend Stack

The frontend is an Angular 19 application in:

```text
frontend/logistics-ui
```

Main dependencies:

- `@angular/core`
- `@angular/router`
- `@angular/forms`
- `@angular/common/http`
- `rxjs`

The app uses standalone bootstrapping:

```text
src/main.ts
  -> bootstrapApplication(AppComponent, appConfig)

src/app/app.config.ts
  -> provideRouter(routes)
  -> provideHttpClient(withInterceptors([authInterceptor]))
```

## Core Module Area

Location:

```text
src/app/core
```

### Services

| Service | Responsibility |
|---|---|
| `auth.service.ts` | Login, JWT storage, session state, user/role API calls. |
| `parcel.service.ts` | Parcel booking and parcel lifecycle API calls. |
| `billing.service.ts` | Billing, invoice, payment API calls. |
| `customer.service.ts` | Customer CRUD and search API calls. |
| `master.service.ts` | Master data and office lookup API calls. |
| `office.service.ts` | Regional and branch office API calls. |
| `transport.service.ts` | Driver and vehicle API calls. |
| `api.service.ts` | Currently empty placeholder for shared API functionality. |

### Guards

| Guard | Responsibility |
|---|---|
| `auth.guard.ts` | Blocks routes when there is no valid login token. |
| `role.guard.ts` | Checks the route role list against the current user role. |

### Interceptors

| Interceptor | Responsibility |
|---|---|
| `auth.interceptor.ts` | Adds JWT bearer token to outgoing HTTP requests and redirects on token expiry. |

### Models

The `models/` folder contains frontend request/response shapes such as login
request, booking model, parcel response, user, and user session models.

## Feature Modules

Location:

```text
src/app/features
```

Although the app uses standalone components instead of Angular NgModules, the
feature folders act as business modules.

### Admin

Location:

```text
features/admin
```

Screens for resource administration:

- Resource dashboard
- Regional office list
- Branch office list
- Article list
- Status list
- Rate card list
- Weight slab list
- Customer list
- Driver list
- Vehicle list
- Payment list
- Invoice list
- User list

### Booking

Location:

```text
features/booking
```

Screens/components:

- Customer search
- Customer card
- Parcel booking
- Booking success
- Booking wrapper

### Login

Location:

```text
features/login
```

Screens:

- User login
- Admin login
- Login landing/wrapper

### MyBranch

Location:

```text
features/mybranch
```

Branch operations:

- My branch dashboard
- Booked parcels
- Arrived parcels
- Shift parcels
- Ready for delivery
- Out for delivery
- Door delivery status
- Parcel detail wrappers

### MyRegional

Location:

```text
features/myregional
```

Regional operations:

- My regional dashboard
- Regional booked parcels
- Shift destination
- Regional arrived parcels
- Shift destination branch

### Other Feature Areas

| Folder | Responsibility |
|---|---|
| `dashboard` | General dashboard route. |
| `landing` | Home/landing page. |
| `loading` | Loading workflow screen. |
| `unloading` | Unloading workflow screen. |
| `reports` | Reports route. |
| `resource` | Resource route placeholder/legacy feature. |
| `tracking` | Tracking lookup screen. |

## Routing Summary

Main routing file:

```text
src/app/app.routes.ts
```

Routes are currently centralized in a single file. They combine:

- Public routes
- Authenticated routes
- Super admin resource routes
- Branch operation routes
- Regional operation routes
- Shared details routes

Route protection is done with `authGuard` and `roleGuard`.

## Frontend API Configuration Observation

API URLs are currently hardcoded in services. Some calls go through the gateway
on port `8080`, while others call backend services directly on service ports.

Recommended future direction:

```text
Angular UI -> API Gateway :8080 -> backend services
```

This would simplify CORS, security, deployment, and environment configuration.
