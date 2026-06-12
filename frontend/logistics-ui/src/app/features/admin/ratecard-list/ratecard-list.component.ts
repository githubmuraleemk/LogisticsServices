import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService, RateCard } from '../../../core/services/master.service';

@Component({
  selector: 'app-ratecard-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './ratecard-list.component.html',
  styleUrls: ['./ratecard-list.component.css'],
})
export class RatecardListComponent implements OnInit {
  articles: any[] = [];
  slabs: any[] = [];
  //zones: any[] = [];
  regions: any[] = [];

  getArticleName(id: number) {
    return this.articles.find((a) => a.articleId === id)?.articleName || id;
  }

  rateCards: RateCard[] = [];
  filtered: RateCard[] = [];

  loading = false;
  editMode = false;

  selected: RateCard = {} as RateCard;

  /*
  search = {
    articleId: '',
    fromZone: '',
    toZone: '',
  };
  */

  search = {
    articleId: '',
    fromRegion: '',
    toRegion: '',
  };

  constructor(private service: MasterService) {}

  ngOnInit() {
    this.load();
    this.service.getAllArticles().subscribe((res) => (this.articles = res));
    this.service.getAllWeightSlabs().subscribe((res) => (this.slabs = res));
    //this.service.getZones().subscribe(res => this.zones = res);
    /*
    this.service.getZones().subscribe((res) => {
      this.zones = res;
    });
    */
    this.service.getRegions().subscribe((res) => {
      this.regions = res;
    });
  }

  /*
  getZoneName(id: number) {
    return this.zones.find((z) => z.zoneId === id)?.zoneName || id;
  }
    */

  getRegionName(id: number) {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || id;
  }

  getSlabLabel(id: number) {
    const slab = this.slabs.find((s) => s.slabId === id);
    return slab ? `${slab.minWeight} - ${slab.maxWeight} kg` : id;
  }

  load() {
    this.loading = true;
    this.service.getAllRateCards().subscribe({
      next: (res) => {
        this.rateCards = res;
        this.filtered = res;
        this.loading = false;
      },
      error: () => (this.loading = false),
    });
  }

  /*
  applyFilter() {
    this.filtered = this.rateCards.filter(
      (r) =>
        (!this.search.articleId ||
          r.articleId?.toString().includes(this.search.articleId)) &&
        (!this.search.fromZone ||
          r.fromZoneId?.toString().includes(this.search.fromZone)) &&
        (!this.search.toZone ||
          r.toZoneId?.toString().includes(this.search.toZone)),
    );
  }
    */

  applyFilter() {
    this.filtered = this.rateCards.filter(
      (r) =>
        (!this.search.articleId ||
          r.articleId?.toString().includes(this.search.articleId)) &&
        (!this.search.fromRegion ||
          r.fromRegionalId?.toString().includes(this.search.fromRegion)) &&
        (!this.search.toRegion ||
          r.toRegionalId?.toString().includes(this.search.toRegion)),
    );
  }

  addNew() {
    this.selected = {
      articleId: 0,
      //fromZoneId: 0,
      //toZoneId: 0,
      fromRegionalId: 0,
      toRegionalId: 0,
      slabId: 0,
      basePrice: 0,
      perKgPrice: 0,
      effectiveFrom: '',
      effectiveTo: '',
      status: 'ACTIVE',
    };
    this.editMode = true;
  }

  originalRateCard: RateCard = {} as RateCard;
  /*
  edit(data: RateCard) {
    this.selected = { ...data };
    this.editMode = true;
  }
    */

  edit(rate: RateCard) {
    this.selected = { ...rate };
    this.originalRateCard = { ...rate }; // store original
    this.editMode = true;
  }

  closeModal() {
    this.editMode = false;
  }

  save() {
    if (!this.selected.fromRegionalId) {
      alert('From Region is required');
      return;
    }

    if (!this.selected.toRegionalId) {
      alert('To Region is required');
      return;
    }

    if (this.selected.fromRegionalId === this.selected.toRegionalId) {
      alert('From Region and To Region cannot be same');
      return;
    }
    if (!this.selected.articleId) {
      alert('Article is required');
      return;
    }

    if (this.selected.rateId) {
      this.service
        .updateRateCard(this.selected.rateId, this.selected)
        .subscribe(() => {
          alert('Updated');
          this.closeModal();
          this.load();
        });
    } else {
      this.service.createRateCard(this.selected).subscribe(() => {
        alert('Created');
        this.closeModal();
        this.load();
      });
    }
  }

  delete(data: RateCard) {
    if (!confirm('Delete this record?')) return;

    this.service.deleteRateCard(data.rateId!).subscribe(() => {
      alert('Deleted');
      this.load();
    });
  }

  reset() {
    this.selected = { ...this.originalRateCard };
  }
}
