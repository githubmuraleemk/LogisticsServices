import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { TransportService } from '../../../core/services/transport.service';
import { MasterService } from '../../../core/services/master.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-out-for-delivery',
  imports: [CommonModule, FormsModule],
  templateUrl: './out-for-delivery.component.html',
  styleUrls: ['./out-for-delivery.component.css'],
})
export class OutForDeliveryComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];

  //selectedParcel: Parcel | null = null;

  //showDetailsModal = false;
  showVehiclePopup = false;

  selectedVehicleId: number | null = null;
  selectedVehicle: any = null;

  vehicles: any[] = [];

  selectedParcelIds: number[] = [];

  loading = false;

  successMessage = '';
  errorMessage = '';

  trackingNumber = '';
  bookingDate = '';
  fromRegion = '';
  fromBranch = '';
  contactNumber = '';

  rowsPerPage: any = 5;
  currentPage = 1;
  pages: number[] = [];

  regionalMap: { [key: number]: string } = {};
  branchMap: { [key: number]: string } = {};

  constructor(
    private parcelService: ParcelService,
    private transportService: TransportService,
    private authService: AuthService,
    private masterService: MasterService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.loadLookups();
    this.loadParcels();
    this.loadVehicles();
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
    this.loading = true;

    const branchId = this.authService.getBranchId();

    this.parcelService.getOutForDeliveryParcels(branchId).subscribe({
      next: (data) => {
        this.parcels = data.filter((p) => p.deliveryType === 'DOOR_DELIVERY');

        this.filteredParcels = [...this.parcels];

        this.updatePagination();

        this.loading = false;
      },

      error: () => {
        this.loading = false;

        this.errorMessage = 'Failed to load parcels';
      },
    });
  }

  loadVehicles(): void {
    this.transportService.getAllVehicles().subscribe({
      next: (data) => {
        this.vehicles = data;
      },

      error: () => {
        this.errorMessage = 'Failed to load vehicles';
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
        String(parcel.bookingRegionalId).includes(this.fromRegion);

      const branchMatch =
        !this.fromBranch ||
        String(parcel.bookingBranchId).includes(this.fromBranch);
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

      const dateMatch =
        !this.bookingDate ||
        parcel.bookingDate?.substring(0, 10) === this.bookingDate;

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

      this.pages = [];

      return;
    }

    const start = (this.currentPage - 1) * this.rowsPerPage;

    const end = start + Number(this.rowsPerPage);

    this.paginatedParcels = this.filteredParcels.slice(start, end);

    this.pages = Array.from(
      {
        length: Math.ceil(this.filteredParcels.length / this.rowsPerPage),
      },
      (_, i) => i + 1,
    );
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
  viewDetails(parcel: Parcel): void {
    this.selectedParcel = parcel;

    this.showDetailsModal = true;
  }
    */

  viewDetails(parcelId: number): void {
    this.router.navigate(['/shared/parcel-details', parcelId]);
  }

  /*
  closeModal(): void {
    this.showDetailsModal = false;

    this.selectedParcel = null;
  }
    */

  /* ======================
     CHECKBOX SELECTION
     ====================== */

  toggleSelection(parcelId: number): void {
    if (this.selectedParcelIds.includes(parcelId)) {
      this.selectedParcelIds = this.selectedParcelIds.filter(
        (id) => id !== parcelId,
      );
    } else {
      this.selectedParcelIds.push(parcelId);
    }
  }

  isSelected(parcelId: number): boolean {
    return this.selectedParcelIds.includes(parcelId);
  }

  toggleSelectAll(event: any): void {
    if (event.target.checked) {
      this.selectedParcelIds = this.paginatedParcels.map((p) => p.parcelId);
    } else {
      this.selectedParcelIds = [];
    }
  }

  isAllSelected(): boolean {
    return (
      this.paginatedParcels.length > 0 &&
      this.selectedParcelIds.length === this.paginatedParcels.length
    );
  }

  /* ======================
     VEHICLE POPUP
     ====================== */

  openVehiclePopup(): void {
    if (this.selectedParcelIds.length === 0) {
      return;
    }

    this.selectedVehicleId = null;
    this.selectedVehicle = null;

    this.showVehiclePopup = true;
  }

  closeVehiclePopup(): void {
    this.showVehiclePopup = false;

    this.selectedVehicleId = null;

    this.selectedVehicle = null;
  }

  onVehicleChange(): void {
    this.selectedVehicle = this.vehicles.find(
      (v) => v.vehicleId == this.selectedVehicleId,
    );
  }

  /* ======================
     CONFIRM DELIVERY LOAD
     ====================== */

  confirmOutForDelivery(): void {
    if (this.selectedParcelIds.length === 0) {
      alert('Select parcels');

      return;
    }

    if (!this.selectedVehicleId) {
      alert('Select vehicle');

      return;
    }

    const payload = {
      parcelIds: this.selectedParcelIds,

      deliveryVehicleId: this.selectedVehicleId,

      branchId: this.authService.getBranchId(),
    };

    this.parcelService.outForDelivery(payload).subscribe({
      next: () => {
        this.successMessage = 'Parcels moved Out For Delivery';

        this.errorMessage = '';

        this.selectedParcelIds = [];

        this.closeVehiclePopup();

        this.loadParcels();
      },

      error: () => {
        this.successMessage = '';

        this.errorMessage = 'Failed to update parcels';
      },
    });
  }
}
