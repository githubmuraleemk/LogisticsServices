import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ShiftParcelsComponent } from './shift-parcels.component';

describe('ShiftParcelsComponent', () => {
  let component: ShiftParcelsComponent;
  let fixture: ComponentFixture<ShiftParcelsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShiftParcelsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ShiftParcelsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
