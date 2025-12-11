/**
 * Represents the streak model for a user.
 * Tracks current and longest streaks.
 */
export interface StreakModel {
  id: number;
  userId: number;
  currentStreak: number;
  longestStreak: number;
  lastActiveDate: string | null;
}
