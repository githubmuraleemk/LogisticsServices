import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import {
  TransportService,
  Vehicle,
  Driver,
} from '../../../core/services/transport.service';

@Component({
  selector: 'app-vehicle-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './vehicle-list.component.html',
  styleUrls: ['./vehicle-list.component.css'],
})
export class VehicleListComponent implements OnInit {
  vehicles: Vehicle[] = [];
  filtered: Vehicle[] = [];
  drivers: Driver[] = [];

  loading = false;

  search = {
    vehicleNumber: '',
    vehicleType: '',
    status: '',
  };

  form: Vehicle = this.emptyVehicle();

  showModal = false;
  editMode = false;

  constructor(private service: TransportService) {}

  ngOnInit() {
    this.loadVehicles();
    this.loadDrivers(); // 🔥 important for dropdown
  }

  emptyVehicle(): Vehicle {
    return {
      vehicleNumber: '',
      vehicleType: '',
      capacity: 0,
      status: 'ACTIVE',
      driverId: undefined,
    };
  }

  /* =========================
     LOAD DATA
  ========================= */
  loadVehicles() {
    this.loading = true;
    this.service.getAllVehicles().subscribe({
      next: (res) => {
        this.vehicles = res || [];
        this.filtered = [...this.vehicles];
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  loadDrivers() {
    this.service.getAll().subscribe({
      next: (res) => (this.drivers = res || []),
    });
  }

  /* =========================
     FILTER
  ========================= */
  applyFilter() {
    this.filtered = this.vehicles.filter(
      (v) =>
        (!this.search.vehicleNumber ||
          v.vehicleNumber
            ?.toLowerCase()
            .includes(this.search.vehicleNumber.toLowerCase())) &&
        (!this.search.vehicleType ||
          v.vehicleType
            ?.toLowerCase()
            .includes(this.search.vehicleType.toLowerCase())) &&
        (!this.search.status || v.status === this.search.status),
    );
  }

  /* =========================
     ADD / EDIT
  ========================= */
  openAdd() {
    this.form = this.emptyVehicle();
    this.editMode = false;
    this.showModal = true;
  }

  openEdit(vehicle: Vehicle) {
    this.form = { ...vehicle };
    this.editMode = true;
    this.showModal = true;
  }

  save() {
    if (this.editMode && this.form.vehicleId) {
      this.service
        .updateVehicle(this.form.vehicleId, this.form)
        .subscribe(() => this.afterSave());
    } else {
      this.service.createVehicle(this.form).subscribe(() => this.afterSave());
    }
  }

  afterSave() {
    this.closeModal();
    this.loadVehicles();
  }

  delete(id: number) {
    if (confirm('Delete this vehicle?')) {
      this.service.deleteVehicle(id).subscribe(() => this.loadVehicles());
    }
  }

  closeModal() {
    this.showModal = false;
  }

  reset() {
    this.form = this.emptyVehicle();
  }

  /* =========================
     HELPER (Driver Name)
  ========================= */
  getDriverName(driverId?: number): string {
    if (!driverId) return '-';
    const d = this.drivers.find((x) => x.driverId === driverId);
    return d ? d.name : '-';
  }
}
