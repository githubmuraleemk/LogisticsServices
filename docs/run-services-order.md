# Run Services Order

This project uses Eureka discovery and a gateway. Start infrastructure services
first, then domain services, then the frontend.

## Recommended Order

1. Start MySQL and make sure `logistics_services_db` exists.
2. Apply schema scripts from `database/schema`.
3. Apply seed scripts from `database/seed-data`.
4. Start Eureka discovery.
5. Start API gateway.
6. Start backend domain services.
7. Start Angular frontend.

## Backend Startup Order

```text
1. backend/discovery       :8761
2. backend/apigateway      :8080
3. backend/auth            :8096
4. backend/master          :8095
5. backend/office          :8093
6. backend/customer        :8097
7. backend/billing         :8094
8. backend/parcel          :8091
9. backend/tracking        :8092
10. backend/transport      :8099
```

`parcel` depends on master/billing-style data and should be started after those
services when possible.

## Frontend Startup

Frontend path:

```text
frontend/logistics-ui
```

Default Angular development server:

```text
http://localhost:4200
```

## Gateway

Backend API entry point:

```text
http://localhost:8080
```

The frontend should ideally call backend APIs through the gateway rather than
calling individual service ports directly.
