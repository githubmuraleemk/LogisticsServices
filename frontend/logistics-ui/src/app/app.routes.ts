import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';
import { roleGuard } from './core/guards/role.guard';
import { CustomerSearchComponent } from './features/booking/customer-search/customer-search.component';
import { ParcelBookingComponent } from './features/booking/parcel-booking/parcel-booking.component';
import { BookingSuccessComponent } from './features/booking/booking-success/booking-success.component';
import { ResourceDashboardComponent } from './features/admin/resource-dashboard/resource-dashboard.component';
import { RegionalOfficeListComponent } from './features/admin/regional-office-list/regional-office-list.component';
import { BranchOfficeListComponent } from './features/admin/branch-office-list/branch-office-list.component';
import { ArticleListComponent } from './features/admin/article-list/article-list.component';
import { StatusListComponent } from './features/admin/status-list/status-list.component';
import { RatecardListComponent } from './features/admin/ratecard-list/ratecard-list.component';
import { WeightslabListComponent } from './features/admin/weightslab-list/weightslab-list.component';
import { MybranchDashboardComponent } from './features/mybranch/mybranch-dashboard/mybranch-dashboard.component';
import { BookedParcelsComponent } from './features/mybranch/booked-parcels/booked-parcels.component';
import { ShiftParcelsComponent } from './features/mybranch/shift-parcels/shift-parcels.component';
import { ArrivedParcelsComponent } from './features/mybranch/arrived-parcels/arrived-parcels.component';
import { CustomerListComponent } from './features/admin/customer-list/customer-list.component';
import { DriverListComponent } from './features/admin/driver-list/driver-list.component';
import { VehicleListComponent } from './features/admin/vehicle-list/vehicle-list.component';
import { PaymentListComponent } from './features/admin/payment-list/payment-list.component';
//import { InvoiceListComponent } from './features/admin/invoice-list/invoice-list.component';
import { InvoiceListComponent } from './shared/invoice/invoice-list/invoice-list.component';
import { UserListComponent } from './features/admin/user-list/user-list.component';
import { BookedParcelDetailsComponent } from './features/mybranch/details/booked-parcel-details/booked-parcel-details.component';
import { MyregionalDashboardComponent } from './features/myregional/myregional-dashboard/myregional-dashboard.component';
import { RegionalBookedParcelsComponent } from './features/myregional/regional-booked-parcels/regional-booked-parcels.component';
import { ShiftDestinationComponent } from './features/myregional/shift-destination/shift-destination.component';
import { RegionalArrivedParcelsComponent } from './features/myregional/regional-arrived-parcels/regional-arrived-parcels.component';
import { ShiftDestinationBranchComponent } from './features/myregional/shift-destination-branch/shift-destination-branch.component';
import { ReadyForDeliveryComponent } from './features/mybranch/ready-for-delivery/ready-for-delivery.component';
import { OutForDeliveryComponent } from './features/mybranch/out-for-delivery/out-for-delivery.component';
import { DoorDeliveryStatusComponent } from './features/mybranch/door-delivery-status/door-delivery-status.component';
import { ParcelDetailsComponent } from './shared/parcel-details/parcel-details.component';
import { InvoicePreviewComponent } from './shared/invoice/invoice-preview/invoice-preview.component';

export const routes: Routes = [
  {
    path: '',
    loadComponent: () =>
      import('./features/landing/landing.component').then(
        (m) => m.LandingComponent,
      ),
  },

  {
    path: 'login',
    loadComponent: () =>
      import('./features/login/login/login.component').then(
        (m) => m.LoginComponent,
      ),
  },

  {
    path: 'user-login',
    loadComponent: () =>
      import('./features/login/user-login/user-login.component').then(
        (m) => m.UserLoginComponent,
      ),
  },

  {
    path: 'admin-login',
    loadComponent: () =>
      import('./features/login/admin-login/admin-login.component').then(
        (m) => m.AdminLoginComponent,
      ),
  },

  /*
  {
    path: 'dashboard',
    loadComponent: () =>
      import('./features/dashboard/dashboard.component').then(
        (m) => m.DashboardComponent,
      ),
  },
  */

  {
    path: 'dashboard',
    loadComponent: () =>
      import('./features/dashboard/dashboard.component').then(
        (m) => m.DashboardComponent,
      ),
    canActivate: [authGuard],
  },

  {
    path: 'booking',
    loadComponent: () =>
      import('./features/booking/booking.component').then(
        (m) => m.BookingComponent,
      ),
  },

  {
    path: 'tracking',
    loadComponent: () =>
      import('./features/tracking/tracking.component').then(
        (m) => m.TrackingComponent,
      ),
  },

  {
    path: 'loading',
    loadComponent: () =>
      import('./features/loading/loading.component').then(
        (m) => m.LoadingComponent,
      ),
  },

  {
    path: 'unloading',
    loadComponent: () =>
      import('./features/unloading/unloading.component').then(
        (m) => m.UnloadingComponent,
      ),
  },

  {
    path: 'reports',
    loadComponent: () =>
      import('./features/reports/reports.component').then(
        (m) => m.ReportsComponent,
      ),
    canActivate: [authGuard],
  },

  /*
  {
    path: 'resource',
    loadComponent: () =>
      import('./features/resource/resource.component').then(
        (m) => m.ResourceComponent,
      ),
  },
  */

  { path: 'customer-search', component: CustomerSearchComponent },
  { path: 'parcel-booking', component: ParcelBookingComponent },
  { path: 'booking-success', component: BookingSuccessComponent },

  /*
  {
    path: 'resource',
    component: ResourceDashboardComponent,
  }, 
  { path: 'regional', component: RegionalOfficeListComponent },
  { path: 'branch', component: BranchOfficeListComponent },
  { path: 'articles', component: ArticleListComponent },
  { path: 'status', component: StatusListComponent },
  { path: 'rate-card', component: RatecardListComponent },
  { path: 'weight-slab', component: WeightslabListComponent },
  { path: 'customers', component: CustomerListComponent },
  { path: 'drivers', component: DriverListComponent },
  { path: 'vehicles', component: VehicleListComponent },
  { path: 'payments', component: PaymentListComponent },
  { path: 'invoice', component: InvoiceListComponent },
  { path: 'users', component: UserListComponent },
   */

  {
    path: 'resource',
    component: ResourceDashboardComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'regional',
    component: RegionalOfficeListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'branch',
    component: BranchOfficeListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'articles',
    component: ArticleListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'status',
    component: StatusListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'rate-card',
    component: RatecardListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'weight-slab',
    component: WeightslabListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'customers',
    component: CustomerListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'drivers',
    component: DriverListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'vehicles',
    component: VehicleListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  {
    path: 'payments',
    component: PaymentListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  /*
  {
    path: 'invoice',
    component: InvoiceListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },
  */
  {
    path: 'parcel-invoice',
    component: InvoiceListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'SUPER_ADMIN',
        'REGIONAL_MANAGER',
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
      ],
    },
  },
  {
    path: 'invoices/view/:id',
    component: InvoicePreviewComponent,
  },
  {
    path: 'users',
    component: UserListComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN'],
    },
  },

  /*
  { path: 'my-branch', component: MybranchDashboardComponent },
  { path: 'my-branch/booked', component: BookedParcelsComponent },
  { path: 'my-branch/arrived', component: ArrivedParcelsComponent },
  { path: 'my-branch/shift', component: ShiftParcelsComponent },
  {
    path: 'my-branch/booked-parcels',
    component: BookedParcelsComponent,
  },
  {
    path: 'my-branch/booked-parcels/:id',
    component: BookedParcelDetailsComponent,
    //component: ParcelDetailsComponent,
  },
  {
    path: 'my-branch/ready-for-delivery',
    component: ReadyForDeliveryComponent,
  },
  {
    path: 'my-branch/out-for-delivery',
    component: OutForDeliveryComponent,
  },
  {
    path: 'my-branch/door-delivery',
    component: DoorDeliveryStatusComponent,
  },
  */

  {
    path: 'my-branch',
    component: MybranchDashboardComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/booked',
    component: BookedParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/arrived',
    component: ArrivedParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/shift',
    component: ShiftParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/booked-parcels',
    component: BookedParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/booked-parcels/:id',
    component: BookedParcelDetailsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/ready-for-delivery',
    component: ReadyForDeliveryComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/out-for-delivery',
    component: OutForDeliveryComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },
  {
    path: 'my-branch/door-delivery',
    component: DoorDeliveryStatusComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: [
        'BRANCH_MANAGER',
        'BRANCH_EXECUTIVE',
        'REGIONAL_MANAGER',
        'REGIONAL_EXECUTIVE',
      ],
    },
  },

  // MyRegional

  {
    path: 'my-regional',
    component: MyregionalDashboardComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN', 'REGIONAL_MANAGER', 'REGIONAL_EXECUTIVE'],
    },
  },
  {
    path: 'my-regional/booked-parcels',
    component: RegionalBookedParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN', 'REGIONAL_MANAGER', 'REGIONAL_EXECUTIVE'],
    },
  },
  {
    path: 'my-regional/shift-destination',
    component: ShiftDestinationComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN', 'REGIONAL_MANAGER', 'REGIONAL_EXECUTIVE'],
    },
  },
  {
    path: 'my-regional/arrived-parcels',
    component: RegionalArrivedParcelsComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN', 'REGIONAL_MANAGER', 'REGIONAL_EXECUTIVE'],
    },
  },
  {
    path: 'my-regional/shift-to-branch',
    component: ShiftDestinationBranchComponent,
    canActivate: [authGuard, roleGuard],
    data: {
      roles: ['SUPER_ADMIN', 'REGIONAL_MANAGER', 'REGIONAL_EXECUTIVE'],
    },
  },
  // Shared
  {
    path: 'shared/parcel-details/:parcelId',
    component: ParcelDetailsComponent,
  },
  {
    path: 'unauthorized',
    loadComponent: () =>
      import('./shared/unauthorized/unauthorized.component').then(
        (m) => m.UnauthorizedComponent,
      ),
  },

  /*
  {
    path: 'my-regional',
    component: MyregionalDashboardComponent,
  },
  {
    path: 'my-regional/booked-parcels',
    component: RegionalBookedParcelsComponent,
  },
  {
    path: 'my-regional/shift-destination',
    component: ShiftDestinationComponent,
  },
  {
    path: 'my-regional/arrived-parcels',
    component: RegionalArrivedParcelsComponent,
  },
  {
    path: 'my-regional/shift-to-branch',
    component: ShiftDestinationBranchComponent,
  },
  */

  /*
  {
    path: 'my-branch',
    component: MybranchDashboardComponent,
    children: [
      { path: 'booked', component: BookedParcelsComponent },
      { path: 'arrived', component: ArrivedParcelsComponent },
      { path: 'shift', component: ShiftParcelsComponent },
    ],
  },
  */
];
