# Quizmaster

Ein kleines Quiz für die Konsole: Das Programm stellt Fragen mit mehreren Antwortmöglichkeiten und zählt die richtigen Antworten.

Dieses Repository ist das Semesterprojekt in Konfigurationsmanagement. Es dient dazu, den Umgang mit Git und GitHub zu üben: Fork, Clone, Branches, Commits, Issues und Pull Requests.

## Aufbau

| Datei | Inhalt |
| --- | --- |
| `src/main/java/Main.java` | Startpunkt: erstellt das Quiz, stellt die Fragen, zählt die Punkte |
| `src/main/java/Quiz.java` | Ein Quiz mit Titel und einer Liste von Fragen |
| `src/main/java/Question.java` | Eine Frage mit Antwortmöglichkeiten und der richtigen Antwort |
| `ISSUES.md` | Aufgaben für die Weiterentwicklung |
| `build.gradle` | Build-Konfiguration für Gradle |

## Weiterentwickeln

Die offenen Aufgaben stehen in [ISSUES.md](ISSUES.md).

## Projekt in IntelliJ IDEA öffnen und starten

1. Das Repository von GitHub klonen.
2. Das geklonte Projekt in IntelliJ IDEA öffnen.
3. Warten, bis die Gradle-Synchronisierung abgeschlossen ist.
4. Die Datei `Main.java` öffnen.
5. Die Anwendung über den grünen Run-Button starten.
6. Das Quiz in der Konsole durchspielen.

## Über dieses Projekt

Quizmaster ist ein Java-basiertes Quiz über die Grundlagen von Git.

Das Projekt enthält fünf Multiple-Choice-Fragen zu Themen wie
Branches, Commits, Forks und SSH.

Das Quiz unterstützt mehrere Spieler, die nacheinander dieselben
Fragen beantworten. Am Ende wird eine Rangliste angezeigt,
die nach den erreichten Punkten sortiert ist.
