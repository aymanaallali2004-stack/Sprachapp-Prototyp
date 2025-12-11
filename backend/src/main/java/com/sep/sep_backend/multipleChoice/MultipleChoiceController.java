package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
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

    @GetMapping("/{difficulty}")
    public List<Vocabulary> getVocabularyByDifficulty(@PathVariable String difficulty) {
        if(difficulty == null || difficulty.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Difficulty darf nicht leer sein");
        }
        return multipleChoiceService.loadVocabularies(difficulty);
    }
}
