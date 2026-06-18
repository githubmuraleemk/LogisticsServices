import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';

import { Invoice } from '../../../core/models/invoice.model';
import { InvoiceService } from '../../../core/services/invoice.service';

@Component({
  selector: 'app-invoice-preview',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './invoice-preview.component.html',
  styleUrls: ['./invoice-preview.component.css'],
})
export class InvoicePreviewComponent implements OnInit {
  invoice!: Invoice;

  invoiceId!: number;

  loading = true;

  companyName = 'MSP Logistics';
  companyAddress = 'Salem, Tamil Nadu';
  gstNumber = '33ABCDE1234F1Z5';
  companyPhone = '+91 XXXXX XXXXX';

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private invoiceService: InvoiceService,
  ) {}

  ngOnInit(): void {
    this.invoiceId = Number(this.route.snapshot.paramMap.get('id'));

    this.loadInvoice();
  }

  loadInvoice(): void {
    this.invoiceService.getInvoiceById(this.invoiceId).subscribe({
      next: (response) => {
        this.invoice = response;

        this.loading = false;
      },

      error: (error) => {
        console.error('Error loading invoice', error);

        this.loading = false;
      },
    });
  }

  printInvoice(): void {
    window.print();
  }

  close(): void {
    this.router.navigate(['/parcel-invoice']);
  }
}
