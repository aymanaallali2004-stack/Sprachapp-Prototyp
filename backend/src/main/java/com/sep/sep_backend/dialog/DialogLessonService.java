
package com.sep.sep_backend.dialog;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

/**
 * Service für die Logik rund um Dialog-Lektionen.
 *
 * <p>Aktuell werden die Lektionen als In-Memory-Daten bereitgestellt.
 * Das Frontend lädt die Inhalte über REST und muss nichts hardcoden.</p>
 */
@Service
public class DialogLessonService {

    // Map für schnellen Zugriff auf Lektionen
    private final Map<String, DialogLesson> lessons = new LinkedHashMap<>();

    /**
     * Erstellt den Service und befüllt die In-Memory-Lektionen mit Beispieldaten.
     */
    public DialogLessonService() {
        // Dummy-Daten für 10 einfache Englisch-Dialoge
        seedLessons();
    }

    /**
     * Gibt Metadaten für alle Level zurück (ohne Schritte/Lösungen).
     *
     * @return Liste der Level-Metadaten
     */
    public List<DialogLessonLevelDto> getLevels() {
        List<DialogLessonLevelDto> result = new ArrayList<>();
        for (DialogLesson lesson : lessons.values()) {
            result.add(new DialogLessonLevelDto(
                    lesson.getId(),
                    lesson.getLevelNumber(),
                    lesson.getTitle(),
                    lesson.getScenario()
            ));
        }
        return result;
    }

    /**
     * Gibt eine Lektion als DTO zurück (inkl. Teilnehmer und Schritte),
     * aber ohne die korrekte Lösung im Klartext.
     *
     * @param lessonId ID der Lektion
     * @return Lektion als DTO
     * @throws ResponseStatusException 404, wenn die Lektion nicht existiert
     */
    public DialogLessonDto getLessonDto(String lessonId) {
        DialogLesson lesson = requireLesson(lessonId);

        List<DialogParticipantDto> participants = new ArrayList<>();
        for (DialogParticipant p : lesson.getParticipants()) {
            participants.add(new DialogParticipantDto(p.getId(), p.getName(), p.getAvatarEmoji()));
        }

        List<DialogStepDto> steps = new ArrayList<>();
        for (DialogStep step : lesson.getSteps()) {
            if (step.getType() == DialogStepType.LINE) {
                steps.add(DialogStepDto.line(step.getId(), step.getSpeakerId(), step.getText()));
            } else {
                List<DialogOptionDto> optionDtos = new ArrayList<>();
                for (DialogOption opt : step.getOptions()) {
                    optionDtos.add(new DialogOptionDto(opt.getId(), opt.getText()));
                }
                // Wichtig: korrektes Option-Id wird NICHT mitgeliefert
                steps.add(DialogStepDto.choice(step.getId(), step.getSpeakerId(), optionDtos));
            }
        }

        return new DialogLessonDto(
                lesson.getId(),
                lesson.getLevelNumber(),
                lesson.getTitle(),
                lesson.getScenario(),
                participants,
                steps
        );
    }

    /**
     * Prüft die Antwort für einen Choice-Step und liefert Feedback zurück.
     *
     * @param lessonId          ID der Lektion
     * @param stepId            ID des Schritts
     * @param selectedOptionId  ID der ausgewählten Option
     * @return Ergebnis der Prüfung inkl. korrekter Option und Feedback
     */
    public CheckAnswerResponse checkAnswer(String lessonId, String stepId, String selectedOptionId) {
        DialogLesson lesson = requireLesson(lessonId);
        DialogStep step = lesson.findStep(stepId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "step not found"));

        if (step.getType() != DialogStepType.CHOICE) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "step is not a choice");
        }

        DialogOption correct = step.getCorrectOption()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "correct option missing"));

        boolean isCorrect = correct.getId().equals(selectedOptionId);

        String feedback;
        if (isCorrect) {
            feedback = "Nice! That fits the situation.";
        } else {
            feedback = "Not quite. The correct answer is shown below.";
        }

        return new CheckAnswerResponse(
                isCorrect,
                correct.getId(),
                correct.getText(),
                feedback
        );
    }

    /**
     * Holt eine Lektion anhand der ID oder wirft 404.
     *
     * @param lessonId ID der Lektion
     * @return gefundene Lektion
     * @throws ResponseStatusException 404, wenn nicht gefunden
     */
    private DialogLesson requireLesson(String lessonId) {
        DialogLesson lesson = lessons.get(lessonId);
        if (lesson == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "lesson not found");
        }
        return lesson;
    }

    /**
     * Befüllt die In-Memory-Map mit Beispieldaten (10 einfache Level).
     */
    private void seedLessons() {
        // Level 1: Ankunft in New York und Kollege treffen
        lessons.put("easy-01", new DialogLesson(
                "easy-01",
                1,
                "Meeting a colleague in New York",
                "You arrive in New York and meet a colleague in the lobby.",
                List.of(
                        new DialogParticipant("A", "Mia", "🧳"),
                        new DialogParticipant("B", "Chris", "🧑‍💼")
                ),
                List.of(
                        DialogStep.line("s1", "B", "Hi Mia! Welcome to New York!"),
                        DialogStep.line("s2", "A", "Hi Chris! It's great to be here."),
                        DialogStep.choice("s3", "A", List.of(
                                new DialogOption("o1", "Thank you! I'm excited to explore."),
                                new DialogOption("o2", "Goodbye, see you yesterday."),
                                new DialogOption("o3", "I am a table." )
                        ), "o1"),
                        DialogStep.line("s4", "B", "Awesome! Let's grab a coffee and talk about the project.")
                )
        ));

        // Level 2: Kaffee bestellen
        lessons.put("easy-02", new DialogLesson(
                "easy-02",
                2,
                "Ordering coffee",
                "You order a coffee at a small café.",
                List.of(
                        new DialogParticipant("A", "You", "☕"),
                        new DialogParticipant("B", "Barista", "🧑‍🍳")
                ),
                List.of(
                        DialogStep.line("s1", "B", "Good morning! What can I get you?"),
                        DialogStep.choice("s2", "A", List.of(
                                new DialogOption("o1", "A small latte, please."),
                                new DialogOption("o2", "I don't speak water."),
                                new DialogOption("o3", "Yesterday is blue." )
                        ), "o1"),
                        DialogStep.line("s3", "B", "Sure! Would you like it hot or iced?"),
                        DialogStep.line("s4", "A", "Hot, please. Thank you!")
                )
        ));

        // Level 3: Nach dem Weg fragen
        lessons.put("easy-03", new DialogLesson(
                "easy-03",
                3,
                "Asking for directions",
                "You want to find the subway station.",
                List.of(
                        new DialogParticipant("A", "You", "🗺️"),
                        new DialogParticipant("B", "Local", "🙂")
                ),
                List.of(
                        DialogStep.line("s1", "A", "Excuse me, could you help me?"),
                        DialogStep.line("s2", "B", "Of course. What's up?"),
                        DialogStep.choice("s3", "A", List.of(
                                new DialogOption("o1", "Where is the subway station?"),
                                new DialogOption("o2", "Where is the tomorrow sandwich?"),
                                new DialogOption("o3", "Who is the chair station?" )
                        ), "o1"),
                        DialogStep.line("s4", "B", "Go straight and turn left at the big bookstore.")
                )
        ));

        // Level 4: Hotel-Check-in
        lessons.put("easy-04", new DialogLesson(
                "easy-04",
                4,
                "Checking in at a hotel",
                "You check in at the reception.",
                List.of(
                        new DialogParticipant("A", "You", "🏨"),
                        new DialogParticipant("B", "Reception", "🧑‍💻")
                ),
                List.of(
                        DialogStep.line("s1", "B", "Hello! Do you have a reservation?"),
                        DialogStep.choice("s2", "A", List.of(
                                new DialogOption("o1", "Yes, it's under Taylor."),
                                new DialogOption("o2", "No, it's under banana."),
                                new DialogOption("o3", "Yes, it's under table." )
                        ), "o1"),
                        DialogStep.line("s3", "B", "Great. May I see your passport, please?"),
                        DialogStep.line("s4", "A", "Sure, here you go.")
                )
        ));

        // Level 5: Small talk im Büro
        lessons.put("easy-05", new DialogLesson(
                "easy-05",
                5,
                "Small talk at the office",
                "You meet a coworker in the hallway.",
                List.of(
                        new DialogParticipant("A", "Sam", "💼"),
                        new DialogParticipant("B", "You", "😊")
                ),
                List.of(
                        DialogStep.line("s1", "A", "Hey! How was your weekend?"),
                        DialogStep.choice("s2", "B", List.of(
                                new DialogOption("o1", "It was great. I relaxed a lot."),
                                new DialogOption("o2", "It was pencil. I sleep car."),
                                new DialogOption("o3", "Weekend is not human." )
                        ), "o1"),
                        DialogStep.line("s3", "A", "Nice! Did you do anything fun?"),
                        DialogStep.line("s4", "B", "I went for a walk and watched a movie.")
                )
        ));

        // Level 6: Restaurant bestellen
        lessons.put("easy-06", new DialogLesson(
                "easy-06",
                6,
                "Ordering food",
                "You order lunch at a restaurant.",
                List.of(
                        new DialogParticipant("A", "Waiter", "🍽️"),
                        new DialogParticipant("B", "You", "🥗")
                ),
                List.of(
                        DialogStep.line("s1", "A", "Are you ready to order?"),
                        DialogStep.choice("s2", "B", List.of(
                                new DialogOption("o1", "Yes, I'd like the chicken salad."),
                                new DialogOption("o2", "Yes, I'd like the chicken airplane."),
                                new DialogOption("o3", "No, I am the menu." )
                        ), "o1"),
                        DialogStep.line("s3", "A", "Great choice. Anything to drink?"),
                        DialogStep.line("s4", "B", "Just water, please.")
                )
        ));

        // Level 7: Telefonat
        lessons.put("easy-07", new DialogLesson(
                "easy-07",
                7,
                "A short phone call",
                "You call a friend to make plans.",
                List.of(
                        new DialogParticipant("A", "You", "📞"),
                        new DialogParticipant("B", "Nora", "👋")
                ),
                List.of(
                        DialogStep.line("s1", "B", "Hi! What's up?"),
                        DialogStep.choice("s2", "A", List.of(
                                new DialogOption("o1", "Do you want to meet this evening?"),
                                new DialogOption("o2", "Do you want to eat the calendar?"),
                                new DialogOption("o3", "Do you want to run the window?" )
                        ), "o1"),
                        DialogStep.line("s3", "B", "Sure! What time works for you?"),
                        DialogStep.line("s4", "A", "How about 7 pm?")
                )
        ));

        // Level 8: Einkaufen
        lessons.put("easy-08", new DialogLesson(
                "easy-08",
                8,
                "Buying a ticket",
                "You buy a ticket at a kiosk.",
                List.of(
                        new DialogParticipant("A", "Clerk", "🎫"),
                        new DialogParticipant("B", "You", "🚇")
                ),
                List.of(
                        DialogStep.line("s1", "A", "Hello. Where are you going today?"),
                        DialogStep.choice("s2", "B", List.of(
                                new DialogOption("o1", "One ticket to Central Station, please."),
                                new DialogOption("o2", "One potato to Central Station, please."),
                                new DialogOption("o3", "One station to ticket, please." )
                        ), "o1"),
                        DialogStep.line("s3", "A", "That will be $3.50."),
                        DialogStep.line("s4", "B", "Here you go. Thank you!")
                )
        ));

        // Level 9: Im Park
        lessons.put("easy-09", new DialogLesson(
                "easy-09",
                9,
                "Talking in the park",
                "You start a friendly conversation.",
                List.of(
                        new DialogParticipant("A", "You", "🌳"),
                        new DialogParticipant("B", "Jordan", "😄")
                ),
                List.of(
                        DialogStep.line("s1", "B", "Beautiful day, isn't it?"),
                        DialogStep.choice("s2", "A", List.of(
                                new DialogOption("o1", "Yes, it's really nice today."),
                                new DialogOption("o2", "No, it's really book today."),
                                new DialogOption("o3", "Yes, it is yesterday." )
                        ), "o1"),
                        DialogStep.line("s3", "B", "I love coming here to relax."),
                        DialogStep.line("s4", "A", "Me too. It's so peaceful.")
                )
        ));

        // Level 10: Am Flughafen
        lessons.put("easy-10", new DialogLesson(
                "easy-10",
                10,
                "At the airport",
                "You ask for help at the airport.",
                List.of(
                        new DialogParticipant("A", "You", "✈️"),
                        new DialogParticipant("B", "Staff", "🧑‍✈️")
                ),
                List.of(
                        DialogStep.line("s1", "A", "Excuse me, where is Gate 12?"),
                        DialogStep.line("s2", "B", "Gate 12 is upstairs, near the food court."),
                        DialogStep.choice("s3", "A", List.of(
                                new DialogOption("o1", "Thank you very much!"),
                                new DialogOption("o2", "Thank you very chair!"),
                                new DialogOption("o3", "Thank you, I am gate." )
                        ), "o1"),
                        DialogStep.line("s4", "B", "You're welcome. Have a good flight!")
                )
        ));
    }
}
