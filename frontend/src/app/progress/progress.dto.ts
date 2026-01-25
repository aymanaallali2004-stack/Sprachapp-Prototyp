/**
 * Data Transfer Object representing user progress.
 */
export interface ProgressDto {
  overallPercentage: number;
  lessonsCompleted: number;
  wordsLearned: number;
  currentStreak: number;
  longestStreak: number;
  streak: number;
  xp: number;
  firstName: string;
  lastName: string;
  englishPercentage: number;
  frenchPercentage: number;
}
