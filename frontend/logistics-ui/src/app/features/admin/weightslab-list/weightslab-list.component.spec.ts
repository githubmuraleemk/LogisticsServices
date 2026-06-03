import { ComponentFixture, TestBed } from '@angular/core/testing';

import { WeightslabListComponent } from './weightslab-list.component';

describe('WeightslabListComponent', () => {
  let component: WeightslabListComponent;
  let fixture: ComponentFixture<WeightslabListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [WeightslabListComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(WeightslabListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
