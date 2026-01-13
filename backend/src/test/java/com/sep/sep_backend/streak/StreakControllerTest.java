package com.sep.sep_backend.streak;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = StreakController.class, excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = com.sep.sep_backend.user.AuthTokenFilter.class))
@AutoConfigureMockMvc(addFilters = false) // Disable security filters
class StreakControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StreakService streakService;

    @Test
    void testGetStreak() throws Exception {
        Long userId = 1L;
        Streak streak = new Streak(userId, 5, 10, LocalDate.now());
        given(streakService.getStreakForUser(userId)).willReturn(streak);

        mockMvc.perform(get("/api/streaks/{userId}", userId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentStreak").value(5))
                .andExpect(jsonPath("$.longestStreak").value(10));
    }

    @Test
    void testRegisterDaily() throws Exception {
        Long userId = 1L;
        Streak streak = new Streak(userId, 6, 10, LocalDate.now());
        given(streakService.registerDailyActivity(userId)).willReturn(streak);

        mockMvc.perform(post("/api/streaks/{userId}/daily", userId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currentStreak").value(6));
    }
}
