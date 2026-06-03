import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import {
  TransportService,
  Driver,
} from '../../../core/services/transport.service';

@Component({
  selector: 'app-driver-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './driver-list.component.html',
  styleUrls: ['./driver-list.component.css'],
})
export class DriverListComponent implements OnInit {
  drivers: Driver[] = [];
  filtered: Driver[] = [];

  loading = false;

  // 🔍 Search model
  search = {
    name: '',
    mobile: '',
    status: '',
  };

  // 🧾 Form model
  form: Driver = this.emptyDriver();

  showModal = false;
  editMode = false;

  constructor(private service: TransportService) {}

  ngOnInit() {
    this.loadDrivers();
  }

  emptyDriver(): Driver {
    return {
      name: '',
      mobile: '',
      licenseNumber: '',
      address: '',
      status: 'ACTIVE',
    };
  }

  /* =========================
     LOAD DATA
  ========================= */
  loadDrivers() {
    this.loading = true;
    this.service.getAll().subscribe({
      next: (res) => {
        this.drivers = res || [];
        this.filtered = [...this.drivers];
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  /* =========================
     FILTER
  ========================= */
  applyFilter() {
    this.filtered = this.drivers.filter(
      (d) =>
        (!this.search.name ||
          d.name?.toLowerCase().includes(this.search.name.toLowerCase())) &&
        (!this.search.mobile || d.mobile?.includes(this.search.mobile)) &&
        (!this.search.status || d.status === this.search.status),
    );
  }

  /* =========================
     ADD / EDIT
  ========================= */
  openAdd() {
    this.form = this.emptyDriver();
    this.editMode = false;
    this.showModal = true;
  }

  openEdit(driver: Driver) {
    this.form = { ...driver };
    this.editMode = true;
    this.showModal = true;
  }

  save() {
    if (this.editMode && this.form.driverId) {
      this.service.update(this.form.driverId, this.form).subscribe(() => {
        this.afterSave();
      });
    } else {
      this.service.create(this.form).subscribe(() => {
        this.afterSave();
      });
    }
  }

  afterSave() {
    this.closeModal();
    this.loadDrivers();
  }

  delete(id: number) {
    if (confirm('Delete this driver?')) {
      this.service.delete(id).subscribe(() => this.loadDrivers());
    }
  }

  closeModal() {
    this.showModal = false;
  }

  reset() {
    this.form = this.emptyDriver();
  }
}
