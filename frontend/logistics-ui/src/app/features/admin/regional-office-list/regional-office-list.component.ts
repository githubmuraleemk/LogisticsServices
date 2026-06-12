import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { OfficeService } from '../../../core/services/office.service';

@Component({
  selector: 'app-regional-office-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './regional-office-list.component.html',
  styleUrls: ['./regional-office-list.component.css'],
})
export class RegionalOfficeListComponent implements OnInit {
  regions: any[] = [];
  filteredRegions: any[] = [];

  loading = false;

  // 🔁 Toggle
  editMode = false;
  addMode = false;
  selectedRegion: any = {};
  newRegion: any = {};

  search = {
    code: '',
    name: '',
    city: '',
  };

  constructor(private service: OfficeService) {}

  ngOnInit() {
    this.loadRegions();
  }

  loadRegions() {
    this.loading = true;

    this.service.getAllRegions().subscribe({
      next: (res) => {
        this.regions = res;
        this.filteredRegions = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  applyFilter() {
    this.filteredRegions = this.regions.filter(
      (r) =>
        (!this.search.code ||
          r.regionalCode
            ?.toLowerCase()
            .includes(this.search.code.toLowerCase())) &&
        (!this.search.name ||
          r.regionalName
            ?.toLowerCase()
            .includes(this.search.name.toLowerCase())) &&
        (!this.search.city ||
          r.city?.toLowerCase().includes(this.search.city.toLowerCase())),
    );
  }

  // ✏️ Edit
  edit(region: any) {
    this.selectedRegion = { ...region }; // clone
    this.editMode = true;
  }

  cancel() {
    this.editMode = false;
    this.selectedRegion = {};
  }

  // 🔄 Reset
  reset() {
    this.edit(this.selectedRegion);
  }

  // 💾 Update
  update() {
    if (!confirm('Update this record?')) return;

    this.service
      .updateRegion(this.selectedRegion.regionalId, this.selectedRegion)
      .subscribe(() => {
        alert('Updated successfully');
        this.editMode = false;
        this.loadRegions();
      });
  }

  // 🗑 Delete
  delete(region: any) {
    if (!confirm('Delete this record?')) return;

    this.service.deleteRegion(region.regionalId).subscribe(() => {
      alert('Deleted successfully');
      this.loadRegions();
    });
  }

  deleteFromEdit() {
    this.delete(this.selectedRegion);
    this.cancel();
  }

  addRegionalOffice() {
    this.addMode = true;
    this.editMode = false;

    this.newRegion = {
      regionalCode: '',
      regionalName: '',
      city: '',
      state: '',
      postalCode: '',
      phone: '',
      address: '',
      status: 'ACTIVE',
    };
  }

  cancelAdd() {
    this.addMode = false;
  }

  resetAdd() {
    this.addRegionalOffice();
  }

  saveRegion() {
    if (!confirm('Save this regional office?')) {
      return;
    }

    this.service.createRegion(this.newRegion).subscribe({
      next: () => {
        alert('Regional Office created successfully');
        this.addMode = false;
        this.loadRegions();
      },
      error: (err) => {
        console.error(err);
        alert('Failed to create regional office');
      },
    });
  }
}
