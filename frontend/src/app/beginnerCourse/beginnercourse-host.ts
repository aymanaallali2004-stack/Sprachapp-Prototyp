import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BeginnerCourseService } from './beginner-course.service';
import { SingleChoice } from '../Aufgabentypen/single-choice/single-choice';
import { Satzbau } from '../Aufgabentypen/satzbau/satzbau';
import { Freitext } from '../Aufgabentypen/freitext/freitext';
import {MultipleChoice} from '../Aufgabentypen/multiple-choice/multiple-choice';

@Component({
  selector: 'app-aufgaben-host',
  standalone: true,
  imports: [CommonModule, SingleChoice, Satzbau, Freitext, MultipleChoice],
  templateUrl: './beginnercourse-host.html'
})
export class BeginnerCourseHost implements OnInit {
  constructor(public service: BeginnerCourseService) {}
  snackbarVisible = false;
  userID = 1;
  courseID = 1;

  ngOnInit(): void {
    this.service.loadTasks();
  }
  // Wenn korrekt, Service aufrufen
  onCorrect() {
    this.service.next();
    this.snackbarVisible = true;
    setTimeout(() => {
      this.snackbarVisible = false;
    }, 2000); // disappear after 2 sec
  }

  onBackwards(){
    this.service.back();
  }

  onForwards(){
    const nextIndex = this.service.index() +1;
    if (nextIndex <= this.service.maxIndex){
      this.service.next();
    }
  }

  // Progess für Progress Bar
  calculateProgress(): number {
    return this.service.calculateProgress();
  }

  calculateMax(): number {
    return this.service.calculateMax();
  }
}

