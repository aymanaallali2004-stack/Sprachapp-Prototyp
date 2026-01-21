package com.sep.sep_backend.exercise;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.sep.sep_backend.exercise.exerciseTypes.FreitextDTO;
import com.sep.sep_backend.exercise.exerciseTypes.MultipleChoiceDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SatzbauDTO;
import com.sep.sep_backend.exercise.exerciseTypes.SingleChoiceDTO;
import lombok.Getter;
import lombok.Setter;

/**
 * Diese Annotation ist dafür da,
 * dass später im JSONB-Objekt in der Datenbank die Datenbank weiß,
 * um welche Klasse es sich handelt.
 */
@JsonTypeInfo(use= JsonTypeInfo.Id.NAME,
              include = JsonTypeInfo.As.PROPERTY,
              property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = MultipleChoiceDTO.class, name = "MultipleChoice"),
        @JsonSubTypes.Type(value = SingleChoiceDTO.class, name = "SingleChoice"),
        @JsonSubTypes.Type(value = FreitextDTO.class, name = "Freitext"),
        @JsonSubTypes.Type(value = SatzbauDTO.class, name = "Satzbau")
// Hier werden weitere Aufgabentypen gemappt,
// also für die Zukunft kann man beliebige KlassenDTO's erstellen für
// Aufgabentypen.
})
@Getter
@Setter
public abstract class ExerciseContentDTO {

    /**
     * Diese Methode ermittelt den Typen eines einzelnen Java-Objekts,
     * in unserem Fall sind es die verschiedenen Aufgabentypen.
     * @return String
     */
    @JsonIgnore
    public abstract String getType();


}
