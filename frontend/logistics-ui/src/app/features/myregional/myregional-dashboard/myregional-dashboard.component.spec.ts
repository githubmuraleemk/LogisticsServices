import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MyregionalDashboardComponent } from './myregional-dashboard.component';

describe('MyregionalDashboardComponent', () => {
  let component: MyregionalDashboardComponent;
  let fixture: ComponentFixture<MyregionalDashboardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MyregionalDashboardComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MyregionalDashboardComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
