package com.sep.sep_backend.userVocabulary;

import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserVocabularyRepository extends JpaRepository<UserVocabulary, Long> {

        /**
         * Diese Methode sucht heraus,
         * ob ein User einen Eintrag mit einer Vokabel in der UserVocabulary Tabelle
         * hat.
         * 
         * @param userID       Long
         * @param vocabularyID Long
         * @return Optional<UserVocabulary> UserVokabeln
         */
        Optional<UserVocabulary> findByUser_IdAndVocabulary_vocabularyId(Long userID, Long vocabularyID);

        /**
         * Diese Methode gibt die Anzahl an gelernte Vokabeln wieder pro User.
         * 
         * @param userId  Long
         * @param learned Long
         * @return long Anzahl an gelernte Vokabeln
         */
        Optional<UserVocabulary> findByUser_IdAndVocabulary_vocabularyIdAndLanguage(Long userId, Long vocabularyId,
                        String language);

        // Diese Methode zählt die gelernten Vokabeln pro User und gibt die Anzahl auch
        // aus.
        long countByUserIdAndLearned(Long userId, boolean learned);

        long countByUserIdAndLearnedAndLanguage(Long userId, boolean learned, String language);

        /**
         * Diese Methode gibt eine Liste an gelernte Vokabeln wieder für einen
         * bestimmten User.
         * 
         * @param userId Long
         * @return List<Vocabulary>
         */
        @Query("SELECT uv.vocabulary FROM UserVocabulary uv WHERE uv.user.id = :userId AND uv.learned = TRUE ")
        List<Vocabulary> findLearnedVocabulariesByUserId(@Param("userId") Long userId);

        @Query("SELECT uv.vocabulary FROM UserVocabulary uv WHERE uv.user.id = :userId AND uv.language = :language AND uv.learned = TRUE")
        List<Vocabulary> findLearnedVocabulariesByUserIdAndLanguage(@Param("userId") Long userId,
                        @Param("language") String language);

        @Query("SELECT COUNT(uv) FROM UserVocabulary uv JOIN uv.vocabulary v JOIN v.courseVocabularies cv WHERE uv.user.id = :userId AND cv.course.courseId = :courseId AND uv.learned = TRUE")
        long countLearnedByUserIdAndCourseId(@Param("userId") Long userId, @Param("courseId") Long courseId);
}
