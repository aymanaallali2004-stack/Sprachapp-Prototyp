import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Lektionsauswahl } from './lektionsauswahl';

describe('Lektionsauswahl', () => {
  let component: Lektionsauswahl;
  let fixture: ComponentFixture<Lektionsauswahl>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Lektionsauswahl]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Lektionsauswahl);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
