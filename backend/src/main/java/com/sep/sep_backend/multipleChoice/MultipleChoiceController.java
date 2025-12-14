package com.sep.sep_backend.multipleChoice;

import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:8080")
@RequestMapping("/api/multiple-choice/exercises")

public class MultipleChoiceController {

    private final MultipleChoiceService multipleChoiceService;

    public MultipleChoiceController(MultipleChoiceService multipleChoiceService) {
        this.multipleChoiceService = multipleChoiceService;
    }

    @PostMapping("/check")
    public MultipleChoiceResultDTO checkAnswer(@RequestBody CheckMultipleChoiceDTO request) {
        List<String> result = new ArrayList<>();
        boolean correct = multipleChoiceService.checkAnswer(request.getCorrectAnswer(),
                request.getIndex(),
                request.getClicked(),
                result,
                request.getDifficulty());
        return new MultipleChoiceResultDTO(correct, result.get(request.getIndex()));
    }

    @GetMapping("/vocabularies")
    public List<Vocabulary> loadVocabularies(String correctAnswer, String difficulty) {
        return multipleChoiceService.loadVocabularies(correctAnswer, difficulty);
    }

    @GetMapping("/randomVocabulary")
    public Vocabulary getRandomVocabulary(@RequestParam String difficulty) {
        Vocabulary voc = multipleChoiceService.loadRandomVocabulary(difficulty);
        if(voc==null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return voc;
    }

}
