import { ComponentFixture, TestBed } from '@angular/core/testing';

import { BookedParcelDetailsComponent } from './booked-parcel-details.component';

describe('BookedParcelDetailsComponent', () => {
  let component: BookedParcelDetailsComponent;
  let fixture: ComponentFixture<BookedParcelDetailsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [BookedParcelDetailsComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(BookedParcelDetailsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
