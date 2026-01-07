import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Satzbau } from './satzbau';

describe('Satzbau', () => {
  let component: Satzbau;
  let fixture: ComponentFixture<Satzbau>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Satzbau]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Satzbau);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
