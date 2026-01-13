package com.sep.sep_backend.exercise;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.course.CourseRepository;
import com.sep.sep_backend.exercise.ExerciseRepository;
import com.sep.sep_backend.exercise.ExerciseService;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.util.AssertionErrors.assertNotNull;

@SpringBootTest
public class ExerciseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private ExerciseRepository exerciseRepository;

    @InjectMocks
    private ExerciseService exerciseService;

    @Test
    void testLoadOnlySingleChoiceExercises_ReturnsList() {
        // Mock für den Kurs erstellen
        Course mockCourse = new Course();
        mockCourse.setCourseName("Anfängerkurs");

        // Mock für das DTO mit deinen spezifischen Feldern erstellen
        SingleChoiceDTO scDTO = new SingleChoiceDTO();
        scDTO.setQuestion("Was ist 1+1?");
        scDTO.setAnswer("2");
        scDTO.setFalseAnswers(Arrays.asList("1", "3", "4"));

        List<SingleChoiceDTO> mockList = Arrays.asList(scDTO);

        // Verhalten der Repositories definieren
        when(courseRepository.findByCourseName("Anfängerkurs")).thenReturn(mockCourse);
        when(exerciseRepository.findByTypeAndCourse("SingleChoice", mockCourse)).thenReturn(mockList);

        // --- 2. ACT ---
        List<SingleChoiceDTO> result = exerciseService.loadOnlySingleChoiceExercises();

        // --- 3. ASSERT ---
        assertNotNull(result.toString(), "Die Ergebnisliste sollte nicht null sein");
        assertEquals(0, result.size(), "Die Liste sollte genau ein Element enthalten");

        SingleChoiceDTO resultDTO = result.get(0);
        assertEquals("Was ist 1+1?", resultDTO.getQuestion());
        assertEquals("SingleChoice", resultDTO.getType());
        assertEquals(3, resultDTO.getFalseAnswers().size());

        // Verifizieren, dass die Mocks aufgerufen wurden
        verify(courseRepository).findByCourseName("Anfängerkurse");
        verify(exerciseRepository).findByTypeAndCourse("SingleChoice", mockCourse);
    }
}
