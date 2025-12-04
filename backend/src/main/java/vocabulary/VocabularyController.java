package vocabulary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VocabularyController {

    private final VocabularyRepository vocabularyRepo;

    @Autowired
    public VocabularyController(VocabularyRepository vocabularyRepo){
        this.vocabularyRepo=vocabularyRepo;
    }

}
