package com.sep.sep_backend.vocabulary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface VocabularyRepository extends JpaRepository<Vocabulary, Long> {
    // Nimmt eine ID entgegen, um eine bestimmte Vokabel zu finden.
    Optional<Vocabulary> findByVocabularyId(long vocabularyId);

    boolean existsByEnglishWord(String englishWord);

    // Nimmt einen String entgegen, um eine Vokabel zu finden, nach ihrer
    // Schwierigkeit.
    List<Vocabulary> findVocabularyByDifficulty(String difficulty);

    // Zählt, wie viele Vokabeln es pro Schwierigkeit gibt.
    int countByDifficulty(String difficulty);

    // Hole eine zufällige Vokabel
    @Query(value = "SELECT * FROM vocabulary WHERE difficulty = :difficulty AND is_phrase =:isPhrase ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    Vocabulary findRandomByDifficultyAndIsPhrase(@Param("difficulty") String difficulty,
            @Param("isPhrase") boolean isPhrase);

    // Findet Vokabel, anhand des englischen Strings.
    Optional<Vocabulary> findByEnglishWord(String word);

    // Findet Vokabeln anhand ihrer Schwierigkeit und anhand der tatsache, bo sie
    // ein Satz sind oder nur ein Wort.
    List<Vocabulary> findAllVocabularyByDifficultyAndIsPhrase(String diff, boolean siPhrase);
}
