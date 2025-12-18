import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpClientTestingModule } from '@angular/common/http/testing';

import { StreakComponent } from './streak';
import { StreakService } from './streak.service';

describe('StreakComponent', () => {
  let component: StreakComponent;
  let fixture: ComponentFixture<StreakComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [StreakComponent, HttpClientTestingModule],
      providers: [StreakService] 
    })
    .compileComponents();

    fixture = TestBed.createComponent(StreakComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
