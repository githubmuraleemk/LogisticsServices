import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import {
  BillingService,
  Payment,
} from '../../../core/services/billing.service';

@Component({
  selector: 'app-payment-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './payment-list.component.html',
  styleUrls: ['./payment-list.component.css'],
})
export class PaymentListComponent implements OnInit {
  payments: Payment[] = [];
  filtered: Payment[] = [];

  loading = false;

  // 🔍 Search
  search = {
    parcelId: '',
    paymentMode: '',
    status: '',
  };

  constructor(private service: BillingService) {}

  ngOnInit() {
    this.loadPayments();
  }

  loadPayments() {
    this.loading = true;
    this.service.getAll().subscribe({
      next: (res) => {
        this.payments = res || [];
        this.filtered = [...this.payments];
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  /* =========================
     FILTER
  ========================= */
  applyFilter() {
    this.filtered = this.payments.filter(
      (p) =>
        (!this.search.parcelId ||
          p.parcelId?.toString().includes(this.search.parcelId.toString())) &&
        (!this.search.paymentMode ||
          p.paymentMode === this.search.paymentMode) &&
        (!this.search.status || p.paymentStatus === this.search.status),
    );
  }
}
