package com.sep.sep_backend.vocabulary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface VocabularyRepository extends JpaRepository<Vocabulary, Long> {

    /**
     * Diese Methode schaut, ob eine bestimmte Vokabel anhand der englischen
     * Übersetzung existiert.
     * 
     * @param englishWord String
     * @return boolean
     */
    boolean existsByEnglishWord(String englishWord);

    /**
     * Diese Methode gibt eine Liste an Vokabeln wieder,
     * die Liste wird gefiltert nach der Schwierigkeit einer Vokabel.
     * 
     * @param difficulty String
     * @return List<Vocabulary>
     */
    List<Vocabulary> findVocabularyByDifficulty(String difficulty);

    /**
     * Diese Methode gibt eine zufällige Vokabel zurück, diese Vokabel wird danach
     * gefiltert,
     * ob es ein Satz ist oder nicht und, welchen Schwierigkeitsgrad es hat.
     * 
     * @param difficulty String
     * @param isPhrase   boolean
     * @return Vocabulary
     */
    @Query(value = "SELECT * FROM vocabulary WHERE difficulty = :difficulty AND is_phrase =:isPhrase ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    Vocabulary findRandomByDifficultyAndIsPhrase(@Param("difficulty") String difficulty,
            @Param("isPhrase") boolean isPhrase);

    /**
     * Diese Vokabel gibt ein Vokabel-Objekt zurück anhand des String, dieser
     * String-Parameter ist die englische Übersetzung.
     * 
     * @param word String
     * @return Vocabulary
     */
    Optional<Vocabulary> findByEnglishWord(String word);

    /**
     * Diese Methode sucht eine Vokabel, anhand der Tatsache,
     * ob sie ein Satz ist oder nicht und anhand der Schwierigkeit der Vokabel.
     * 
     * @param diff     String
     * @param siPhrase boolean
     * @return List<Vocabulary>
     */
    List<Vocabulary> findAllVocabularyByDifficultyAndIsPhrase(String diff, boolean siPhrase);
}
