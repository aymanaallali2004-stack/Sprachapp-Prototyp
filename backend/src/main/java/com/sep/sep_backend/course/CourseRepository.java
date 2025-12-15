package com.sep.sep_backend.course;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository  extends JpaRepository<Course,Long> {

    //Nimmt ein String entgegen, um zu überprüfen, ob ein Kurs anhand des Kursnamen existiert.
    boolean existsByCourseName(String courseName);
    Course findByCourseName(String courseName);
}
