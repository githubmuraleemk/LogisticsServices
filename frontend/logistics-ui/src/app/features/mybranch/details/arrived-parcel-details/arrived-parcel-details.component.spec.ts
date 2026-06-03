import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ArrivedParcelDetailsComponent } from './arrived-parcel-details.component';

describe('ArrivedParcelDetailsComponent', () => {
  let component: ArrivedParcelDetailsComponent;
  let fixture: ComponentFixture<ArrivedParcelDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ArrivedParcelDetailsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ArrivedParcelDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
