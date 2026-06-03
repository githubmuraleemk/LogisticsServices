import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {
  CustomerService,
  CustomerResponse,
} from '../../../core/services/customer.service';

@Component({
  selector: 'app-customer-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customer-list.component.html',
  styleUrls: ['./customer-list.component.css'],
})
export class CustomerListComponent implements OnInit {
  customers: CustomerResponse[] = [];
  filtered: CustomerResponse[] = [];

  loading = false;
  editMode = false;

  selected: any = {};

  search = {
    name: '',
    mobile: '',
    city: '',
    customerType: '',
    status: '',
  };

  constructor(private service: CustomerService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.loading = true;
    this.service.getAll().subscribe({
      next: (res) => {
        this.customers = res;
        this.filtered = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  applyFilter() {
    this.filtered = this.customers.filter(
      (c) =>
        (!this.search.name ||
          c.name?.toLowerCase().includes(this.search.name.toLowerCase())) &&
        (!this.search.mobile || c.mobile?.includes(this.search.mobile)) &&
        (!this.search.city ||
          c.city?.toLowerCase().includes(this.search.city.toLowerCase())) &&
        (!this.search.customerType ||
          c.customerType === this.search.customerType) &&
        (!this.search.status || c.status === this.search.status),
    );
  }

  addNew() {
    this.selected = {
      customerType: 'INDIVIDUAL',
      creditAllowed: false,
      status: 'ACTIVE',
    };
    this.editMode = true;
  }

  edit(c: CustomerResponse) {
    this.selected = { ...c };
    this.editMode = true;
  }

  save() {
    if (!this.selected.name || !this.selected.mobile) {
      alert('Name and Mobile are required');
      return;
    }

    if (this.selected.customerId) {
      this.service
        .update(this.selected.customerId, this.selected)
        .subscribe(() => {
          alert('Updated');
          this.closeModal();
          this.load();
        });
    } else {
      this.service.create(this.selected).subscribe(() => {
        alert('Created');
        this.closeModal();
        this.load();
      });
    }
  }

  delete(c: CustomerResponse) {
    if (!confirm('Delete this customer?')) return;

    this.service.delete(c.customerId).subscribe(() => {
      alert('Deleted');
      this.load();
    });
  }

  closeModal() {
    this.editMode = false;
  }

  reset() {
    this.selected = {};
  }
}
