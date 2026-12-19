import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Startpunkt des Programms: stellt alle Fragen nacheinander
 * und zählt die richtigen Antworten.
 */
public class Main {

    public static void main(String[] args) {
        Quiz quiz = createQuiz();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Wie viele Spieler nehmen teil? ");
        int playerCount = scanner.nextInt();
        scanner.nextLine();

        ArrayList<String> players = new ArrayList<>();

        for (int i = 0; i < playerCount; i++) {
            System.out.print("Name von Spieler " + (i + 1) + ": ");
            String name = scanner.nextLine();
            players.add(name);
        }

        System.out.println("=== " + quiz.getTitle() + " ===");
        System.out.println("Es gibt " + quiz.getQuestionCount() + " Fragen.");

        HashMap<String, Integer> scores = new HashMap<>();

        for (String player : players) {

            System.out.println();
            System.out.println("=== Spieler: " + player + " ===");

            int points = 0;
            int number = 1;

        for (Question question : quiz.getQuestions()) {
            System.out.println();
            System.out.println("Frage " + number + ": " + question.getText());

            List<String> answers = question.getAnswers();
            for (int i = 0; i < answers.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + answers.get(i));
            }

            System.out.print("Antwort (Nummer eingeben): ");
            int input = scanner.nextInt();

            // Die Nummern beginnen bei 1, die Positionen in der Liste bei 0.
            if (question.isCorrect(input - 1)) {
                System.out.println("Richtig!");
                points++;
            } else {
                System.out.println("Leider falsch. Richtig ist: " + question.getCorrectAnswerText());
            }
            number++;
        }

        System.out.println();
            int percentage = points * 100 / quiz.getQuestionCount();

            System.out.println("Ergebnis: " + points + " von "
                    + quiz.getQuestionCount() + " Punkten (" + percentage + " %)");
            scores.put(player, points);
        }

        scanner.close();
        System.out.println();
        System.out.println("=== Rangliste ===");

        scores.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .forEach(entry ->
                        System.out.println(entry.getKey() + ": " + entry.getValue() + " Punkte")
                );
    }

    /**
     * Erstellt das Quiz mit allen Fragen.
     */
    private static Quiz createQuiz() {
        Quiz quiz = new Quiz("Quizmaster: Git-Grundlagen");

        quiz.addQuestion(new Question(
                "Welcher Befehl zeigt, welche Dateien geändert wurden?",
                List.of("git log", "git status", "git push"),
                1));

        quiz.addQuestion(new Question(
                "Was ist ein Branch in Git?",
                List.of("Ein Ordner mit einer Kopie aller Dateien",
                        "Ein beweglicher Zeiger auf einen Commit",
                        "Eine Sicherungskopie auf GitHub"),
                1));

        quiz.addQuestion(new Question(
                "Welcher Befehl schickt lokale Commits zu GitHub?",
                List.of("git pull", "git fetch", "git push"),
                2));

        quiz.addQuestion(new Question(
                "Wo liegt ein Fork?",
                List.of("Auf dem eigenen Rechner",
                        "Im eigenen Account auf GitHub",
                        "Im Original-Repository"),
                1));

        quiz.addQuestion(new Question(
                "Welche Datei wird bei GitHub hinterlegt?",
                List.of("id_ed25519", "id_ed25519.pub", "known_hosts"),
                1));

        return quiz;
    }
}
