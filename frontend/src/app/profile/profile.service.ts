import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProfileDto, VisitedCourseDto, SwitchCourseRequest, CourseDto, AddCourseRequest } from './profile.dto';

@Injectable({ providedIn: 'root' })
export class ProfileService {
  private baseUrl = 'http://localhost:8080/api/profile';

  constructor(private http: HttpClient) { }

  getProfile(userId?: number): Observable<ProfileDto> {
    // Backend ignoriert die ID aktuell und nimmt den Token-User, aber wir lassen den Parameter zu.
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

  getProfileImage(cb: number): Observable<any> { // returning any here to defer typing issues or use HttpResponse<Blob> if imported
    return this.http.get(`${this.baseUrl}/image?cb=${cb}`, { responseType: 'blob', observe: 'response' });
  }

  uploadProfileImage(formData: FormData): Observable<any> {
    return this.http.post(`${this.baseUrl}/image`, formData);
  }

  deleteProfileImage(): Observable<any> {
    return this.http.delete(`${this.baseUrl}/image`);
  }

  addTestXp(): Observable<any> {
    return this.http.post(`${this.baseUrl}/test-xp`, {});
  }

  changeFirstname(firstname: string | undefined) {
    return this.http.post(`${this.baseUrl}/firstname`, firstname);
  }

  changeLastname(lastname: string | undefined) {
    return this.http.post(`${this.baseUrl}/lastname`, lastname);
  }

  changeUsername(userName: string | undefined) {
    return this.http.post(`${this.baseUrl}/username`,userName);
  }

  changeBio(bio: string | undefined) {
    return this.http.post(`${this.baseUrl}/bio`, bio);
  }
}
