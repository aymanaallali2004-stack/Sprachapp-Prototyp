export interface Achievement {
  id: string; // Enum ID (e.g., VOCAB_10)
  name: string;
  description: string;
  icon: string;
  xpReward: number;
  unlocked: boolean;
}
