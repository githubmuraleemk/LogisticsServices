import { Component, OnInit } from '@angular/core';

import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-regional-arrived-parcels',
  imports: [CommonModule, FormsModule],
  templateUrl: './regional-arrived-parcels.component.html',
  styleUrls: ['./regional-arrived-parcels.component.css'],
})
export class RegionalArrivedParcelsComponent implements OnInit {
  parcels: Parcel[] = [];

  filteredParcels: Parcel[] = [];

  paginatedParcels: Parcel[] = [];

  selectedTrackingNumbers: string[] = [];

  // Lookup Maps

  branchMap: { [key: number]: string } = {};
  regionMap: { [key: number]: string } = {};

  //branchMap: { [key: number]: string } = {};
  //regionalMap: { [key: number]: string } = {};

  // Search

  trackingNumber = '';

  fromBranch = '';

  fromRegion = '';

  bookingDate = '';

  // Pagination

  currentPage = 1;

  rowsPerPage: number | 'All' = 5;

  totalPages = 0;

  pages: number[] = [];

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
    this.loadLookups();
    this.loadRegions();
    this.loadBranches();
    this.loadParcels();
  }

  // =========================
  // LOOKUPS
  // =========================

  loadLookups(): void {
    this.masterService.getRegions().subscribe({
      next: (regions) => {
        regions.forEach((r: any) => {
          this.regionMap[r.regionalId] = r.regionalName;
        });
      },
    });

    this.masterService.getAllBranches().subscribe({
      next: (branches) => {
        branches.forEach((b: any) => {
          this.branchMap[b.branchId] = b.branchName;
        });
      },
    });
  }

  loadRegions(): void {
    this.masterService.getRegions().subscribe({
      next: (data) => {
        data.forEach((r: any) => {
          this.regionMap[r.regionalId] = r.regionalName;
        });
      },
    });
  }

  loadBranches(): void {
    this.masterService.getAllBranches().subscribe({
      next: (data) => {
        data.forEach((b: any) => {
          this.branchMap[b.branchId] = b.branchName;
        });
      },
    });
  }

  getBranchName(id: number): string {
    return this.branchMap[id] || '-';
  }

  getRegionName(id: number): string {
    return this.regionMap[id] || '-';
  }

  loadParcels(): void {
    const regionalId = this.authService.getRegionalId();

    this.parcelService.getDestinationArrivedParcels(regionalId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;
        this.updatePagination();
      },

      error: (err) => {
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
          .toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      const branchName = this.getBranchName(
        parcel.bookingBranchId,
      ).toLowerCase();

      const regionName = this.getRegionName(
        parcel.bookingRegionalId,
      ).toLowerCase();

      const branchMatch =
        !this.fromBranch || branchName.includes(this.fromBranch.toLowerCase());

      const regionMatch =
        !this.fromRegion || regionName.includes(this.fromRegion.toLowerCase());

      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const dateMatch = !this.bookingDate || formattedDate === this.bookingDate;

      return trackingMatch && branchMatch && regionMatch && dateMatch;
    });

    this.currentPage = 1;
    this.updatePagination();
  }
   

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      // Tracking filter
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      // Branch name filter
      const branchMatch =
        !this.fromBranch ||
        parcel.bookingBranchName
          ?.toLowerCase()
          .includes(this.fromBranch.toLowerCase());

      // Region name filter
      const regionMatch =
        !this.fromRegion ||
        parcel.bookingRegionalName
          ?.toLowerCase()
          .includes(this.fromRegion.toLowerCase());

      // Date filter
      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const dateMatch = !this.bookingDate || formattedDate === this.bookingDate;

      return trackingMatch && branchMatch && regionMatch && dateMatch;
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

      const branchName = this.branchMap[parcel.bookingBranchId] || '';

      const regionName = this.regionMap[parcel.bookingRegionalId] || '';

      const branchMatch =
        !this.fromBranch ||
        branchName.toLowerCase().includes(this.fromBranch.toLowerCase());

      const regionMatch =
        !this.fromRegion ||
        regionName.toLowerCase().includes(this.fromRegion.toLowerCase());

      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const dateMatch = !this.bookingDate || formattedDate === this.bookingDate;

      return trackingMatch && branchMatch && regionMatch && dateMatch;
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
      regionalId: this.authService.getRegionalId(),
    };

    this.parcelService.arriveDestinationBulk(payload).subscribe({
      next: (response) => {
        alert(response);
        this.loadParcels();
        this.selectedTrackingNumbers = [];
      },

      error: (err) => {
        console.error(err);
        alert('Failed to mark arrived');
      },
    });
  }
}
