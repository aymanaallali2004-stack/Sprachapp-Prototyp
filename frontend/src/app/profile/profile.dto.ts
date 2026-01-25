export interface ProfileDto {
  id?: number;
  firstName: string;
  lastName: string;
  username: string;
  bio: string;
  level: number;
  currentXp: number;
  levelXp: number;
  totalXp: number;
  learnedWords: number;
}

export interface VisitedCourseDto {
  courseId: number;
  courseName: string;
  completed: boolean;
}

export interface SwitchCourseRequest {
  fromCourseId: number;
  toCourseId: number;
  confirmed: boolean;
}

export interface CourseDto {
  courseId: number;
  courseName: string;
}

export interface AddCourseRequest {
  courseId: number;
}
