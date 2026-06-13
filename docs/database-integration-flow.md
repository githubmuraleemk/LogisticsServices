# Database Integration Flow

## Database Overview

The backend services connect to a MySQL database named:

```text
logistics_services_db
```

Database scripts are stored in:

```text
database/schema
database/seed-data
```

## Schema Scripts

Schema files define database tables for the platform.

Examples:

| Table Area | Example Script |
|---|---|
| Customers | `logistics_services_db_customer.sql` |
| Parcels | `logistics_services_db_parcel.sql` |
| Parcel tracking | `logistics_services_db_parcel_tracking.sql` |
| Offices | `logistics_services_db_regional_office.sql`, `logistics_services_db_branch_office.sql` |
| Billing | `logistics_services_db_payment.sql`, `logistics_services_db_customer_invoice.sql`, `logistics_services_db_invoice_parcel.sql` |
| Master data | `logistics_services_db_article.sql`, `logistics_services_db_status_master.sql`, `logistics_services_db_rate_card.sql`, `logistics_services_db_weight_slab.sql`, `logistics_services_db_zone_master.sql` |
| Auth | `logistics_services_db_user_account.sql`, `logistics_services_db_role.sql`, `logistics_services_db_permission.sql`, `logistics_services_db_role_permission.sql` |
| Transport | `logistics_services_db_driver.sql`, `logistics_services_db_vehicle.sql`, `logistics_services_db_trip.sql`, `logistics_services_db_trip_parcel_mapping.sql` |

## Seed Scripts

Seed files provide initial/reference data.

Examples:

- Articles
- Branch offices
- Regional offices
- Roles
- Role permissions
- Status master
- Vehicles
- Zone master

## Runtime Flow

```text
Angular UI
   |
   v
API Gateway
   |
   v
Domain service controller
   |
   v
Domain service class
   |
   v
Spring Data JPA repository
   |
   v
JPA entity mapping
   |
   v
MySQL table
```

## Service-To-Database Mapping

| Service | Main Tables |
|---|---|
| `auth` | `user_account`, `role`, `permission`, `role_permission` |
| `customer` | `customer` |
| `office` | `regional_office`, `branch_office` |
| `master` | `article`, `status_master`, `rate_card`, `weight_slab`, `zone_master`, plus lookup mappings for related tables |
| `parcel` | `parcel`, `parcel_tracking`, `status_master` |
| `tracking` | `parcel`, `parcel_tracking`, `status_master`, `regional_office`, `branch_office`, `vehicle` |
| `billing` | `payment`, `customer_invoice`, `invoice_parcel`, `rate_card`, `weight_slab`, `regional_office` |
| `transport` | `driver`, `vehicle`, `trip`, `trip_parcel_mapping` |

## Parcel Booking Flow

```text
User enters booking details in Angular
   |
   v
ParcelService sends request to parcel API
   |
   v
ParcelController receives booking request
   |
   v
ParcelServiceImpl validates and processes booking
   |
   v
Master/billing data may be fetched through clients
   |
   v
ParcelRepository saves parcel
   |
   v
ParcelTrackingRepository records tracking event
   |
   v
MySQL stores parcel and tracking data
```

## Parcel Movement Flow

```text
Branch or regional user selects parcel action
   |
   v
Parcel lifecycle endpoint is called
   |
   v
Parcel state is validated
   |
   v
Parcel record is updated
   |
   v
Tracking event is inserted
   |
   v
Dashboard and tracking screens read updated data
```

Common movement actions include:

- Dispatch
- Arrive
- Move to region
- Move to branch
- Arrive at destination
- Dispatch to branch
- Out for delivery
- Deliver

## Billing Flow

```text
Parcel or billing request
   |
   v
Billing service
   |
   v
Rate card / weight slab lookup
   |
   v
Billing response or payment record
   |
   v
Invoice/payment tables
```

## Tracking Flow

```text
Tracking number or parcel ID
   |
   v
Tracking API
   |
   v
Parcel and tracking repositories
   |
   v
Tracking response DTO
   |
   v
Angular tracking screen
```

## JPA Configuration

Most services configure:

```text
spring.datasource.url=jdbc:mysql://localhost:3306/logistics_services_db
spring.jpa.hibernate.ddl-auto=none
```

Some services currently use:

```text
spring.jpa.hibernate.ddl-auto=update
```

For predictable environments, prefer schema scripts or a migration tool such as
Flyway or Liquibase rather than relying on automatic schema updates.

## Integration Observations

- Multiple services map shared tables locally as JPA entities.
- This keeps services independent at source level but can create schema drift if
  table definitions change.
- The database is currently a shared integration point across services.
- Schema and seed scripts are versioned in the repository, but no migration
  framework is currently visible.
