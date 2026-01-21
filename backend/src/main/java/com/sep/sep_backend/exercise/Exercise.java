package com.sep.sep_backend.exercise;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sep.sep_backend.course.Course;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/**
 * Eine Klasse, in der wir unsere Übungen mappen können, die sich vom Typen her unterscheiden können.
 */
@Entity
@Getter
@Setter
public class Exercise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exerciseID;

    private String type;

    @JdbcTypeCode(SqlTypes.JSON)
    private ExerciseContentDTO exerciseContentDTO;

    @ManyToOne(fetch =FetchType.LAZY, optional = false)
    @JsonIgnore
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @PrePersist // Diese Annotation ist dafür da, dass die Methode @syncType vor dem INSERT-Befehl(SQL) aufgerufen wird.
    @PreUpdate  // Diese Annotation ist dafür da, dass die Methode @syncType vor jedem UPDATE-Befehl(SQL) aufgerufen wird.
    // Die Methode unter mir ist dafür da, dass der type der Klasse synchron mit dem Typen aus dem JSONB-Objekt ist.
    // Dafür wird einfach eine die Referenz von this.type auf die von exerciseContentDTO aktualisiert.
    private void syncType() {
        if(exerciseContentDTO != null) {
            this.type = exerciseContentDTO.getType();
        }
        else {
            throw new RuntimeException("Aufgabentyp existiert nicht!");
        }
    }
    public Exercise() {}
}
