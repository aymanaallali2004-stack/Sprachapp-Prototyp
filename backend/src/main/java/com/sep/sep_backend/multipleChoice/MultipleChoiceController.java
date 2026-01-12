package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
import com.sep.sep_backend.exercise.ExerciseService;
import com.sep.sep_backend.vocabulary.VocabularyDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/multiple-choice/exercises")

public class MultipleChoiceController {

    private final MultipleChoiceService multipleChoiceService;

    private final ExerciseService exerciseService;

    public MultipleChoiceController(MultipleChoiceService multipleChoiceService, ExerciseService exerciseService) {
        this.multipleChoiceService = multipleChoiceService;
        this.exerciseService = exerciseService;
    }

    @PostMapping("/check")
    public MultipleChoiceResultDTO checkAnswer(@RequestBody CheckMultipleChoiceDTO request) {
        // 1. Debugging: Wir schauen in die Konsole, was ankommt
        System.out.println("DTO erhalten - UserID: " + request.getUserId() + ", VocabID: " + request.getVocabularyId());

        // 2. Sicherheitscheck: Wenn einer der Werte null ist, brechen wir sauber ab
        if (request.getUserId() == null || request.getVocabularyId() == null) {
            System.out.println("Fehler: userId oder vocabularyId fehlt im Request!");
        }
        return multipleChoiceService.checkAnswer(request.getUserId(), request.getVocabularyId(),
                request.getCorrectAnswer(), request.getIndex(), request.getClicked(), request.getOptions());
    }

    @GetMapping("/vocabularies")
    public List<VocabularyDTO> loadVocabularies(String correctAnswer, String difficulty, boolean isPhrase) {
        List<Vocabulary> vocs = exerciseService.loadVocabularies(correctAnswer, difficulty, isPhrase);
        List<VocabularyDTO> dtoList = vocs.stream()
                .map(VocabularyDTO::new)
                .toList();
        return dtoList;
    }

    @GetMapping("/randomVocabulary")
    public VocabularyDTO getRandomVocabulary(@RequestParam String difficulty,@RequestParam boolean isPhrase) {
        Vocabulary voc = exerciseService.loadRandomVocabulary(difficulty, isPhrase);
        if(voc==null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        VocabularyDTO vocDTO = new VocabularyDTO(voc);
        return vocDTO;
    }

}
