# Shared Components

## Shared Frontend Components

Shared components are located in:

```text
frontend/logistics-ui/src/app/shared
```

Current shared components:

| Component | Purpose |
|---|---|
| `navbar` | Main navigation, login/logout actions, role-based menu, session bar. |
| `footer` | Footer component. |
| `parcel-details` | Reusable parcel details view. |
| `unauthorized` | Unauthorized access screen. |

## Navbar

Path:

```text
src/app/shared/navbar
```

Responsibilities:

- Shows application logo.
- Shows public navigation links.
- Shows login dropdown for anonymous users.
- Shows authenticated navigation menu.
- Shows/hides links based on role.
- Displays username, role, regional office, branch office, login time, and
  remaining session time.
- Handles logout.

Current dependencies:

- `AuthService`
- `OfficeService`
- Angular router

Observation:

The navbar currently combines navigation, session display, office lookup, and
logout behavior. This is functional, but it could later be split into smaller
components:

- `TopNavComponent`
- `RoleMenuComponent`
- `SessionBarComponent`
- `UserMenuComponent`

## Parcel Details

Path:

```text
src/app/shared/parcel-details
```

Purpose:

- Provides a shared parcel detail display.
- Used by detail routes and feature wrappers.

Recommended future direction:

- Make this the single detail component for booked, arrived, regional, and
  tracking detail views where possible.
- Support consistent status badges and parcel movement timeline.

## Unauthorized

Path:

```text
src/app/shared/unauthorized
```

Purpose:

- Displays access denial when a user reaches a route outside their role.

Note:

There is also a `features/shared/unauthorized` folder. The app should ideally
keep only one canonical unauthorized component to avoid duplication.

## Footer

Path:

```text
src/app/shared/footer
```

Purpose:

- Footer UI component.

Current app shell does not render the footer by default.

## Shared UI Gaps

Many screens define their own versions of common UI patterns:

- Tables
- Search bars
- Buttons
- Form grids
- Edit/add cards
- Loading spinners
- Dashboard cards
- Action bars

Suggested future shared components:

| Candidate Component | Benefit |
|---|---|
| `PageHeaderComponent` | Consistent page titles and actions. |
| `DataTableComponent` | Standard table styling, loading, empty states. |
| `SearchToolbarComponent` | Reusable filtering/search layout. |
| `StatusBadgeComponent` | Consistent visual status treatment. |
| `ConfirmDialogComponent` | Safer delete/submit confirmations. |
| `LoadingIndicatorComponent` | One loading pattern across the app. |
| `FormFieldComponent` | Consistent labels, errors, spacing. |
| `DashboardCardComponent` | Unified dashboard card behavior. |

## CSS Sharing Strategy

Current global stylesheet:

```text
src/styles.css
```

It is mostly empty. Most styles live inside component CSS files.

Recommended shared CSS strategy:

1. Add design tokens in `styles.css`.
2. Keep component styles local.
3. Extract repeated table, button, form, badge, and layout styles into shared
   components or utility classes.
4. Use consistent colors, spacing, radius, typography, and focus states.
