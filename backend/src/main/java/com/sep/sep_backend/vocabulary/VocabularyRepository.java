package com.sep.sep_backend.vocabulary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface VocabularyRepository extends JpaRepository<Vocabulary,Long> {
    //Nimmt eine ID entgegen, um eine bestimmte Vokabel zu finden.
    Optional<Vocabulary> findByVocabularyId(long vocabularyId);

    boolean existsByEnglishWord(String englishWord);

    //Nimmt einen String entgegen, um eine Vokabel zu finden, nach ihrer Schwierigkeit.
    List<Vocabulary> findVocabularyByDifficulty(String difficulty);

    //Zählt, wie viele Vokabeln es pro Schwierigkeit gibt.
    int countByDifficulty(String difficulty);

    //Hole eine zufällige Vokabel


    @Query(
            value = "SELECT * FROM vocabulary WHERE difficulty = :difficulty ORDER BY RANDOM() LIMIT 1",
            nativeQuery = true
    )
    Vocabulary findRandomByDifficulty(@Param("difficulty") String difficulty);

    Optional<Vocabulary> findVocabularyByEnglishWord(String englishWord);
}
