import { TestBed } from '@angular/core/testing';

import { Vokabular } from './vokabular';

describe('Vokabular', () => {
  let service: Vokabular;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Vokabular);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
