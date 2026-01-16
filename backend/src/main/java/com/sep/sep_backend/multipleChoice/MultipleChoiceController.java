package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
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

    public MultipleChoiceController(MultipleChoiceService multipleChoiceService) {
        this.multipleChoiceService = multipleChoiceService;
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
                request.getCorrectAnswer(), request.getIndex(), request.getClicked(), request.getOptions(),
                request.getLanguage());
    }

    @GetMapping("/vocabularies")
    public List<VocabularyDTO> loadVocabularies(@RequestParam String correctAnswer, @RequestParam String difficulty,
            @RequestParam(defaultValue = "English") String language) {
        List<Vocabulary> vocs = multipleChoiceService.loadVocabularies(correctAnswer, difficulty, language);
        List<VocabularyDTO> dtoList = vocs.stream()
                .map(VocabularyDTO::new)
                .toList();
        return dtoList;
    }

    @GetMapping("/randomVocabulary")
    public VocabularyDTO getRandomVocabulary(@RequestParam String difficulty) {
        Vocabulary voc = multipleChoiceService.loadRandomVocabulary(difficulty);
        if (voc == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        VocabularyDTO vocDTO = new VocabularyDTO(voc);
        return vocDTO;
    }

}
