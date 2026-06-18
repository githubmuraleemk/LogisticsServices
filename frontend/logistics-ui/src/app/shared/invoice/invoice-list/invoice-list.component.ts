import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { Invoice } from '../../../core/models/invoice.model';
import { InvoiceService } from '../../../core/services/invoice.service';

@Component({
  selector: 'app-invoice-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './invoice-list.component.html',
  styleUrls: ['./invoice-list.component.css'],
})
export class InvoiceListComponent implements OnInit {
  invoices: Invoice[] = [];

  filteredInvoices: Invoice[] = [];

  search = {
    bookingDate: '',
    invoiceNumber: '',
    trackingNumber: '',
    customerName: '',
  };

  constructor(
    private invoiceService: InvoiceService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.loadInvoices();
  }

  loadInvoices(): void {
    this.invoiceService.getAllInvoices().subscribe((data) => {
      this.invoices = data;
      this.filteredInvoices = data;
    });
  }

  filterInvoices(): void {
    this.filteredInvoices = this.invoices.filter((invoice) => {
      const bookingDateMatch =
        !this.search.bookingDate ||
        invoice.bookingDate?.startsWith(this.search.bookingDate);

      const invoiceMatch =
        !this.search.invoiceNumber ||
        invoice.invoiceNumber
          ?.toLowerCase()
          .includes(this.search.invoiceNumber.toLowerCase());

      const trackingMatch =
        !this.search.trackingNumber ||
        invoice.trackingNumber
          ?.toLowerCase()
          .includes(this.search.trackingNumber.toLowerCase());

      const customerMatch =
        !this.search.customerName ||
        invoice.customerName
          ?.toLowerCase()
          .includes(this.search.customerName.toLowerCase());

      return bookingDateMatch && invoiceMatch && trackingMatch && customerMatch;
    });
  }

  resetFilters(): void {
    this.search = {
      bookingDate: '',
      invoiceNumber: '',
      trackingNumber: '',
      customerName: '',
    };

    this.filteredInvoices = [...this.invoices];
  }

  viewInvoice(invoiceId: number): void {
    this.router.navigate(['/invoices/view', invoiceId]);
  }

  printInvoice(invoiceId: number): void {
    this.router.navigate(['/invoices/view', invoiceId]);
  }
}
