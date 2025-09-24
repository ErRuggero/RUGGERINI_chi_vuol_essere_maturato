import java.util.List;

public class ApiQuestion
{
    public String category;
    public String type;             // "multiple" or "boolean"
    public String difficulty;       // "easy", "medium", "hard"
    public String question;
    public String correct_answer;
    public List<String> incorrect_answers;
}
