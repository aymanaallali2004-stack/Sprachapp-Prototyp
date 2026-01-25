import { inject, Injectable, signal } from '@angular/core';
import { Router } from '@angular/router';
import { computed } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from '../auth/auth.service';

@Injectable({ providedIn: 'root' })
export class AdvancedCourseService {

    private authService = inject(AuthService);
    private apiUrl = 'http://localhost:8080/api/exercises/advancedCourse';

    // Signals für den State
    tasks = signal<any[]>([]);
    index = signal(0);
    completed = signal(false);
    clicked = signal<any[]>([]);
    isCorrect = signal<boolean[]>([]);

    maxIndex = 0;

    // Computed Signal: Aktualisiert sich automatisch, wenn tasks oder index sich ändern
    currentTask = computed(() => {
        const currentTasks = this.tasks();
        return currentTasks.length > 0 ? currentTasks[this.index()] : " ";
    });

    constructor(private http: HttpClient, private router: Router) { }

    // Stellt den Fortschritt eines Nutzers wieder her.
    private restoreGameState() {
        const saved = localStorage.getItem(this.getStorageKey());
        if (!saved) {
            this.resetCompletely();
            return false;
        }

        const data = JSON.parse(saved);

        if (data.tasks && Array.isArray(data.tasks) && data.tasks.length > 0) {
            this.tasks.set(data.tasks);
        }

        this.index.set(data.index ?? 0);
        this.maxIndex = data.maxIndex ?? 0;
        this.completed.set(data.completed ?? false);
        this.clicked.set(data.clicked || []);
        this.isCorrect.set(data.isCorrect ?? []);

        return true;
    }

    // Lädt die Exercises aus dem Backend für Advanced Course
    loadTasks() {
        this.resetCompletely();

        const wasRestored = this.restoreGameState();

        if (!wasRestored || this.tasks().length === 0) {
            this.http.get<any[]>(this.apiUrl).subscribe({
                next: (data) => {
                    const mappedTasks = data.map(task => this.mapExerciseToFrontend(task));
                    this.tasks.set(mappedTasks);
                    this.saveGameState();
                }
            });
        }
    }

    // Mappt Backend DTOs auf Frontend Format
    private mapExerciseToFrontend(task: any): any {
        // Normalize type to match switch cases
        let type = task.type;
        if (type === 'SATZBAU') type = 'Satzbau';
        if (type === 'MC' || type === 'MultipleChoice') type = 'MultipleChoice';
        if (type === 'SC' || type === 'SingleChoice') type = 'SingleChoice';
        if (type === 'FREITEXT') type = 'Freitext';

        const baseTask = {
            exerciseId: task.exerciseId,
            eType: type === 'SingleChoice' ? 'SC' : (type === 'MultipleChoice' ? 'MC' : type)
        };

        switch (type) {
            case 'SingleChoice':
                return {
                    ...baseTask,
                    vocabularyId: task.vocabularyId,
                    question: task.question,
                    answer: task.answer,
                    allSolutions: [task.answer, ...(task.falseAnswers || [])]
                        .sort(() => Math.random() - 0.5)
                };

            case 'MultipleChoice':
                return {
                    ...baseTask,
                    task: task.question,
                    askIfCorrect: 'true',
                    answers: [task.answer],
                    falseAnswers: task.options?.filter((opt: string) => opt !== task.answer) || []
                };

            case 'Freitext':
                return {
                    ...baseTask,
                    vocabularyId: task.vocabularyId,
                    question: task.question,
                    answer: task.answer,
                    hint: task.hint
                };

            case 'Satzbau':
                return {
                    ...baseTask,
                    question: task.question,
                    answer: task.answer
                };

            default:
                return baseTask;
        }
    }

    // Speichert den Fortschritt eines Nutzers.
    saveGameState() {
        const state = {
            tasks: this.tasks(),
            index: this.index(),
            maxIndex: this.maxIndex,
            completed: this.completed(),
            clicked: this.clicked(),
            isCorrect: this.isCorrect()
        };
        localStorage.setItem(this.getStorageKey(), JSON.stringify(state));
    }

    getStorageKey() {
        const userID = this.authService.getUserId();
        return userID ? `advanced_quiz_state_user_${userID}` : 'advanced_quiz_state_guest';
    }

    next() {
        const nextIndex = this.index() + 1;
        const courseID = 2; // Advanced course ID
        const userID = this.authService.getUserId();

        if (nextIndex < this.tasks().length) {
            if (nextIndex > this.maxIndex) { this.maxIndex = nextIndex }
            this.index.set(nextIndex);
            this.updateBackendProgress(nextIndex); // Speichern im Backend
            this.clicked.update(aktuellesArray => {
                const neuesArray = [...aktuellesArray];
                neuesArray[nextIndex] = " ";
                return neuesArray;
            });
        }
        else {
            this.completed.set(true);

            this.setCompleted(userID, courseID, true).subscribe({
                next: () => console.log("Advanced Course abgeschlossen -> completed=true gespeichert"),
                error: (err) => console.error("Fehler beim speichern von completed", err)
            });

            setTimeout(() => {
                this.router.navigate(['/lektionsauswahl']);
                this.reset();
            }, 4000);
        }
        this.saveGameState();
    }

    back() {
        if (this.index() > 0) {
            this.index.set(this.index() - 1);
        }
        this.saveGameState();
    }

    reset() {
        this.index.set(0);
        this.maxIndex = 0;
        this.completed.set(false);
        this.isCorrect.set([]);
        this.clicked.set([]);

        localStorage.removeItem(this.getStorageKey());
    }

    setCompleted(userID: number | null, courseID: number, completed: boolean): Observable<void> {
        return this.http.patch<void>(
            `http://localhost:8080/api/exercises/${userID}/${courseID}/completed`,
            { completed }
        );
    }

    // Speichert den Fortschritt (Index) im Backend
    private updateBackendProgress(index: number) {
        const userID = this.authService.getUserId();
        const courseID = 2; // Advanced Course ID

        if (userID) {
            this.http.patch(`http://localhost:8080/api/exercises/${userID}/${courseID}/progress`, { index })
                .subscribe({
                    error: (err) => console.error('Fehler beim Speichern des Fortschritts:', err)
                });
        }
    }

    // Lädt den Fortschritt aus dem Backend
    private loadBackendProgress() {
        const userID = this.authService.getUserId();
        const courseID = 2; // Advanced Course ID

        if (userID) {
            this.http.get<number>(`http://localhost:8080/api/exercises/${userID}/${courseID}/progress`)
                .subscribe({
                    next: (index) => {
                        if (index > this.index()) {
                            this.index.set(index);
                            if (index > this.maxIndex) {
                                this.maxIndex = index;
                            }
                            this.saveGameState();
                        }
                    },
                    error: (err) => console.error('Fehler beim Laden des Fortschritts:', err)
                });
        }
    }

    calculateProgress(): number {
        const progress = Math.floor((this.index()) / this.tasks().length * 100);
        if (!progress) {
            return 0;
        }
        else
            return progress;
    }

    calculateMax(): number {
        const max = Math.floor((this.maxIndex) / this.tasks().length * 100);
        if (!max) {
            return 0;
        }
        else
            return max;
    }

    updateIsCorrectArray() {
        const arr = [...this.isCorrect()];
        arr[this.index()] = true;
        this.isCorrect.set(arr);
        this.saveGameState();
    }

    logout() {
        this.resetCompletely();
        localStorage.clear();
    }

    resetCompletely() {
        this.tasks.set([]);
        this.index.set(0);
        this.maxIndex = 0;
        this.completed.set(false);
        this.clicked.set([]);
        this.isCorrect.set([]);
    }
}
