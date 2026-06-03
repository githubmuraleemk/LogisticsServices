import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { AuthService, Role } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user-list.component.html',
  styleUrls: ['./user-list.component.css'],
})
export class UserListComponent implements OnInit {
  // =========================
  // 📋 DATA
  // =========================
  users: any[] = [];
  filtered: any[] = [];

  roles: Role[] = [];

  regions: any[] = [];
  branches: any[] = [];
  filteredBranches: any[] = [];

  loading = false;

  // =========================
  // 🔍 SEARCH
  // =========================
  search = {
    userId: '',
    username: '',
    status: '',
  };

  // =========================
  // 📝 FORM MODES
  // =========================
  viewMode = false;
  editMode = false;
  addMode = false;

  // =========================
  // 👤 SELECTED USER
  // =========================
  selected: any = {};

  originalUser: any = {};

  constructor(
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  // =========================
  // 🚀 INIT
  // =========================
  ngOnInit(): void {
    this.loadUsers();
    this.loadRoles();
    this.loadRegions();
    this.loadBranches();
  }

  // =========================
  // 📥 LOAD USERS
  // =========================
  loadUsers(): void {
    this.loading = true;

    this.authService.getAllUsers().subscribe({
      next: (res) => {
        this.users = res;
        this.filtered = res;
        this.loading = false;
      },
      error: (err) => {
        console.error('Error loading users', err);
        this.loading = false;
      },
    });
  }

  // =========================
  // 📥 LOAD ROLES
  // =========================
  loadRoles(): void {
    this.authService.getAllRoles().subscribe({
      next: (res) => {
        this.roles = res;
      },
      error: (err) => {
        console.error('Error loading roles', err);
      },
    });
  }

  loadRegions(): void {
    this.masterService.getRegions().subscribe({
      next: (res) => {
        this.regions = res;
      },
      error: (err) => {
        console.error('Error loading regions', err);
      },
    });
  }

  loadBranches(): void {
    this.masterService.getAllBranches().subscribe({
      next: (res) => {
        this.branches = res;
      },
      error: (err) => {
        console.error('Error loading branches', err);
      },
    });
  }

  onRegionChange(): void {
    if (!this.selected.regionalId) {
      this.filteredBranches = [];
      this.selected.branchId = '';
      return;
    }

    this.filteredBranches = this.branches.filter(
      (b) =>
        b.regionalId == this.selected.regionalId ||
        b.regionId == this.selected.regionalId,
    );

    this.selected.branchId = '';
  }

  // =========================
  // 🔍 FILTER
  // =========================
  applyFilter(): void {
    this.filtered = this.users.filter(
      (u) =>
        (!this.search.userId ||
          u.userId?.toString().includes(this.search.userId)) &&
        (!this.search.username ||
          u.username
            ?.toLowerCase()
            .includes(this.search.username.toLowerCase())) &&
        (!this.search.status || u.status === this.search.status),
    );
  }

  // =========================
  // 👁 VIEW USER
  // =========================
  /*
  view(user: any): void {
    this.selected = { ...user };

    this.viewMode = true;
    this.editMode = false;
    this.addMode = false;
  }
    */

  view(user: any): void {
    this.selected = { ...user };

    this.filteredBranches = this.branches.filter(
      (b) =>
        b.regionalId == this.selected.regionalId ||
        b.regionId == this.selected.regionalId,
    );

    this.viewMode = true;
    this.editMode = false;
    this.addMode = false;
  }

  // =========================
  // ✏ EDIT USER
  // =========================
  /*
  edit(user: any): void {
    this.selected = { ...user };

    // backup for reset
    this.originalUser = JSON.parse(JSON.stringify(user));

    this.editMode = true;
    this.viewMode = false;
    this.addMode = false;
  }
    */

  edit(user: any): void {
    this.selected = { ...user };

    this.originalUser = JSON.parse(JSON.stringify(user));

    this.filteredBranches = this.branches.filter(
      (b) =>
        b.regionalId == this.selected.regionalId ||
        b.regionId == this.selected.regionalId,
    );

    this.editMode = true;
    this.viewMode = false;
    this.addMode = false;
  }

  // =========================
  // ➕ ADD USER
  // =========================
  /*
  openAdd(): void {
    this.selected = {
      username: '',
      password: '',
      status: 'ACTIVE',
      regionalId: '',
      branchId: '',
      role: null,
    };

    this.addMode = true;
    this.editMode = false;
    this.viewMode = false;
  }
    */

  openAdd(): void {
    this.selected = {
      username: '',
      password: '',
      status: 'ACTIVE',
      regionalId: '',
      branchId: '',
      role: null,
    };

    this.filteredBranches = [];

    this.addMode = true;
    this.editMode = false;
    this.viewMode = false;
  }

  // =========================
  // 💾 SAVE USER
  // =========================
  save(): void {
    if (!this.selected.role?.roleId) {
      alert('Please select role');
      return;
    }

    // Password mandatory only during ADD
    if (this.addMode && !this.selected.password) {
      alert('Password is required');
      return;
    }

    // =========================
    // ➕ CREATE
    // =========================
    if (this.addMode) {
      const payload = {
        username: this.selected.username,
        password: this.selected.password,
        status: this.selected.status,
        regionalId: this.selected.regionalId,
        branchId: this.selected.branchId,
        role: {
          roleId: this.selected.role.roleId,
        },
      };

      this.authService.createUser(payload).subscribe({
        next: () => {
          alert('User created successfully');
          this.reload();
        },
        error: (err) => {
          console.error(err);
          alert('Failed to create user');
        },
      });

      return;
    }

    // =========================
    // ✏ UPDATE
    // =========================
    const updatePayload = {
      userId: this.selected.userId,
      username: this.selected.username,
      status: this.selected.status,
      regionalId: this.selected.regionalId,
      branchId: this.selected.branchId,
      role: {
        roleId: this.selected.role.roleId,
      },
    };

    this.authService
      .updateUser(
        this.selected.userId,
        updatePayload,
        this.selected.role.roleId,
      )
      .subscribe({
        next: () => {
          alert('User updated successfully');
          this.reload();
        },
        error: (err) => {
          console.error(err);
          alert('Failed to update user');
        },
      });
  }

  // =========================
  // 🔄 RESET
  // =========================
  reset(): void {
    if (this.addMode) {
      this.openAdd();
      return;
    }

    this.selected = JSON.parse(JSON.stringify(this.originalUser));
  }

  // =========================
  // ❌ DELETE
  // =========================
  delete(userId: number): void {
    const confirmed = confirm('Are you sure you want to delete this user?');

    if (!confirmed) {
      return;
    }

    this.authService.deleteUser(userId).subscribe({
      next: () => {
        alert('User deleted successfully');
        this.reload();
      },
      error: (err) => {
        console.error(err);
        alert('Failed to delete user');
      },
    });
  }

  // =========================
  // 🔄 RELOAD
  // =========================
  reload(): void {
    this.close();
    this.loadUsers();
  }

  // =========================
  // ❌ CLOSE
  // =========================
  close(): void {
    this.viewMode = false;
    this.editMode = false;
    this.addMode = false;

    this.selected = {};
    this.originalUser = {};
  }

  // =========================
  // 🚫 CANCEL
  // =========================
  cancel(): void {
    this.close();
  }

  getRegionName(id: number): string {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || '-';
  }
  getBranchName(id: number): string {
    return this.branches.find((b) => b.branchId === id)?.branchName || '-';
  }
}
