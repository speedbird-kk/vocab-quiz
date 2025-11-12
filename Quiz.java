package vocab_quiz;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Runs a quiz on all Word objects.
 */
public class Quiz {
    private final List<Word> words;
    private final int attempts;
    private final String filePath;
    
    private Quiz(String filePath, int attempts) {
        words = new ArrayList<Word>();
        this.filePath = filePath;
        this.attempts = attempts;
        buildQuiz();
    }

    private List<Word> getWords() {
        return words;
    }

    private int getAttempts() {
        return attempts;
    }

    private String getFilePath() {
        return filePath;
    }

    private void buildQuiz() {
        try (BufferedReader br = Files.newBufferedReader(
            Paths.get(getFilePath()), StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] word = line.split("/");
                words.add(new Word(word[0], word[1]));
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }

    private void checkAnswer(
        Word word, Scanner sc, String answer, String input, int attemptsLeft) {
        if (input.equalsIgnoreCase(answer)) {
            word.setCorrect();
            System.out.println("Correct !\n");
            return;
        } 
        
        if (attemptsLeft <= 1) {
            System.out.println("Answer: " + answer + "\n");
            return;
        }
        
        System.out.println("Try again !\n");
        String nextInput = sc.nextLine();
        checkAnswer(word, sc, answer, nextInput, attemptsLeft - 1);
    }

    private void runQuiz(Scanner sc, boolean askTerm) {
        while (!getWords().stream().allMatch(Word::getIsCorrect)) {
            getWords().forEach(word -> {
                if (!word.getIsCorrect()) {
                    String question = askTerm ? word.getTerm() : word.getDefinition();
                    String answer = askTerm ? word.getDefinition() : word.getTerm();
                    System.out.println(question);
                    String input = sc.nextLine();

                    checkAnswer(word, sc, answer, input, getAttempts());
                }
            });
        }

        sc.close();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Quiz romanianQuiz = new Quiz("romanian.txt", 2);
        Quiz lingalaQuiz = new Quiz("lingala.txt", 2);
        
        // romanianQuiz.runQuiz(sc, false);
        lingalaQuiz.runQuiz(sc, true);
    }
}