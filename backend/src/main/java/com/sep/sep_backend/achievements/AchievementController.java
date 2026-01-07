package com.sep.sep_backend.achievements;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin(origins = "http://localhost:4200")
public class AchievementController {

    private final AchievementService achievementService;

    public AchievementController(AchievementService achievementService) {
        this.achievementService = achievementService;
    }

    @GetMapping("/{userId}")
    public List<Map<String, Object>> getAchievements(@PathVariable Long userId) {
        List<AchievementType> unlocked = achievementService.getUnlockedAchievements(userId);

        return List.of(AchievementType.values()).stream().map(type -> {
            boolean isUnlocked = unlocked.contains(type);
            Map<String, Object> map = new HashMap<>();
            map.put("id", type.name());
            map.put("name", type.getName());
            map.put("description", type.getDescription());
            map.put("icon", type.getIconName());
            map.put("xpReward", type.getXpReward());
            map.put("unlocked", isUnlocked);
            return map;
        }).collect(Collectors.toList());
    }
}
