import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { FormsModule } from '@angular/forms';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-arrived-parcels',
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './arrived-parcels.component.html',
  styleUrls: ['./arrived-parcels.component.css'],
})
export class ArrivedParcelsComponent implements OnInit {
  parcels: Parcel[] = [];

  filteredParcels: Parcel[] = [];

  paginatedParcels: Parcel[] = [];

  selectedTrackingNumbers: string[] = [];

  // Search

  trackingNumber = '';

  bookingDate = '';

  fromRegion = '';

  fromBranch = '';

  contactNumber = '';

  // Pagination

  currentPage = 1;

  rowsPerPage: number | 'All' = 5;

  totalPages = 0;

  pages: number[] = [];

  branchMap: { [key: number]: string } = {};

  regionalMap: { [key: number]: string } = {};

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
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

  loadParcels(): void {
    const branchId = this.authService.getBranchId();

    this.parcelService.getArrivedBranchParcels(branchId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;

        this.filteredParcels = data;

        this.updatePagination();
      },

      error: (err: any) => {
        console.error(err);
      },
    });
  }

  /*
  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      const regionMatch =
        !this.fromRegion ||
        parcel.bookingRegionalId?.toString().includes(this.fromRegion);

      const branchMatch =
        !this.fromBranch ||
        parcel.bookingBranchId?.toString().includes(this.fromBranch);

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
    */
  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      const regionName = this.regionalMap[parcel.bookingRegionalId] || '';

      const branchName = this.branchMap[parcel.bookingBranchId] || '';

      const regionMatch =
        !this.fromRegion ||
        regionName.toLowerCase().includes(this.fromRegion.toLowerCase());

      const branchMatch =
        !this.fromBranch ||
        branchName.toLowerCase().includes(this.fromBranch.toLowerCase());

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
      this.paginatedParcels = [...this.filteredParcels];

      this.pages = [1];

      return;
    }

    this.totalPages = Math.ceil(this.filteredParcels.length / this.rowsPerPage);

    this.pages = Array.from({ length: this.totalPages }, (_, i) => i + 1);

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

  toggleParcel(trackingNumber: string, event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers.push(trackingNumber);
    } else {
      this.selectedTrackingNumbers = this.selectedTrackingNumbers.filter(
        (tn) => tn !== trackingNumber,
      );
    }
  }

  toggleMarkAll(event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers = this.paginatedParcels.map(
        (p) => p.trackingNumber,
      );
    } else {
      this.selectedTrackingNumbers = [];
    }
  }

  markArrived(): void {
    if (this.selectedTrackingNumbers.length === 0) {
      alert('Select parcels');

      return;
    }

    const payload = {
      trackingNumbers: this.selectedTrackingNumbers,

      branchId: this.authService.getBranchId(),
    };

    this.parcelService.moveToBranchBulk(payload).subscribe({
      next: (response) => {
        alert(response);

        this.selectedTrackingNumbers = [];

        this.loadParcels();
      },

      error: (err: any) => {
        console.error(err);

        alert('Arrival failed');
      },
    });
  }
}
