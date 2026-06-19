import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

import {
  CustomerService,
  CustomerResponse,
} from '../../../core/services/customer.service';

@Component({
  selector: 'app-customer-search',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customer-search.component.html',
  styleUrls: ['./customer-search.component.css'],
})
export class CustomerSearchComponent {
  // 🔍 Search Model
  search = {
    keyword: '',
    name: '',
    mobile: '',
    phone: '',
    email: '',
    city: '',
    customerType: '',
    status: '',
  };

  // 📊 Data
  customers: CustomerResponse[] = [];
  selectedCustomer: CustomerResponse | null = null;

  // 🔄 UI State
  loading = false;
  noResults = false;

  editMode = false;

  newCustomer: any = {
    customerType: 'INDIVIDUAL',
    creditAllowed: false,
    status: 'ACTIVE',
  };

  constructor(
    private service: CustomerService,
    private router: Router,
  ) {}

  onQuickSearch() {
    const keyword = this.search.keyword?.trim();

    if (!keyword) {
      this.searchCustomer();
      return;
    }

    this.search.name = keyword;
    this.search.mobile = keyword;
    this.search.city = keyword;

    this.searchCustomer();
  }

  // 🔍 Search API Call
  searchCustomer() {
    this.loading = true;
    this.noResults = false;
    this.selectedCustomer = null;

    // ✅ Build query params dynamically
    const params: any = {};

    if (this.search.name) params.name = this.search.name;
    if (this.search.mobile) params.mobile = this.search.mobile;
    if (this.search.phone) params.phone = this.search.phone;
    if (this.search.email) params.email = this.search.email;
    if (this.search.city) params.city = this.search.city;
    if (this.search.customerType)
      params.customerType = this.search.customerType;
    if (this.search.status) params.status = this.search.status;

    // 🚀 Call backend search API
    this.service.search(params).subscribe({
      next: (res: CustomerResponse[]) => {
        this.customers = res || [];
        this.noResults = this.customers.length === 0;
        this.loading = false;
      },
      error: (err) => {
        console.error('Search failed', err);
        this.loading = false;
        this.noResults = true;
      },
    });
  }

  // 👤 Select Customer
  selectCustomer(customer: CustomerResponse) {
    this.selectedCustomer = customer;
  }

  // ❌ Clear Selection
  clearSelection() {
    this.selectedCustomer = null;
  }

  // 🚀 Proceed to Booking
  proceedBooking() {
    if (!this.selectedCustomer) {
      alert('Please select a customer');
      return;
    }

    this.router.navigate(['/parcel-booking'], {
      state: { customer: this.selectedCustomer },
    });
  }

  // ➕ Navigate to Add Customer
  /*
  addCustomer() {
    this.router.navigate(['/admin/customers']); // align with your route
  }
    */

  addCustomer() {
    this.newCustomer = {
      customerType: 'INDIVIDUAL',
      creditAllowed: false,
      status: 'ACTIVE',
    };

    this.editMode = true;
  }

  closeModal() {
    this.editMode = false;
  }

  saveCustomer() {
    if (!this.newCustomer.name || !this.newCustomer.mobile) {
      alert('Name and Mobile are required');
      return;
    }

    this.service.create(this.newCustomer).subscribe({
      next: (createdCustomer) => {
        alert('Customer Created');

        this.selectedCustomer = createdCustomer;

        this.editMode = false;

        this.customers = [createdCustomer, ...this.customers];
      },
      error: (err) => {
        console.error(err);
        alert('Failed to create customer');
      },
    });
  }
}
