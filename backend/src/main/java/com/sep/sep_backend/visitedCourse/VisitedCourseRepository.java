package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VisitedCourseRepository extends JpaRepository<VisitedCourse,Long> {

    Optional<VisitedCourse> findByUser_IdAndCourse_CourseId(Long userId, Long courseCourseId);

    List<VisitedCourse> findAllByUser_IdAndCompletedTrue(Long userId);

    Long user(User user);
}
