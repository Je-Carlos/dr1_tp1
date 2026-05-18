package com.br.infnet.tp2dr1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.annotation.DirtiesContext;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class PassagemControllerTest {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    @LocalServerPort
    private int port;

    @Test
    void listarTodasRetornaTresPassagensIniciais() throws Exception {
        HttpResponse<String> response = request("GET", "/passagens", null);

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"id\":1"));
        assertTrue(response.body().contains("\"id\":2"));
        assertTrue(response.body().contains("\"id\":3"));
    }

    @Test
    void criarPassagemRetornaCreatedEImpedeAssentoRepetido() throws Exception {
        String body = """
                {
                  "passageiro": "Carlos Souza",
                  "assento": 10,
                  "origem": "Sao Paulo",
                  "destino": "Curitiba",
                  "data": "2026-06-15",
                  "status": "Reservada"
                }
                """;

        HttpResponse<String> created = request("POST", "/passagens", body);
        assertEquals(201, created.statusCode());
        assertTrue(created.body().contains("\"id\":4"));
        assertTrue(created.body().contains("\"passageiro\":\"Carlos Souza\""));
        assertTrue(created.body().contains("\"assento\":10"));

        HttpResponse<String> duplicatedSeat = request("POST", "/passagens", body);
        assertEquals(400, duplicatedSeat.statusCode());
    }

    @Test
    void criarPassagemComAssentoNuloRetornaBadRequest() throws Exception {
        String body = """
                {
                  "passageiro": "Carlos Souza",
                  "assento": null,
                  "origem": "Sao Paulo",
                  "destino": "Curitiba",
                  "data": "2026-06-15",
                  "status": "Reservada"
                }
                """;

        HttpResponse<String> response = request("POST", "/passagens", body);

        assertEquals(400, response.statusCode());
    }

    @Test
    void buscarPorIdRetornaPassagemOuNotFound() throws Exception {
        HttpResponse<String> found = request("GET", "/passagens/1", null);
        assertEquals(200, found.statusCode());
        assertTrue(found.body().contains("\"id\":1"));

        HttpResponse<String> missing = request("GET", "/passagens/999", null);
        assertEquals(404, missing.statusCode());
    }

    @Test
    void atualizarPassagemRetornaDadosAtualizadosEValidaErros() throws Exception {
        String body = """
                {
                  "passageiro": "Carlos Souza Atualizado",
                  "assento": 11,
                  "origem": "Sao Paulo",
                  "destino": "Florianopolis",
                  "data": "2026-06-20",
                  "status": "Confirmada"
                }
                """;

        HttpResponse<String> updated = request("PUT", "/passagens/1", body);
        assertEquals(200, updated.statusCode());
        assertTrue(updated.body().contains("\"id\":1"));
        assertTrue(updated.body().contains("\"passageiro\":\"Carlos Souza Atualizado\""));
        assertTrue(updated.body().contains("\"assento\":11"));
        assertTrue(updated.body().contains("\"destino\":\"Florianopolis\""));

        HttpResponse<String> missing = request("PUT", "/passagens/999", body);
        assertEquals(404, missing.statusCode());

        String duplicatedSeat = """
                {
                  "passageiro": "Outro Passageiro",
                  "assento": 2,
                  "origem": "Sao Paulo",
                  "destino": "Curitiba",
                  "data": "2026-06-21",
                  "status": "Reservada"
                }
                """;

        HttpResponse<String> duplicated = request("PUT", "/passagens/1", duplicatedSeat);
        assertEquals(400, duplicated.statusCode());
    }

    @Test
    void deletarPassagemRemoveRegistroOuRetornaNotFound() throws Exception {
        HttpResponse<String> deleted = request("DELETE", "/passagens/1", null);
        assertEquals(204, deleted.statusCode());
        assertTrue(deleted.body().isBlank());

        HttpResponse<String> missingAfterDelete = request("GET", "/passagens/1", null);
        assertEquals(404, missingAfterDelete.statusCode());

        HttpResponse<String> missing = request("DELETE", "/passagens/999", null);
        assertEquals(404, missing.statusCode());
    }

    @Test
    void buscarPorDestinoIgnoraMaiusculasEMinusculas() throws Exception {
        HttpResponse<String> response = request("GET", "/passagens/busca?destino=rio%20de%20janeiro", null);

        assertEquals(200, response.statusCode());
        assertTrue(response.body().contains("\"destino\":\"Rio de Janeiro\""));
        assertFalse(response.body().contains("\"destino\":\"Belo Horizonte\""));
    }

    private HttpResponse<String> request(String method, String path, String body) throws IOException, InterruptedException {
        HttpRequest.BodyPublisher bodyPublisher = body == null
                ? HttpRequest.BodyPublishers.noBody()
                : HttpRequest.BodyPublishers.ofString(body);

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + path))
                .method(method, bodyPublisher);

        if (body != null) {
            builder.header("Content-Type", "application/json");
        }

        return httpClient.send(builder.build(), HttpResponse.BodyHandlers.ofString());
    }
}
