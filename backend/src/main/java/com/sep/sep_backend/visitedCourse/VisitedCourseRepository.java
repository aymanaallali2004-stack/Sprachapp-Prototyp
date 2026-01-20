package com.sep.sep_backend.visitedCourse;

import com.sep.sep_backend.course.Course;
import com.sep.sep_backend.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface VisitedCourseRepository extends JpaRepository<VisitedCourse, Long> {
    List<VisitedCourse> findByUser(User user);

    Optional<VisitedCourse> findByUserAndCourse(User user, Course course);
    Optional<VisitedCourse> findByUser_IdAndCourse_CourseId(Long userId, Long courseCourseId);

    boolean existsByUserAndCourse(User user, Course course);

    void deleteByUserAndCourse(User user, Course course);
}
