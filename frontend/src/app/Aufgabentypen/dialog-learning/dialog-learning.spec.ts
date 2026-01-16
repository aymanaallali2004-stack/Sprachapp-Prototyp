/**
 * Unit-Test-Stub für DialogLearning.
 *
 * Hier wird nur geprüft, ob die Komponente erstellt werden kann.
 */
import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { DialogLearning } from './dialog-learning';

describe('DialogLearning', () => {
  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DialogLearning],
      providers: [provideHttpClient()],
    }).compileComponents();
  });

  it('should create', () => {
    const fixture = TestBed.createComponent(DialogLearning);
    expect(fixture.componentInstance).toBeTruthy();
  });
});
