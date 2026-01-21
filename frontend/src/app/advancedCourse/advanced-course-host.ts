import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AdvancedCourseService } from './advanced-course.service';
import { SingleChoice } from '../Aufgabentypen/single-choice/single-choice';
import { Satzbau } from '../Aufgabentypen/satzbau/satzbau';
import { Freitext } from '../Aufgabentypen/freitext/freitext';
import { MultipleChoice } from '../Aufgabentypen/multiple-choice/multiple-choice';

@Component({
    selector: 'app-advanced-course-host',
    standalone: true,
    imports: [CommonModule, SingleChoice, Satzbau, Freitext, MultipleChoice],
    templateUrl: './advanced-course-host.html'
})
export class AdvancedCourseHost implements OnInit {
    constructor(public service: AdvancedCourseService) { }
    snackbarVisible = false;
    userID = 1;
    courseID = 2; // Advanced course ID

    ngOnInit(): void {
        this.service.loadTasks();
    }

    onCorrect() {
        this.service.next();
        this.snackbarVisible = true;
        setTimeout(() => {
            this.snackbarVisible = false;
        }, 2000);
    }

    onBackwards() {
        this.service.back();
    }

    onForwards() {
        const nextIndex = this.service.index() + 1;
        if (nextIndex <= this.service.maxIndex) {
            this.service.next();
        }
    }

    calculateProgress(): number {
        return this.service.calculateProgress();
    }

    calculateMax(): number {
        return this.service.calculateMax();
    }
}
