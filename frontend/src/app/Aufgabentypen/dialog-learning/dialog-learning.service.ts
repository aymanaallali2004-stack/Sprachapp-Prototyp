/**
 * Service für das dialogbasierte Lernen.
 *
 * Der Service spricht das Backend an, damit keine Inhalte/Logik im Frontend hardcodiert werden.
 */
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

// DTOs müssen zu den DTOs im Backend passen
export interface DialogLessonLevelDto {
  id: string;
  levelNumber: number;
  title: string;
  scenario: string;
}

export interface DialogParticipantDto {
  id: string;
  name: string;
  avatarEmoji: string;
}

export interface DialogOptionDto {
  id: string;
  text: string;
}

export type DialogStepType = 'LINE' | 'CHOICE';

export interface DialogStepDto {
  id: string;
  type: DialogStepType;
  speakerId: string;
  text?: string | null;
  options?: DialogOptionDto[];
}

export interface DialogLessonDto {
  id: string;
  levelNumber: number;
  title: string;
  scenario: string;
  participants: DialogParticipantDto[];
  steps: DialogStepDto[];
}

export interface CheckAnswerResponse {
  correct: boolean;
  correctOptionId: string;
  correctOptionText: string;
  feedback: string;
}

@Injectable({
  providedIn: 'root',
})
export class DialogLearningService {
  // Basis-URL fürs Backend
  private readonly baseUrl = 'http://localhost:8080/api/dialog-lessons';

  constructor(private http: HttpClient) {}

  // Lädt alle verfügbaren Level
  getLevels(): Observable<DialogLessonLevelDto[]> {
    return this.http.get<DialogLessonLevelDto[]>(`${this.baseUrl}/levels`);
  }

  // Lädt ein Level inkl. Schritten
  getLesson(lessonId: string): Observable<DialogLessonDto> {
    return this.http.get<DialogLessonDto>(`${this.baseUrl}/${lessonId}`);
  }

  // Prüft eine Antwort für einen bestimmten Schritt
  checkAnswer(
    lessonId: string,
    stepId: string,
    selectedOptionId: string
  ): Observable<CheckAnswerResponse> {
    return this.http.post<CheckAnswerResponse>(
      `${this.baseUrl}/${lessonId}/steps/${stepId}/check`,
      { selectedOptionId }
    );
  }
}
