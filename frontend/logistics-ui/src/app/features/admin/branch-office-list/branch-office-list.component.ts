import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {
  OfficeService,
  BranchOffice,
} from '../../../core/services/office.service';

@Component({
  selector: 'app-branch-office-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './branch-office-list.component.html',
  styleUrls: ['./branch-office-list.component.css'],
})
export class BranchOfficeListComponent implements OnInit {
  branches: BranchOffice[] = [];
  filteredBranches: BranchOffice[] = [];

  loading = false;
  editMode = false;
  addMode = false;

  newBranch: BranchOffice = {} as BranchOffice;

  selectedBranch: BranchOffice = {} as BranchOffice;
  regions: any[] = [];

  search = {
    code: '',
    name: '',
    city: '',
  };

  constructor(private service: OfficeService) {}

  ngOnInit() {
    this.loadRegions();
    //this.loadBranches();
  }

  loadRegions() {
    this.service.getAllRegions().subscribe({
      next: (res) => {
        this.regions = res;
        this.loadBranches();
      },
    });
  }

  /*
  loadBranches() {
    this.loading = true;

    this.service.getAllBranches().subscribe({
      
      next: (res) => {
        this.branches = res;
        this.filteredBranches = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }
    */

  loadBranches() {
    this.loading = true;

    this.service.getAllBranches().subscribe({
      next: (res) => {
        this.branches = res;
        this.filteredBranches = res;
        this.loading = false;
      },

      error: () => {
        this.loading = false;
      },
    });
  }

  getRegionName(regionId: number): string {
    const region = this.regions.find((r) => r.regionalId === regionId);

    return region?.regionalName || '';
  }

  applyFilter() {
    this.filteredBranches = this.branches.filter(
      (b) =>
        (!this.search.code ||
          b.branchCode
            ?.toLowerCase()
            .includes(this.search.code.toLowerCase())) &&
        (!this.search.name ||
          b.branchName
            ?.toLowerCase()
            .includes(this.search.name.toLowerCase())) &&
        (!this.search.city ||
          b.city?.toLowerCase().includes(this.search.city.toLowerCase())),
    );
  }

  edit(branch: BranchOffice) {
    this.selectedBranch = { ...branch };
    this.editMode = true;
  }

  cancel() {
    this.editMode = false;
    this.selectedBranch = {} as BranchOffice;
  }

  reset() {
    this.edit(this.selectedBranch);
  }

  update() {
    if (!confirm('Update this branch?')) return;

    this.service
      .updateBranch(this.selectedBranch.branchId!, this.selectedBranch)
      .subscribe(() => {
        alert('Updated successfully');
        this.editMode = false;
        this.loadBranches();
      });
  }

  delete(branch: BranchOffice) {
    if (!confirm('Delete this branch?')) return;

    this.service.deleteBranch(branch.branchId!).subscribe(() => {
      alert('Deleted successfully');
      this.loadBranches();
    });
  }

  deleteFromEdit() {
    this.delete(this.selectedBranch);
    this.cancel();
  }

  addBranchOffice() {
    this.editMode = false;
    this.addMode = true;

    this.newBranch = {
      regionalId: undefined,
      branchCode: '',
      branchName: '',
      city: '',
      postalCode: '',
      phone: '',
      address: '',
      status: 'ACTIVE',
    } as unknown as BranchOffice;
  }
  cancelAdd() {
    this.addMode = false;
  }
  resetAdd() {
    this.addBranchOffice();
  }
  saveBranch() {
    if (!confirm('Save this branch office?')) {
      return;
    }

    this.service.createBranch(this.newBranch).subscribe({
      next: () => {
        alert('Branch Office created successfully');
        this.addMode = false;
        this.loadBranches();
      },
      error: (err) => {
        console.error(err);
        alert('Failed to create branch office');
      },
    });
  }
}
