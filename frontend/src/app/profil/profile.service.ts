import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProfileDto, VisitedCourseDto, SwitchCourseRequest, CourseDto, AddCourseRequest } from './profile.dto';

@Injectable({ providedIn: 'root' })
export class ProfileService {
  private baseUrl = 'http://localhost:8080/api/profile';

  constructor(private http: HttpClient) { }

  getProfile(): Observable<ProfileDto> {
    return this.http.get<ProfileDto>(this.baseUrl);
  }

  getUserLanguages(): Observable<VisitedCourseDto[]> {
    return this.http.get<VisitedCourseDto[]>(`${this.baseUrl}/languages`);
  }

  switchLanguage(req: SwitchCourseRequest): Observable<VisitedCourseDto[]> {
    return this.http.put<VisitedCourseDto[]>(`${this.baseUrl}/languages/switch`, req);
  }

  addLanguage(req: AddCourseRequest): Observable<VisitedCourseDto[]> {
    return this.http.post<VisitedCourseDto[]>(`${this.baseUrl}/languages`, req);
  }

  getAllCourses(): Observable<CourseDto[]> {
    return this.http.get<CourseDto[]>('http://localhost:8080/courses');
  }
}
