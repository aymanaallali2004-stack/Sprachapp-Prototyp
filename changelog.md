# Version 1.0.15

### Neue Featues:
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