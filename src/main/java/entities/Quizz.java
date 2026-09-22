package entities;

/**
 *
 * @author Rémi V
 */
public class Quizz implements Identifiable {
    private Integer id;
    private int level;
    private String question;
    private String answer;
    

    @Override
    public Integer getId() {
            return id;    }

    @Override
    public void setId(Integer id) {
        this.id=id;    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
 
        sb.append("Niveau ").append(level);
        sb.append(" : ").append(question);
        sb.append(" / Réponse : ").append(answer);
        return sb.toString();
    }   
}
