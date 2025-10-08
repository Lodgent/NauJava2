package org.example;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

public class HttpRequestProcessor {



    public static void main(String[] args) {
        try {
            // Создаем HTTP клиент
            HttpClient client = HttpClient.newHttpClient();

            // Формируем запрос
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/anything"))
                    .build();

            // Получаем ответ
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Проверяем статус
            if (response.statusCode() == 200) {
                ObjectMapper mapper = new ObjectMapper();

                Map<String, Object> data = mapper.readValue(response.body(), Map.class);

                Map<String, String> headers = (Map<String, String>) data.get("headers");

                System.out.println("Accept: " + headers.get("Accept"));
            } else {
                System.err.println("Ошибка: " + response.statusCode());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
