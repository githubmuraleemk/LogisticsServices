import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RegionalArrivedParcelsComponent } from './regional-arrived-parcels.component';

describe('RegionalArrivedParcelsComponent', () => {
  let component: RegionalArrivedParcelsComponent;
  let fixture: ComponentFixture<RegionalArrivedParcelsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RegionalArrivedParcelsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RegionalArrivedParcelsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
