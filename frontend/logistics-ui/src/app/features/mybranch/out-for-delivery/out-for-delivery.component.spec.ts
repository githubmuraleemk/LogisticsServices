import { ComponentFixture, TestBed } from '@angular/core/testing';

import { OutForDeliveryComponent } from './out-for-delivery.component';

describe('OutForDeliveryComponent', () => {
  let component: OutForDeliveryComponent;
  let fixture: ComponentFixture<OutForDeliveryComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [OutForDeliveryComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(OutForDeliveryComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
