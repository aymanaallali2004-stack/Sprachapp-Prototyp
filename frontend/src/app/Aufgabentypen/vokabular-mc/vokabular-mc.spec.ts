import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VokabularMc } from './vokabular-mc';

describe('VokabularMc', () => {
  let component: VokabularMc;
  let fixture: ComponentFixture<VokabularMc>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VokabularMc]
    })
    .compileComponents();

    fixture = TestBed.createComponent(VokabularMc);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
