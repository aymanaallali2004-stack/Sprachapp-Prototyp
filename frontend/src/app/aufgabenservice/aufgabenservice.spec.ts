import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AufgabenService } from './aufgabenservice';

describe('Aufgabenservice', () => {
  let component: AufgabenService;
  let fixture: ComponentFixture<AufgabenService>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AufgabenService]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AufgabenService);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
