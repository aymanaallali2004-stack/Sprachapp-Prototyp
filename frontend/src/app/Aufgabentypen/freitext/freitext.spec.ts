import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Freitext } from './freitext';

describe('Freitext', () => {
  let component: Freitext;
  let fixture: ComponentFixture<Freitext>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Freitext]
    })
    .compileComponents();

    fixture = TestBed.createComponent(Freitext);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
