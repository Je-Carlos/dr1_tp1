package com.br.infnet.tp1dr1;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class MathControllerTest {

    private final HttpClient httpClient = HttpClient.newHttpClient();

    @LocalServerPort
    private int port;

    @Test
    void addReturnsSameResultForGetAndPost() throws Exception {
        assertOperationWithAB("addition", "/api/math/add", 10.0, 5.0, 15.0);
    }

    @Test
    void subtractReturnsSameResultForGetAndPost() throws Exception {
        assertOperationWithAB("subtraction", "/api/math/subtract", 10.0, 5.0, 5.0);
    }

    @Test
    void multiplyReturnsSameResultForGetAndPost() throws Exception {
        assertOperationWithAB("multiplication", "/api/math/multiply", 10.0, 5.0, 50.0);
    }

    @Test
    void divideReturnsSameResultForGetAndPost() throws Exception {
        assertOperationWithAB("division", "/api/math/divide", 10.0, 5.0, 2.0);
    }

    @Test
    void divideByZeroReturnsBadRequestForGetAndPost() throws Exception {
        HttpResponse<String> getResponse = request("GET", "/api/math/divide?a=10&b=0");
        assertEquals(400, getResponse.statusCode());
        assertTrue(getResponse.body().contains("\"error\":\"Division by zero is not allowed\""));

        HttpResponse<String> postResponse = request("POST", "/api/math/divide?a=10&b=0");
        assertEquals(400, postResponse.statusCode());
        assertTrue(postResponse.body().contains("\"error\":\"Division by zero is not allowed\""));
    }

    @Test
    void powerReturnsSameResultForGetAndPost() throws Exception {
        HttpResponse<String> getResponse = request("GET", "/api/math/power?base=2&exponent=3");
        assertEquals(200, getResponse.statusCode());
        assertContainsPowerResponse(getResponse.body(), 2.0, 3.0, 8.0);

        HttpResponse<String> postResponse = request("POST", "/api/math/power?base=2&exponent=3");
        assertEquals(200, postResponse.statusCode());
        assertContainsPowerResponse(postResponse.body(), 2.0, 3.0, 8.0);
    }

    private void assertOperationWithAB(String operation, String endpoint, double a, double b, double result) throws Exception {
        String query = "?a=" + a + "&b=" + b;

        HttpResponse<String> getResponse = request("GET", endpoint + query);
        assertEquals(200, getResponse.statusCode());
        assertContainsABResponse(getResponse.body(), operation, a, b, result);

        HttpResponse<String> postResponse = request("POST", endpoint + query);
        assertEquals(200, postResponse.statusCode());
        assertContainsABResponse(postResponse.body(), operation, a, b, result);
    }

    private HttpResponse<String> request(String method, String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:" + port + path))
                .method(method, HttpRequest.BodyPublishers.noBody())
                .build();

        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private void assertContainsABResponse(String body, String operation, double a, double b, double result) {
        assertTrue(body.contains("\"operation\":\"" + operation + "\""));
        assertTrue(body.contains("\"a\":" + a));
        assertTrue(body.contains("\"b\":" + b));
        assertTrue(body.contains("\"result\":" + result));
    }

    private void assertContainsPowerResponse(String body, double base, double exponent, double result) {
        assertTrue(body.contains("\"operation\":\"power\""));
        assertTrue(body.contains("\"base\":" + base));
        assertTrue(body.contains("\"exponent\":" + exponent));
        assertTrue(body.contains("\"result\":" + result));
    }
}
