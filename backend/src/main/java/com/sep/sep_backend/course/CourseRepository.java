package com.sep.sep_backend.course;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository  extends JpaRepository<Course,Long> {
    /**
     * Prüft, ob ein Kurs anhand des Kursnamen existiert, gibt ein Wahrheitswert zurück.
     * @param courseName String
     * @return boolean
     */
    boolean existsByCourseName(String courseName);

    /**
     * Sucht den Kurs anhand des Kursnamen.
     * @param courseName vom typ String
     * return Course
     */
    Course findByCourseName(String courseName);
}
