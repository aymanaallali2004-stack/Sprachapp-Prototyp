export interface StreakModel {
  id: number;
  userId: number;
  currentStreak: number;
  longestStreak: number;
  lastActiveDate: string | null;
}
