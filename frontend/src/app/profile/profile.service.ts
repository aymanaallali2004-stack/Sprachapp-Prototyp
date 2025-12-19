import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProfileDto } from './profile.dto';

@Injectable({ providedIn: 'root' })
export class ProfileService {
  private baseUrl = 'http://localhost:8080/api/profile';

  constructor(private http: HttpClient) { }

  getProfile(userId?: number): Observable<ProfileDto> {
    // Backend ignoriert die ID aktuell und nimmt den Token-User, aber wir lassen den Parameter zu.
    return this.http.get<ProfileDto>(this.baseUrl);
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
}
