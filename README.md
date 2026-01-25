# Lingua

Lingua ist eine Sprachlernapp, bei der Nutzer durch verschiedenste Lektionen mit unterschiedlichsten Aufgabentypen mit gamification Elementen dazu angeregt werden, so viele Lektionen wie möglich abzuschließen.

## Erste Initialisierung

Wenn das Projekt das aller erste mal augerufen wird, muss vor dem Starten das Frontend und Backend initialisiert werden. 

Hierfür muss dieser Befehl im Terminal ausgeführt werden: 

```docker compose up --build```

Dies kann einige Augenblicke in anspruch nehmen, dies ist aber nur beim start notwendig.

## Projekt starten

Wenn der erste build angeschlossen ist, so sollte man fortan mit 

```docker compose up``` und  ```docker compose down```

das Projekt jederzeit starten und beenden können.

## Technologien
- Styling: Tailwind CSS
- Backend: Springboot

## Beschreibung

Linguas zeichnet sich durch 2 Aspekte aus: Dem Lernen einer Sprache und der Gamification.

Beim lernen einer Sprache durchläuft ein User mehrere Lektionen, alle unterschiedlich im Schwierigkeitsgrad der Aufgaben. Aufgabentypem umfassen simples Single & Multiple Choice, aber auch Freitext, Lückentext und Drag-and-Drop Aufgaben sowie dialogbasiertes lernen. 
Alle Wörter die innerhalb dieser Lektionen genernt werden können direkt in einer Vokabel-Tabelle nachgeschlagen werden, um diese nochmals zu vertiefen.

Um Spaß und Ansporn erhöhen, erhält ein Nutzer nach jeder abgeschlossen Aufgabe & Lektion eine Anzahl an Experience Points (XP). Mit diesen kann er level aufsteigen, wobei dieser sich in einer Rangliste gegen alle anderen Nutzer vergleichen kann. 
Auch eine 'Daily Streak' kann beim Einloggen täglich abgehakt werden, um ein tägliches nutzen anzuregen.
Aktive Nutzer können ebenfalls Erfolge freischalten, die sie zum einen auf ihrer Startseite, als auch auch in ihrem Profil sehen können. 

Nutzer schreiben sich ein, indem sie ihren Vor- & Nachnamen angeben, ein einzigartigen Nutzernamen hinterlegen und ein Passwort festlegen. Mit diesem Username wird der Nutzer auf der Startseite und in der Rangliste angezeigt.

Falls Accountinformationen angepasst werden sollen, ist dies stehts unter dem Reiter 'Profil' möglich.

## Tests

Um im Backend funktionalitäten zu gewährleisten sind hier vermerkt verschiedene Tests. Bei weiterem Interesse sollte dem Link innerhalb des jeweiligen Namens gefolgt werden.

* [VisitedCourseServiceTest.java](https://git.uni-due.de/sep-winter-2025/team-t14/-/wikis/Testmethoden#visitedcourseservicetestjava)
    * Der Test prüft automatisch, ob dein Code das tut, was er soll, ohne dass eine echte Datenbank benötigt wird
* [AchievementServiceTest.java](https://git.uni-due.de/sep-winter-2025/team-t14/-/wikis/Testmethoden#achievementservicetestjava)
    * Überprüft, ob Achievements korrekt freigeschaltet und XP richtig vergeben werden. Sie verwendet Mocks, um Datenbankzugriffe zu simulieren.
* [StreakControllerTest.java](https://git.uni-due.de/sep-winter-2025/team-t14/-/wikis/Testmethoden#streakcontrollertestjava)
    * Die Klasse StreakControllerTest führt Integrationstests für den StreakController durch. Sie nutzt MockMvc, um HTTP-Anfragen zu simulieren, ohne den gesamten Server zu starten
* [StreakServiceTest.java](https://git.uni-due.de/sep-winter-2025/team-t14/-/wikis/Testmethoden#streakservicetestjava)
    * Überprüft Streaks auf funktionsfähigkeit