import com.google.gson.Gson;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient
{
    // "final" --> questo è un oggetto non modificabile (const)
    private final HttpClient client = HttpClient.newHttpClient();

    public String fetchQuestions(int amount, String type, String difficulty)
    {
        //https://opentdb.com/api.php?amount=10&difficulty=easy&type=multiple
        String url = "https://opentdb.com/api.php?amount=" + amount + "&difficulty=" + difficulty + "&type=" + type;

        // Design pattern builder
        HttpRequest request = HttpRequest.newBuilder()
                .header("Content-Type","application/json")  // Che tipo di contenuto ci deve essere
                .uri(java.net.URI.create(url))                          // A dove dobbiamo inviare la richiesta
                .GET()                                                  // Indica che vogliamo prelevare
                .build();                                               // Costruisce l'oggetto request

        // Fa il fetch della richiesta
        HttpResponse<String> response;

        // Questo è perché non si è certi il risultato arrivi correttamente
        try
        {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }
        catch (IOException | InterruptedException e)
        {
            return "Errore nella richiesta API";
        }

        Gson gson = new Gson();

        ApiResponse apiResponse = gson.fromJson(response.body(), ApiResponse.class);

        // Ora possiamo accedere alle domande come oggetti Java
        for (ApiQuestion question : apiResponse.results)
        {
            System.out.print(question.question);
            System.out.println("\nRisposta corretta: " + question.correct_answer);
        }

        return response.body();
    }
}
