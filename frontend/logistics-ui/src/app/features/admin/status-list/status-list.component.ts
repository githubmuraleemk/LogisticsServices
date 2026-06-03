import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService, Status } from '../../../core/services/master.service';

@Component({
  selector: 'app-status-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './status-list.component.html',
  styleUrls: ['./status-list.component.css'],
})
export class StatusListComponent implements OnInit {
  statuses: Status[] = [];
  filteredStatuses: Status[] = [];

  loading = false;
  editMode = false;

  selectedStatus: Status = {} as Status;

  search = {
    code: '',
    type: '',
    description: '',
  };

  constructor(private service: MasterService) {}

  ngOnInit() {
    this.loadStatuses();
  }

  loadStatuses() {
    this.loading = true;

    this.service.getAllStatus().subscribe({
      next: (res) => {
        this.statuses = res;
        this.filteredStatuses = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  applyFilter() {
    this.filteredStatuses = this.statuses.filter(
      (s) =>
        (!this.search.code ||
          s.statusCode
            ?.toLowerCase()
            .includes(this.search.code.toLowerCase())) &&
        (!this.search.type ||
          s.statusType
            ?.toLowerCase()
            .includes(this.search.type.toLowerCase())) &&
        (!this.search.description ||
          s.statusDescription
            ?.toLowerCase()
            .includes(this.search.description.toLowerCase())),
    );
  }

  addNew() {
    this.selectedStatus = {
      statusCode: '',
      statusDescription: '',
      statusType: '',
      sequenceOrder: 1,
      active: true,
    };
    this.editMode = true;
  }

  edit(status: Status) {
    this.selectedStatus = { ...status };
    this.editMode = true;
  }

  closeModal() {
    this.editMode = false;
  }

  reset() {
    this.edit(this.selectedStatus);
  }

  save() {
    if (!this.selectedStatus.statusCode?.trim()) {
      alert('Status Code is required');
      return;
    }

    // UPDATE
    if (this.selectedStatus.statusId) {
      if (!confirm('Update this status?')) return;

      this.service
        .updateStatus(this.selectedStatus.statusId, this.selectedStatus)
        .subscribe(() => {
          alert('Updated successfully');
          this.closeModal();
          this.loadStatuses();
        });
    }
    // CREATE
    else {
      this.service.createStatus(this.selectedStatus).subscribe(() => {
        alert('Created successfully');
        this.closeModal();
        this.loadStatuses();
      });
    }
  }

  delete(status: Status) {
    if (!confirm('Delete this status?')) return;

    this.service.deleteStatus(status.statusId!).subscribe(() => {
      alert('Deleted successfully');
      this.loadStatuses();
    });
  }

  deleteFromEdit() {
    this.delete(this.selectedStatus);
    this.closeModal();
  }
}
