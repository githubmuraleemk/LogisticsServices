import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RegionalBookedParcelsComponent } from './regional-booked-parcels.component';

describe('RegionalBookedParcelsComponent', () => {
  let component: RegionalBookedParcelsComponent;
  let fixture: ComponentFixture<RegionalBookedParcelsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RegionalBookedParcelsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RegionalBookedParcelsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
