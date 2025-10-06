package vocab_quiz;

/**
 * Each item of the quiz.
 */
public class Word {
    private String term;
    private String definition;
    private boolean isCorrect;

    /**
     * Constructor initialising term and definition.
     */
    public Word(String term, String definition) {
        this.term = term;
        this.definition = definition;
        this.isCorrect = false;
    }

    public void setCorrect() {
        this.isCorrect = true;
    }

    public String getTerm() {
        return term;
    }

    public String getDefinition() {
        return definition;
    }

    public boolean getIsCorrect() {
        return isCorrect;
    }
}
