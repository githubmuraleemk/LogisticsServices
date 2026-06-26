import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-booking-success',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './booking-success.component.html',
  styleUrls: ['./booking-success.component.css'],
})
export class BookingSuccessComponent implements OnInit {
  data: any = null;

  constructor(private router: Router) {}

  ngOnInit(): void {
    this.data = history.state;

    if (!this.data || !this.data.trackingNumber) {
      this.router.navigate(['/customer-search']);
    }
  }

  printInvoice() {
    // We will connect this with Invoice Preview
    // in the next small enhancement.

    //this.router.navigate(['/invoice-list']);
    //this.router.navigate(['invoices/view/:id']);
    this.router.navigate(['/invoices/view', this.data.invoiceId]);
  }

  newBooking() {
    this.router.navigate(['/customer-search']);
  }

  invoiceList() {
    this.router.navigate(['/invoice-list']);
  }

  copyTrackingNumber() {
    navigator.clipboard.writeText(this.data.trackingNumber);

    alert('Tracking Number copied.');
  }
}
