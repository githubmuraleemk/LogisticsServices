import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {
  MasterService,
  WeightSlab,
} from '../../../core/services/master.service';

@Component({
  selector: 'app-ratecard-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './weightslab-list.component.html',
  styleUrls: ['./weightslab-list.component.css'],
})
export class WeightslabListComponent implements OnInit {
  slabs: WeightSlab[] = [];
  filtered: WeightSlab[] = [];

  loading = false;
  editMode = false;

  selected: WeightSlab = {} as WeightSlab;

  search = {
    min: '',
    max: '',
  };

  constructor(private service: MasterService) {}

  ngOnInit() {
    this.load();
  }

  load() {
    this.service.getAllWeightSlabs().subscribe((res) => {
      this.slabs = res;
      this.filtered = res;
    });
  }

  applyFilter() {
    this.filtered = this.slabs.filter(
      (s) =>
        (!this.search.min ||
          s.minWeight?.toString().includes(this.search.min)) &&
        (!this.search.max || s.maxWeight?.toString().includes(this.search.max)),
    );
  }

  addNew() {
    this.selected = {
      minWeight: 0,
      maxWeight: 0,
      description: '',
    };
    this.editMode = true;
  }

  edit(s: WeightSlab) {
    this.selected = { ...s };
    this.editMode = true;
  }

  closeModal() {
    this.editMode = false;
  }

  save() {
    if (this.selected.slabId) {
      this.service
        .updateWeightSlab(this.selected.slabId, this.selected)
        .subscribe(() => {
          alert('Updated');
          this.load();
          this.closeModal();
        });
    } else {
      this.service.createWeightSlab(this.selected).subscribe(() => {
        alert('Created');
        this.load();
        this.closeModal();
      });
    }
  }

  delete(s: WeightSlab) {
    if (!confirm('Delete?')) return;

    this.service.deleteWeightSlab(s.slabId!).subscribe(() => {
      alert('Deleted');
      this.load();
    });
  }

  reset() {
    this.edit(this.selected);
  }
}
