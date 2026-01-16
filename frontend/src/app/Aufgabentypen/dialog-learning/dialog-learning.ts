/**
 * Komponente für dialogbasiertes Lernen.
 *
 * Der Nutzer sieht eine Fake-Conversation und wählt an bestimmten Stellen die passende Antwort aus.
 */
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import {
  CheckAnswerResponse,
  DialogLessonDto,
  DialogLessonLevelDto,
  DialogParticipantDto,
  DialogStepDto,
  DialogOptionDto,
  DialogLearningService,
} from './dialog-learning.service';

type StepAnswerState = {
  selectedOptionId: string;
  selectedText: string;
  correct: boolean;
  feedback: string;
  correctText: string;
};

@Component({
  selector: 'app-dialog-learning',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dialog-learning.html',
  styleUrl: './dialog-learning.css',
})
export class DialogLearning implements OnInit {
  levels: DialogLessonLevelDto[] = [];
  selectedLessonId: string | null = null;

  lesson: DialogLessonDto | null = null;

  // Wie viele Schritte bereits im Chat angezeigt werden
  visibleStepsCount = 0;

  // Speichert Antworten pro Choice-Step, damit die Bubble danach angezeigt werden kann
  stepAnswers: Record<string, StepAnswerState> = {};

  // UI-State für aktuelle Auswahl
  optionLocked = false;
  loading = false;
  errorMessage: string | null = null;

  constructor(private dialogService: DialogLearningService) {}

  ngOnInit(): void {
    this.loadLevels();
  }

  // Lädt die Level-Liste und öffnet standardmäßig Level 1
  private loadLevels(): void {
    this.loading = true;
    this.dialogService.getLevels().subscribe({
      next: (levels) => {
        this.levels = [...levels].sort((a, b) => a.levelNumber - b.levelNumber);
        const first = this.levels[0];
        if (first) {
          this.selectLevel(first.id);
        }
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.errorMessage = 'Level konnten nicht geladen werden.';
      },
    });
  }

  // Wird vom Dropdown/Buttons im Template aufgerufen
  selectLevel(lessonId: string): void {
    this.selectedLessonId = lessonId;
    this.loadLesson(lessonId);
  }

  // Lädt die Lektion und setzt den Zustand zurück
  private loadLesson(lessonId: string): void {
    this.loading = true;
    this.errorMessage = null;
    this.lesson = null;
    this.visibleStepsCount = 0;
    this.stepAnswers = {};
    this.optionLocked = false;

    this.dialogService.getLesson(lessonId).subscribe({
      next: (lesson) => {
        this.lesson = lesson;
        // Start: erster Schritt ist sichtbar (falls vorhanden)
        this.visibleStepsCount = Math.min(1, lesson.steps.length);
        this.loading = false;
      },
      error: () => {
        this.loading = false;
        this.errorMessage = 'Dialog konnte nicht geladen werden.';
      },
    });
  }

  // Hilfsfunktion: Teilnehmer anhand der ID finden
  getParticipant(speakerId: string): DialogParticipantDto | null {
    if (!this.lesson) return null;
    return this.lesson.participants.find((p) => p.id === speakerId) ?? null;
  }

  // Hilfsfunktion: bestimmt ob eine Message links oder rechts angezeigt wird
  isLeftSpeaker(speakerId: string): boolean {
    if (!this.lesson || this.lesson.participants.length === 0) return true;
    return this.lesson.participants[0].id === speakerId;
  }

  // Gibt den aktuell „aktiven“ Schritt zurück (der letzte sichtbare)
  getActiveStep(): DialogStepDto | null {
    if (!this.lesson || this.visibleStepsCount === 0) return null;
    return this.lesson.steps[this.visibleStepsCount - 1] ?? null;
  }

  // Ob der Nutzer gerade antworten muss
  isUserTurn(): boolean {
    const step = this.getActiveStep();
    if (!step) return false;
    return step.type === 'CHOICE' && !this.stepAnswers[step.id];
  }

  // Weiter-Button: zeigt den nächsten Schritt an
  next(): void {
    if (!this.lesson) return;

    const active = this.getActiveStep();
    // Wenn der Nutzer dran ist, darf er nicht einfach weiterklicken
    if (active?.type === 'CHOICE' && !this.stepAnswers[active.id]) {
      return;
    }

    this.optionLocked = false;

    const nextCount = this.visibleStepsCount + 1;
    this.visibleStepsCount = Math.min(nextCount, this.lesson.steps.length);
  }

  // Prüft, ob das Level bereits beendet ist
  isFinished(): boolean {
    if (!this.lesson) return false;
    return this.visibleStepsCount >= this.lesson.steps.length;
  }

  // Klick auf eine Antwortoption
  chooseOption(step: DialogStepDto, option: DialogOptionDto): void {
    if (!this.lesson || !this.selectedLessonId) return;
    if (this.optionLocked) return;
    if (step.type !== 'CHOICE') return;

    this.optionLocked = true;

    this.dialogService
      .checkAnswer(this.selectedLessonId, step.id, option.id)
      .subscribe({
        next: (res: CheckAnswerResponse) => {
          this.stepAnswers[step.id] = {
            selectedOptionId: option.id,
            selectedText: option.text,
            correct: res.correct,
            feedback: res.feedback,
            correctText: res.correctOptionText,
          };
        },
        error: () => {
          // Bei Fehler entsperren, damit der Nutzer es erneut versuchen kann
          this.optionLocked = false;
          this.errorMessage = 'Antwort konnte nicht geprüft werden.';
        },
      });
  }

  // Gibt die Antwort-Info (falls schon beantwortet) zurück
  getAnswerState(stepId: string): StepAnswerState | null {
    return this.stepAnswers[stepId] ?? null;
  }

  // Nächstes Level laden (oder wieder von vorne beginnen)
  nextLesson(): void {
    if (!this.selectedLessonId) return;

    const idx = this.levels.findIndex((l) => l.id === this.selectedLessonId);
    const next = this.levels[idx + 1] ?? this.levels[0];
    if (next) {
      this.selectLevel(next.id);
    }
  }
}
