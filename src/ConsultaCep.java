import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static java.net.http.HttpClient.newHttpClient;


public class ConsultaCep {

    public Endereco buscaeEndereco(String cep) {


        URI endereco = URI.create("https://viacep.com.br/ws/" + cep + "/json");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();


        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());
            Endereco endereco1 = new Gson().fromJson(response.body(), Endereco.class);

            if (endereco1.localidade() == null) {
                throw new RuntimeException("CEP não encontrado");
            }
            return endereco1;
        } catch (IOException | InterruptedException | JsonSyntaxException e) {
            throw new RuntimeException("Não foi possível obter o endereço a partir desse CEP.");

        }
    }
}
