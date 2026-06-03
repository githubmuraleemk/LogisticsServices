import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-booked-parcels',
  imports: [CommonModule, FormsModule],
  templateUrl: './booked-parcels.component.html',
  styleUrls: ['./booked-parcels.component.css'],
})
export class BookedParcelsComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];

  trackingNumber = '';
  bookingDate = '';
  //customerId = '';
  customerName = '';
  destinationRegion = '';
  destinationBranch = '';
  contactNumber = '';

  regions: any[] = [];
  branches: any[] = [];
  customers: any[] = [];

  constructor(
    private parcelService: ParcelService,
    private router: Router,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
    this.loadParcels();
    this.loadRegions();
    this.loadBranches();
    this.loadCustomers();
  }

  loadRegions(): void {
    this.masterService.getRegions().subscribe({
      next: (data) => {
        this.regions = data;
      },
      error: (err) => console.error(err),
    });
  }

  loadBranches(): void {
    this.masterService.getAllBranches().subscribe({
      next: (data) => {
        this.branches = data;
      },
      error: (err) => console.error(err),
    });
  }

  loadCustomers(): void {
    this.masterService.getCustomers().subscribe({
      next: (data) => {
        console.log('CUSTOMERS', data);
        this.customers = data;
      },
      error: (err) => console.error(err),
    });
  }

  loadParcels(): void {
    this.parcelService.getAllParcels().subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;
      },

      error: (err: any) => {
        console.error('Error fetching parcels', err);
      },
    });
  }

  /*
  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      return (
        parcel.trackingNumber
          .toLowerCase()
          .includes(this.trackingNumber.toLowerCase()) &&
        parcel.bookingDate.includes(this.bookingDate) &&
        parcel.customerId.toString().includes(this.customerId) &&
        parcel.contactNumber.includes(this.contactNumber)
      );
    });
  }
    */

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      const booking = parcel.bookingDate?.substring(0, 10);

      const bookingDateMatch =
        !this.bookingDate || booking === this.bookingDate;

      const customerMatch =
        !this.customerName ||
        this.getCustomerName(parcel.customerId)
          .toLowerCase()
          .includes(this.customerName.toLowerCase());

      const regionMatch =
        !this.destinationRegion ||
        this.getRegionName(parcel.destinationRegionId)
          .toLowerCase()
          .includes(this.destinationRegion.toLowerCase());

      const branchMatch =
        !this.destinationBranch ||
        this.getBranchName(parcel.destinationBranchId)
          .toLowerCase()
          .includes(this.destinationBranch.toLowerCase());

      const contactMatch =
        !this.contactNumber ||
        parcel.contactNumber?.includes(this.contactNumber);

      return (
        trackingMatch &&
        bookingDateMatch &&
        customerMatch &&
        regionMatch &&
        branchMatch &&
        contactMatch
      );
    });
  }

  viewDetails(parcelId: number): void {
    //this.router.navigate(['/my-branch/booked-parcels', parcelId]);
    this.router.navigate(['/shared/parcel-details', parcelId]);
  }

  getRegionName(id: number): string {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || '-';
  }

  getBranchName(id: number): string {
    return this.branches.find((b) => b.branchId === id)?.branchName || '-';
  }

  getCustomerName(id: number): string {
    return this.customers.find((c) => c.customerId === id)?.name || '-';
  }
}
