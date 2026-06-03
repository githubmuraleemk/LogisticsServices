import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-ready-for-delivery',
  imports: [CommonModule, FormsModule, RouterModule],
  standalone: true,
  templateUrl: './ready-for-delivery.component.html',
  styleUrls: ['./ready-for-delivery.component.css'],
})
export class ReadyForDeliveryComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];

  //selectedParcel?: Parcel;
  loading = false;
  branchId: number = 0;

  // Search Fields
  trackingNumber = '';
  bookingDate = '';
  fromRegion = '';
  fromBranch = '';
  contactNumber = '';

  // Pagination
  rowsPerPage: number | 'All' = 10;
  currentPage = 1;
  pages: number[] = [];

  regionalMap: { [key: number]: string } = {};
  branchMap: { [key: number]: string } = {};

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private masterService: MasterService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.branchId = this.authService.getBranchId();

    console.log('Ready For Delivery BranchId:', this.branchId);
    this.loadLookups();

    this.loadParcels();
  }

  loadLookups(): void {
    this.masterService.getRegions().subscribe({
      next: (regions) => {
        regions.forEach((r: any) => {
          this.regionalMap[r.regionalId] = r.regionalName;
        });
      },
      error: (err) => console.error(err),
    });

    this.masterService.getAllBranches().subscribe({
      next: (branches) => {
        branches.forEach((b: any) => {
          this.branchMap[b.branchId] = b.branchName;
        });
      },
      error: (err) => console.error(err),
    });
  }

  /*
  loadParcels(): void {
    this.parcelService.getReadyForDeliveryParcels(this.branchId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;

        this.updatePagination();
      },

      error: (err: any) => {
        console.error('Ready delivery load failed', err);
      },
    });
  }
    */

  loadParcels(): void {
    this.loading = true;

    this.parcelService.getReadyForDeliveryParcels(this.branchId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;

        this.updatePagination();

        this.loading = false;
      },

      error: (err: any) => {
        console.error('Ready delivery load failed', err);

        this.loading = false;
      },
    });
  }

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      /*
          const regionMatch =
        !this.fromRegion ||
        parcel.bookingRegionalId?.toString().includes(this.fromRegion);

      const branchMatch =
        !this.fromBranch ||
        parcel.bookingBranchId?.toString().includes(this.fromBranch);
        */

      const regionMatch =
        !this.fromRegion ||
        this.regionalMap[parcel.bookingRegionalId]
          ?.toLowerCase()
          .includes(this.fromRegion.toLowerCase());

      const branchMatch =
        !this.fromBranch ||
        this.branchMap[parcel.bookingBranchId]
          ?.toLowerCase()
          .includes(this.fromBranch.toLowerCase());

      const contactMatch =
        !this.contactNumber ||
        parcel.contactNumber?.includes(this.contactNumber);

      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const dateMatch = !this.bookingDate || formattedDate === this.bookingDate;

      return (
        trackingMatch && regionMatch && branchMatch && contactMatch && dateMatch
      );
    });

    this.currentPage = 1;

    this.updatePagination();
  }

  updatePagination(): void {
    if (this.rowsPerPage === 'All') {
      this.paginatedParcels = this.filteredParcels;

      this.pages = [1];

      return;
    }

    const totalPages = Math.ceil(
      this.filteredParcels.length / this.rowsPerPage,
    );

    this.pages = Array.from({ length: totalPages }, (_, i) => i + 1);

    const start = (this.currentPage - 1) * this.rowsPerPage;

    const end = start + this.rowsPerPage;

    this.paginatedParcels = this.filteredParcels.slice(start, end);
  }

  onPageChange(page: number): void {
    this.currentPage = page;

    this.updatePagination();
  }

  onRowsPerPageChange(): void {
    this.currentPage = 1;

    this.updatePagination();
  }

  /*
  viewDetails(parcelId: number): void {
    this.parcelService.getParcelById(parcelId).subscribe({
      next: (data: Parcel) => {
        this.selectedParcel = data;
      },

      error: (err: any) => {
        console.error('Parcel details failed', err);
      },
    });
  }
    */

  viewDetails(parcelId: number): void {
    this.router.navigate(['/shared/parcel-details', parcelId]);
  }

  /*
  closeDetails(): void {
    this.selectedParcel = undefined;
  }
    */

  markDelivered(trackingNumber: string): void {
    const payload = {
      trackingNumber,

      branchId: this.authService.getBranchId(),
    };

    this.parcelService.deliverParcel(payload).subscribe({
      next: (response: any) => {
        alert(response);
        //this.closeDetails();
        this.loadParcels();
      },

      error: (err: any) => {
        console.error('Delivery failed', err);

        alert('Mark Delivered failed');
      },
    });
  }
}
