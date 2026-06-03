import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import {
  TransportService,
  Vehicle,
} from '../../../core/services/transport.service';
import { AuthService } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-shift-destination',
  imports: [CommonModule, FormsModule],
  templateUrl: './shift-destination.component.html',
  styleUrls: ['./shift-destination.component.css'],
})
export class ShiftDestinationComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];

  vehicles: Vehicle[] = [];

  regions: any[] = [];
  branches: any[] = [];
  selectedParcelIds: number[] = [];
  selectedTrackingNumbers: string[] = [];

  // Filters
  trackingNumber = '';
  bookingDate = '';
  destinationRegionId = '';
  destinationBranchId = '';

  // Pagination
  currentPage = 1;
  rowsPerPage: number | 'All' = 5;
  totalPages = 0;
  pages: number[] = [];

  // Popup
  showPopup = false;
  selectedVehicleId!: number;
  selectedDriverId!: number;
  selectedVehicle: any = null;

  constructor(
    private parcelService: ParcelService,
    private transportService: TransportService,
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
    const regionalId = this.authService.getRegionalId();

    this.loadParcels(regionalId);

    this.loadVehicles();

    this.loadRegions();
    this.loadBranches();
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

  loadParcels(regionalId: number): void {
    this.parcelService.getReadyForDestinationParcels(regionalId).subscribe({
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

  loadVehicles(): void {
    this.transportService.getAllVehicles().subscribe({
      next: (data: Vehicle[]) => {
        this.vehicles = data;
      },

      error: (err) => {
        console.error(err);
      },
    });
  }

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const matchesTracking =
        !this.trackingNumber ||
        parcel.trackingNumber
          .toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      /*
          const matchesRegion =
        !this.destinationRegionId ||
        parcel.destinationRegionId
          ?.toString()
          .includes(this.destinationRegionId);

      const matchesBranch =
        !this.destinationBranchId ||
        parcel.destinationBranchId
          ?.toString()
          .includes(this.destinationBranchId);
          */

      const regionName = this.getRegionName(parcel.destinationRegionId);

      const matchesRegion =
        !this.destinationRegionId ||
        regionName
          .toLowerCase()
          .includes(this.destinationRegionId.toLowerCase());

      const branchName = this.getBranchName(parcel.destinationBranchId);

      const matchesBranch =
        !this.destinationBranchId ||
        branchName
          .toLowerCase()
          .includes(this.destinationBranchId.toLowerCase());

      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const matchesDate =
        !this.bookingDate || formattedDate === this.bookingDate;

      return matchesTracking && matchesRegion && matchesBranch && matchesDate;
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

  toggleParcel(parcel: Parcel, event: any): void {
    const checked = event.target.checked;

    if (checked) {
      this.selectedParcelIds.push(parcel.parcelId);

      this.selectedTrackingNumbers.push(parcel.trackingNumber);
    } else {
      this.selectedParcelIds = this.selectedParcelIds.filter(
        (id) => id !== parcel.parcelId,
      );

      this.selectedTrackingNumbers = this.selectedTrackingNumbers.filter(
        (tn) => tn !== parcel.trackingNumber,
      );
    }
  }

  toggleMarkAll(event: any): void {
    const checked = event.target.checked;

    if (checked) {
      this.selectedParcelIds = this.paginatedParcels.map((p) => p.parcelId);

      this.selectedTrackingNumbers = this.paginatedParcels.map(
        (p) => p.trackingNumber,
      );
    } else {
      this.selectedParcelIds = [];

      this.selectedTrackingNumbers = [];
    }
  }

  /*
  openPopup(): void {
    if (this.selectedTrackingNumbers.length === 0) {
      alert('Select at least one parcel');

      return;
    }

    this.showPopup = true;
  }

  closePopup(): void {
    this.showPopup = false;
  }

  onVehicleChange(): void {
    const selectedVehicle = this.vehicles.find(
      (v) => v.vehicleId == this.selectedVehicleId,
    );

    if (selectedVehicle?.driverId) {
      this.selectedDriverId = selectedVehicle.driverId;
    }
  }
    */

  openPopup(): void {
    if (this.selectedTrackingNumbers.length === 0) {
      alert('Select at least one parcel');
      return;
    }

    this.selectedVehicleId = null as any;
    this.selectedVehicle = null;

    this.showPopup = true;
  }

  closePopup(): void {
    this.showPopup = false;

    this.selectedVehicleId = null as any;
    this.selectedVehicle = null;
  }

  onVehicleChange(): void {
    this.selectedVehicle = this.vehicles.find(
      (v) => v.vehicleId == this.selectedVehicleId,
    );

    if (this.selectedVehicle?.driverId) {
      this.selectedDriverId = this.selectedVehicle.driverId;
    }
  }

  /*
  shiftToDestination(): void {
    const payload = {
      trackingNumbers: this.selectedTrackingNumbers,

      vehicleId: this.selectedVehicleId,

      fromRegionalId: this.authService.getRegionalId(),

      toRegionalId: this.filteredParcels[0]?.destinationRegionId,
    };

    console.log(payload);

    this.parcelService.moveToDestinationBulk(payload).subscribe({
      next: (response) => {
        alert(response);

        this.closePopup();

        const regionalId = this.authService.getRegionalId();

        this.loadParcels(regionalId);

        this.selectedParcelIds = [];
        this.selectedTrackingNumbers = [];
      },

      error: (err) => {
        console.error(err);

        alert('Failed to shift parcels');
      },
    });
  }
    */

  shiftToDestination(): void {
    if (!this.selectedVehicleId) {
      alert('Select vehicle');
      return;
    }

    const payload = {
      trackingNumbers: this.selectedTrackingNumbers,
      vehicleId: this.selectedVehicleId,
      fromRegionalId: this.authService.getRegionalId(),
      toRegionalId: this.filteredParcels[0]?.destinationRegionId,
    };

    console.log(payload);

    this.parcelService.moveToDestinationBulk(payload).subscribe({
      next: (response) => {
        alert(response);

        this.closePopup();

        const regionalId = this.authService.getRegionalId();

        this.loadParcels(regionalId);

        this.selectedParcelIds = [];
        this.selectedTrackingNumbers = [];
      },

      error: (err) => {
        console.error(err);
        alert('Failed to shift parcels');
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
