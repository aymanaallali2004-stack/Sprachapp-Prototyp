 package com.sep.sep_backend.userVocabulary;

import com.sep.sep_backend.vocabulary.Vocabulary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

 public interface UserVocabularyRepository extends JpaRepository<UserVocabulary, Long> {
     List<UserVocabulary> findByUser_IdAndLearnedTrue(Long userID);

      Optional<UserVocabulary> findByUser_IdAndVocabulary_vocabularyId(Long userID, Long vocabularyID);


     long countByUserIdAndLearned(Long userId, boolean learned);

     List<Vocabulary> findLearnedVocabulariesByUserId(Long userId);
 }
