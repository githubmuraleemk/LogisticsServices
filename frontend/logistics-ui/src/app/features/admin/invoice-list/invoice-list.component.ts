import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import {
  BillingService,
  Invoice,
} from '../../../core/services/billing.service';

@Component({
  selector: 'app-invoice-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './invoice-list.component.html',
  styleUrls: ['./invoice-list.component.css'],
})
export class InvoiceListComponent implements OnInit {
  invoices: Invoice[] = [];
  filtered: Invoice[] = [];

  selected: Invoice | null = null;

  loading = false;
  viewMode = false;

  // 🔍 Search
  search = {
    invoiceId: '',
    customerId: '',
    status: '',
  };

  constructor(private service: BillingService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.loading = true;

    this.service.getAllInvoices().subscribe({
      next: (res) => {
        this.invoices = res;
        this.filtered = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  // 🔍 Filter
  applyFilter() {
    this.filtered = this.invoices.filter(
      (i) =>
        (!this.search.invoiceId ||
          i.invoiceId?.toString().includes(this.search.invoiceId)) &&
        (!this.search.customerId ||
          i.customerId?.toString().includes(this.search.customerId)) &&
        (!this.search.status || i.paymentStatus === this.search.status),
    );
  }

  // 👁️ View Details
  view(invoice: Invoice) {
    console.log('Selected Invoice:', invoice); // ✅ Debug
    this.selected = invoice;
    this.viewMode = true;
  }

  closeModal() {
    this.viewMode = false;
    this.selected = null;
  }

  // ✅ Temporary City Mapping (from your Master data)
  cityMap: { [key: number]: string } = {
    1: 'Salem',
    2: 'Trichy',
    3: 'Chennai',
    4: 'Coimbatore',
    5: 'Bangalore',
  };

  getCityName(id: number | null | undefined): string {
    if (!id) return '-';
    return this.cityMap[id] || `City-${id}`;
  }
}
