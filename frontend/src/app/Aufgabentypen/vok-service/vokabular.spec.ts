import { TestBed } from '@angular/core/testing';

import { VokabularService } from './vokabular';

describe('VokabularService', () => {
  let service: VokabularService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(VokabularService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
