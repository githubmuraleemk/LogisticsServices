import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { switchMap } from 'rxjs';

import { ParcelService } from '../../../core/services/parcel.service';
import { MasterService } from '../../../core/services/master.service';
import { BillingService } from '../../../core/services/billing.service';

import { ParcelBooking } from '../../../core/models/booking.model';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-parcel-booking',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './parcel-booking.component.html',
  styleUrls: ['./parcel-booking.component.css'],
})
export class ParcelBookingComponent {
  customer: any;

  booking: ParcelBooking = {
    bookingBranchId: 0, // will be set from JWT
    bookingRegionalId: 0, // will be set from JWT
    destinationRegionId: null,
    destinationBranchId: null,
    articleId: null,
    quantity: 0,
    weight: 0,
    paymentMode: 'CASH',
    deliveryType: 'DOOR_DELIVERY',
    destinationAddress: '',
    contactNumber: '',
  };

  regions: any[] = [];
  destBranches: any[] = [];
  articles: any[] = [];

  estimatedAmount = 0;
  baseAmount = 0;
  taxAmount = 0;

  constructor(
    private router: Router,
    private parcelService: ParcelService,
    private master: MasterService,
    private billing: BillingService,
    private auth: AuthService,
  ) {
    this.customer = history.state.customer;
  }

  /*
  ngOnInit() {
    const user = this.auth.getUserDetailsFromToken();

    if (user) {
      this.booking.bookingBranchId = user.branchId;
      this.booking.bookingRegionalId = user.regionalId;
    }

    this.loadRegions();
    this.loadArticles();

    if (this.customer) {
      this.booking.customerId = this.customer.customerId;
      this.booking.contactNumber = this.customer.mobile;
      this.booking.destinationAddress = this.customer.city;
    }
  }
    */

  ngOnInit() {
    const user = this.auth.getUserDetailsFromToken();

    if (!user) {
      alert('Session expired. Please login again.');
      this.router.navigate(['/login']);
      return;
    }

    // ✅ Set booking origin (FROM)
    this.booking.bookingBranchId = user.branchId;
    this.booking.bookingRegionalId = user.regionalId;

    // 🔥 IMPORTANT: also align with billing naming
    //this.booking.fromRegionalId = user.regionalId;

    console.log('Logged-in user context:', user);

    this.loadRegions();
    this.loadArticles();

    if (this.customer) {
      this.booking.customerId = this.customer.customerId;
      this.booking.contactNumber = this.customer.mobile;
      this.booking.destinationAddress = this.customer.city;
    }
  }

  loadRegions() {
    this.master.getRegions().subscribe((res) => (this.regions = res));
  }

  loadBranches() {
    if (!this.booking.destinationRegionId) {
      this.destBranches = [];
      return;
    }

    this.master
      .getBranches(this.booking.destinationRegionId)
      .subscribe((res) => {
        this.destBranches = res;
        this.booking.destinationBranchId = null;
      });
  }

  loadArticles() {
    this.master.getArticles().subscribe((res) => (this.articles = res));
  }

  // 🔥 FINAL SUBMIT (CLEAN DTO MAPPING)
  submit() {
    if (
      !this.booking.destinationRegionId ||
      !this.booking.destinationBranchId ||
      !this.booking.articleId ||
      !this.booking.quantity ||
      !this.booking.weight
    ) {
      alert('Please fill all required fields');
      return;
    }

    const parcelPayload: ParcelBooking = {
      ...this.booking,
      customerId: this.customer.customerId,
    };

    this.parcelService
      .bookParcel(parcelPayload)
      .pipe(
        switchMap((res: any) => {
          console.log('BOOK RESPONSE:', res);

          // ✅ ONLY send what BillingRequest expects
          const billingPayload = {
            parcelId: res.parcelId,
            customerId: parcelPayload.customerId,
            articleId: parcelPayload.articleId,
            weight: parcelPayload.weight,
            quantity: parcelPayload.quantity,
            fromRegionalId: parcelPayload.bookingRegionalId,
            toRegionalId: parcelPayload.destinationRegionId,
            paymentMode: parcelPayload.paymentMode,
          };

          console.log('FINAL BILLING PAYLOAD:', billingPayload);

          return this.billing.pay(billingPayload).pipe(switchMap(() => [res]));
        }),
      )
      .subscribe({
        next: (res) => {
          this.router.navigate(['/booking-success'], {
            state: {
              ...res,
              totalAmount: this.estimatedAmount,
            },
          });
        },
        error: (err) => {
          console.error('Booking or Billing failed', err);
          alert('Something went wrong. Please retry.');
        },
      });
  }

  // 🔹 Debounced Calculation
  private timer: any;

  calculateAmount() {
    clearTimeout(this.timer);

    this.timer = setTimeout(() => {
      if (
        !this.booking.destinationRegionId ||
        !this.booking.articleId ||
        !this.booking.weight ||
        !this.booking.quantity
      )
        return;

      const payload = {
        parcelId: 0,
        customerId: this.customer?.customerId,
        articleId: this.booking.articleId,
        weight: this.booking.weight,
        fromRegionalId: this.booking.bookingRegionalId,
        toRegionalId: this.booking.destinationRegionId,
        quantity: this.booking.quantity,
      };

      this.billing.calculate(payload).subscribe((res) => {
        this.baseAmount = res.baseAmount;
        this.taxAmount = res.taxAmount;
        this.estimatedAmount = res.totalAmount;
      });
    }, 400);
  }
}
