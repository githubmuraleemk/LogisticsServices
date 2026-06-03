import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BookedParcelsComponent } from './booked-parcels.component';

describe('BookedParcelsComponent', () => {
  let component: BookedParcelsComponent;
  let fixture: ComponentFixture<BookedParcelsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [BookedParcelsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(BookedParcelsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
