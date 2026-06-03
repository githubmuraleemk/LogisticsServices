import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ShiftDestinationComponent } from './shift-destination.component';

describe('ShiftDestinationComponent', () => {
  let component: ShiftDestinationComponent;
  let fixture: ComponentFixture<ShiftDestinationComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShiftDestinationComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ShiftDestinationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
