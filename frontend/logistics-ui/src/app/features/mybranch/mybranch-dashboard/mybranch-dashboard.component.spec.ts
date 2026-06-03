import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MybranchDashboardComponent } from './mybranch-dashboard.component';

describe('MybranchDashboardComponent', () => {
  let component: MybranchDashboardComponent;
  let fixture: ComponentFixture<MybranchDashboardComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MybranchDashboardComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MybranchDashboardComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
