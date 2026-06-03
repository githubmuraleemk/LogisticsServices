import { Component, OnInit } from '@angular/core';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService } from '../../../core/services/master.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-door-delivery-status',
  imports: [CommonModule, FormsModule],
  templateUrl: './door-delivery-status.component.html',
  styleUrls: ['./door-delivery-status.component.css'],
})
export class DoorDeliveryStatusComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];

  //selectedParcel?: Parcel;

  loading = false;
  successMessage = '';
  errorMessage = '';

  branchId!: number;

  trackingId = '';
  bookingDate = '';
  fromRegion = '';
  fromBranch = '';
  contactNumber = '';

  page = 1;
  rowsPerPage = 5;
  totalPages = 1;

  selectAll = false;

  regions: any[] = [];
  branches: any[] = [];

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private masterService: MasterService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    /*
    const user = this.authService.getUser();

    if (user?.branchId) {
      this.branchId = user.branchId;
      this.loadParcels();
    }
      */

    this.loadRegions();
    this.loadBranches();
    this.branchId = this.authService.getBranchId();

    console.log('Ready For Delivery BranchId:', this.branchId);

    this.loadParcels();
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

  loadParcels() {
    this.loading = true;

    this.parcelService.getDoorDeliveryParcels(this.branchId).subscribe({
      next: (data) => {
        this.parcels = data.map((p) => ({
          ...p,
          selected: false,
        }));

        this.applyFilters();
        this.loading = false;
      },

      error: () => {
        this.errorMessage = 'Failed to load parcels';
        this.loading = false;
      },
    });
  }

  /*
  applyFilters() {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const booking = parcel.bookingDate?.substring(0, 10);

      return (
        (!this.trackingId ||
          parcel.trackingNumber
            ?.toLowerCase()
            .includes(this.trackingId.toLowerCase())) &&
        (!this.bookingDate || booking === this.bookingDate) &&
        (!this.fromRegion ||
          String(parcel.bookingRegionalId).includes(this.fromRegion)) &&
        (!this.fromBranch ||
          String(parcel.bookingBranchId).includes(this.fromBranch)) &&
        (!this.contactNumber ||
          parcel.contactNumber?.includes(this.contactNumber))
      );
    });

    this.totalPages =
      Math.ceil(this.filteredParcels.length / this.rowsPerPage) || 1;

    this.page = 1;
    this.updatePagination();
  }
    */

  applyFilters() {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const booking = parcel.bookingDate?.substring(0, 10);

      const trackingMatch =
        !this.trackingId ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingId.toLowerCase());

      const bookingDateMatch =
        !this.bookingDate || booking === this.bookingDate;

      /*
        const regionMatch =
        !this.fromRegion ||
        parcel.bookingRegionalName
          ?.toLowerCase()
          .includes(this.fromRegion.toLowerCase());    
          */

      const regionName = this.getRegionName(parcel.bookingRegionalId);
      const regionMatch =
        !this.fromRegion ||
        regionName.toLowerCase().includes(this.fromRegion.toLowerCase());

      /*
          const branchMatch =
        !this.fromBranch ||
        parcel.bookingBranchName
          ?.toLowerCase()
          .includes(this.fromBranch.toLowerCase());
          */

      const branchName = this.getBranchName(parcel.bookingBranchId);
      const branchMatch =
        !this.fromBranch ||
        branchName.toLowerCase().includes(this.fromBranch.toLowerCase());

      const contactMatch =
        !this.contactNumber ||
        parcel.contactNumber?.includes(this.contactNumber);

      return (
        trackingMatch &&
        bookingDateMatch &&
        regionMatch &&
        branchMatch &&
        contactMatch
      );
    });

    this.totalPages =
      Math.ceil(this.filteredParcels.length / this.rowsPerPage) || 1;

    this.page = 1;
    this.updatePagination();
  }

  updatePagination() {
    const start = (this.page - 1) * this.rowsPerPage;

    const end = start + this.rowsPerPage;

    this.paginatedParcels = this.filteredParcels.slice(start, end);
  }

  changePage(page: number) {
    if (page >= 1 && page <= this.totalPages) {
      this.page = page;
      this.updatePagination();
    }
  }

  toggleSelectAll() {
    this.paginatedParcels.forEach((p) => (p.selected = this.selectAll));
  }

  /*
  toggleSelectAll() {
    this.paginatedParcels.forEach((p: any) => (p.selected = this.selectAll));
  }
    */

  /*
  openDetails(parcel: Parcel) {
    this.selectedParcel = parcel;
  }
    */

  openDetails(parcel: Parcel): void {
    this.router.navigate(['/shared/parcel-details', parcel.parcelId]);
  }

  /*  
closeModal() {
    this.selectedParcel = undefined;
  }
    */

  markDeliveredSingle(parcel: Parcel) {
    const payload = {
      trackingNumbers: [parcel.trackingNumber],
      branchId: this.branchId,
    };

    this.deliver(payload);
  }

  markDeliveredBulk() {
    const trackingNumbers = this.parcels
      .filter((p) => p.selected)
      .map((p) => p.trackingNumber);

    if (trackingNumbers.length === 0) {
      alert('Select parcels first');
      return;
    }

    const payload = {
      trackingNumbers,
      branchId: this.branchId,
    };

    this.deliver(payload);
  }

  private deliver(payload: any) {
    this.parcelService.deliverParcelBulk(payload).subscribe({
      next: () => {
        this.successMessage = 'Parcel delivered successfully';

        this.loadParcels();
      },

      error: () => {
        this.errorMessage = 'Failed to update';
      },
    });
  }

  getRegionName(id: number): string {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || '-';
  }

  getBranchName(id: number): string {
    return this.branches.find((b) => b.branchId === id)?.branchName || '-';
  }
}
