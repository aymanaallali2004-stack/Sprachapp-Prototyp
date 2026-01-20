import { TestBed, fakeAsync, tick } from '@angular/core/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { BeginnerCourseService } from './beginner-course.service';

describe('BeginnerCourseService', () => {
  let service: BeginnerCourseService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [RouterTestingModule],
      providers: [BeginnerCourseService]
    });

    service = TestBed.inject(BeginnerCourseService);
  });

 // Grundzustand

  it('should be created', () => {
    expect(service).toBeTruthy();
  });

  it('has correct initial state', () => {
    expect(service.index()).toBe(0);
    expect(service.currentTask()).toEqual((service as any).daten.tasks[0]);
    expect(service.completed()).toBeFalse();
    expect(service.maxIndex).toBe(0);
  });

  // Testen von next()

  it('next() increases index and updates currentTask', () => {
    service.next();

    expect(service.index()).toBe(1);
    expect(service.currentTask()).toEqual((service as any).daten.tasks[1]);
  });

  it('next() updates maxIndex only when moving forward', () => {
    service.next(); // 1
    service.next(); // 2
    service.back(); // 1
    service.next(); // 2

    expect(service.maxIndex).toBe(2);
  });

  // Testen von back()

  it('back() decreases index', () => {
    service.next();
    service.back();

    expect(service.index()).toBe(0);
    expect(service.currentTask()).toEqual((service as any).daten.tasks[0]);
  });

  it('back() does not go below 0', () => {
    service.back();
    expect(service.index()).toBe(0);
  });

  // completed testen

  it('sets completed=true after last task', fakeAsync(() => {
    const taskCount = (service as any).daten.tasks.length;

    for (let i = 0; i < taskCount; i++) {
      service.next();
    }

    expect(service.completed()).toBeTrue();
  }));

  it('resets state after completion timeout', fakeAsync(() => {
    const taskCount = (service as any).daten.tasks.length;

    for (let i = 0; i < taskCount; i++) {
      service.next();
    }

    tick(4000);

    expect(service.index()).toBe(0);
    expect(service.completed()).toBeFalse();
    expect(service.currentTask()).toEqual((service as any).daten.tasks[0]);
  }));

  // Reset testen

  it('reset() resets index & currentTask', () => {
    service.next();
    service.reset();

    expect(service.index()).toBe(0);
    expect(service.currentTask()).toEqual((service as any).daten.tasks[0]);
  });
});
