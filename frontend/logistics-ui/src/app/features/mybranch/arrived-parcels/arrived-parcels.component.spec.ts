import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ArrivedParcelsComponent } from './arrived-parcels.component';

describe('ArrivedParcelsComponent', () => {
  let component: ArrivedParcelsComponent;
  let fixture: ComponentFixture<ArrivedParcelsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ArrivedParcelsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ArrivedParcelsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
