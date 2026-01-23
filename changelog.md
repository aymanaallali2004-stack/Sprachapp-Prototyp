# Version 1.0.2

### Neue Features:
* Addition vollständiger Lektionen
    * Addition eines Aufgabenservices & -hosts, der bei aufruf einer Lektion alle Aufgaben inklusive einer Progress Bar, sowie Vor- und Zurück Buttons darstellt
    * _Anfängerkurs_: Hier werden nur Single Choice Fragen gestellt
    * _Fortgeschrittener Kurs_: Hier müssen alle Aufgabentypen bearbeitet werden
    * _Testkurse_: Hier können alle Aufgabentypen für sich getestet werden 
* Addition von XP & Leveln
    * Beim beantworten von Fragen, sowie bei Abschluss einer Lektion erhält der Nutzer Experience Points, mit denen er Level aufsteigen kann - einsehbar im Profil
* Addition einer Rangliste
    * Unter dem Tab 'Rangliste' werden alle Nutzer durch die Anzahl der XP und Level in einer globalen Rangliste gerankt
* Addition von Aufgabentypen
    * Single Choice: Hier muss ein Wort übersetzt werden, eine richtige Übersetzung muss angeklickt werden
    * Dialogbasiertes lernen: Innerhalb eines 'Chatfensters' muss richtig auf eine Textnachricht geantwortet werden
    * Freitext Aufgabe: Es gilt, das zu übersetzende Wort aufzuschreiben, bei 3-maligem falsch beantworten gibt es eine Hilfe
* Addition einer Vokabel-einsehen Seite
    * Sowohl auf der Startseite als auch im Profil können nun alle Aufgaben, die korrekt in den Lektionen beantwortet wurden, eingesehen werden
* Addition von wechselnder Zielsprache
    * Nutzer können fortan mit einem schnellen Klick die Zielsprache ändern, die sie lernen wollen

### Improvements:
* Verbesserte Lektionsauswahl Seite
    * Diese erstahlt nun im neuen Look und erlaubt alle Kurse die zur Auswahl stehen auf einen Blick zu sehen und zu filtern
* Einführung von Docker Compose up
    * Anstatt das Back- und Frontent seperat starten zu müssen, reicht heute ein `docker compose up --build` bei der ersten initialisation und fortan nur `docker compose up` um alles zu starten
* Vereinheitlichung der Sprache
    * Während vorher die Website ein Mix aus deutsch und englisch war, so ist sie jetzt komplett auf deutsch übersetzt
* Navbar ist vollständig Responsive
    * Sollte die breite des Bildschirms zu klein sein um die Navbar anzeigen zu können, so erscheint fortan ein ">" Symbol neben dem   Lingua Icon, welcher beim anklicken ein Dropdown Menu aller Funktionen öffnet
* Accountinformationen können vollständig auf der Profilseite angepasst werden  
    * Falls ein Nutzername z.B. vergeben sein sollte wird dies dem Nutzer direkt angezeigt
* Erneuerung der Multiple Choice Klasse
    * Diese wurde visuell komplett neu aufgesetzt um sich stilistisch den anderen Aufgabentypen anzupassen
* Erstellung von Dummy Accounts bei jedem Start
    * Damit Funktionen wie die Rangliste vernünftig getestet werden können, werden nun bei jedem Start weitere Accounts erstellt
* "Absolvierte Lektionen" anzeige & Progress bar auf der Startseite funktionieren

### Minor Fixes
* Logout Button auf der Profilseite funktioniert
* Navbar an vorhandene Features angepasst & umbenennung von 'Lernen' auf 'Startseite'
* Lingua ist auf der Startseite nicht mehr klickbar, da dies nur zur Startseite verleitet
* Beim nutzen der Streak werden jetzt auch die Achievements blau pulsierend angezeigt 
* Kurse auf der Homepage sind jetzt anklickbar
    
# Version 1.0.15

### Neue Features:
* Addition des Satzbau Aufgabentyps
    * Nutzer müssen aus Satzteilen einen vollständigen Satz bilden
* Addition einer Lektionsauswahl Seite
    * Nutzer können hier alle zur Verfügung stehenden Kurse anklicken
* Addition von Streaks
    * Nutzer die sich jeden Tag einloggen können auf der Homepage mit dem Klick eines Buttons ihre Anwesenheit bestätigen, die Streak zeigt die aktuelle Streak, sowie die höhste bisher erreichte angezeigt
    * Für jeden Tag an dem sich eingeloggt wurde, gibt es Erfahrungspunkte
* Addition von Achievements 
    * Nutzer schalten für gewisse Leistungen (z.B. 7 Tage Streak, 10 Wörter gelernt) Achievements frei, welche auf der Homepage sowie im Profil einsehbar sind
* Addition Profilbild
    * Nutzer können nun ein eigenes Profilbild hinzufügen, welches ebenfalls in ihrem Profil gespeichert wird

### Improvements:
* Datenbank für Vokabeln & Kurse
    * Addition von Serviceklassen, DTOs usw. um Vokabeln und Kurse speichern und abrufen zu können
* Login Tokens
    * Um auf die Website zugreifen zu können müssen Nutzer sich anmelden, da sie dadurch erst einen Login Token zu erhalten - dieser ist für 30 Minuten gültig
* Implementation von Snackbar Messages
    * Nutzer werden nun bei Änderungen nicht mehr durch Warnings über Zusandsänderungen informiert, sondern durch kleine, kompakte, farblich passende Snackbars
    * Einsehbar bei:
        * Einer erfolgreichen Registrierung
        * "Save Changes" im Profil Menü
        * Beim Klicken auf "Continue Learning" im Home Menu
        * Beim Überprüfen der Lösung beim Satzbau
* Profil: Addition einer eigenen Karte für das einsehen von Vokabeln   
    * Um die Nutzerfreundlichkeit zu verbessern wurde der "Vobakel einsehen" Button vergrößert


# Version 1.0.1

### Neue Features:
* Addition von Login Page
    * Login via Username & Password
* Addition von Register Page
    * Registrierung durch Vor- und Nachname & Passwort (min. 8 Zeichen)
* Addition von Main Menu
    * Die Homepage zeigt Lernfortschitt (Nur Mock Daten - Frontend fertig) 
    * Schnellzugriff auf alle Features der Website durch Navbar
* Addition einer Profilseite
    * Persönliche Daten können eingesehen und bearbeitet werden (Nur Mock Daten - Frontend fertig)
    * Gelernte Vokabeln können ausgegeben werden 
    * Achievements & Level Progress wird angezeigt (Nur Mock Daten - Frontend fertig)
* Addition Multiple-Choice Aufgaben
    * Progress Bar zeigt Fortschritt in der Lektion
    * Multiple-Choice-Aufgaben (Nur Mock Daten - Frontend fertig) 