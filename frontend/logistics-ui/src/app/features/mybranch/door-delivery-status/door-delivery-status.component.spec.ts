import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DoorDeliveryStatusComponent } from './door-delivery-status.component';

describe('DoorDeliveryStatusComponent', () => {
  let component: DoorDeliveryStatusComponent;
  let fixture: ComponentFixture<DoorDeliveryStatusComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DoorDeliveryStatusComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DoorDeliveryStatusComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
