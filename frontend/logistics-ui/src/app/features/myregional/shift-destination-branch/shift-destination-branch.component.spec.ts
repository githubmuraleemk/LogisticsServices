import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ShiftDestinationBranchComponent } from './shift-destination-branch.component';

describe('ShiftDestinationBranchComponent', () => {
  let component: ShiftDestinationBranchComponent;
  let fixture: ComponentFixture<ShiftDestinationBranchComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ShiftDestinationBranchComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ShiftDestinationBranchComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
