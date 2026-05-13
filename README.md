# TP1DR1 Math Service

Servico REST sem estado desenvolvido com Spring Boot para operacoes matematicas basicas.

## Tecnologias

- Java 21
- Spring Boot
- Spring Web
- Maven

## Como executar

```bash
./mvnw spring-boot:run
```

A aplicacao inicia por padrao em `http://localhost:8080`.

## Como testar

```bash
./mvnw test
./mvnw clean package
```

## Endpoints

| Operacao | Metodo | Endpoint |
|---|---|---|
| Adicao | GET/POST | `/api/math/add?a=10&b=5` |
| Subtracao | GET/POST | `/api/math/subtract?a=10&b=5` |
| Multiplicacao | GET/POST | `/api/math/multiply?a=10&b=5` |
| Divisao | GET/POST | `/api/math/divide?a=10&b=5` |
| Exponenciacao | GET/POST | `/api/math/power?base=2&exponent=3` |

## Exemplos com curl

```bash
curl "http://localhost:8080/api/math/add?a=10&b=5"
curl -X POST "http://localhost:8080/api/math/add?a=10&b=5"

curl "http://localhost:8080/api/math/subtract?a=10&b=5"
curl -X POST "http://localhost:8080/api/math/subtract?a=10&b=5"

curl "http://localhost:8080/api/math/multiply?a=10&b=5"
curl -X POST "http://localhost:8080/api/math/multiply?a=10&b=5"

curl "http://localhost:8080/api/math/divide?a=10&b=5"
curl -X POST "http://localhost:8080/api/math/divide?a=10&b=5"

curl "http://localhost:8080/api/math/power?base=2&exponent=3"
curl -X POST "http://localhost:8080/api/math/power?base=2&exponent=3"
```

## Tratamento de erro

Divisao por zero retorna HTTP 400:

```json
{
  "error": "Division by zero is not allowed"
}
```

## Estrutura principal

- `src/main/java/com/br/infnet/tp1dr1/Tp1dr1Application.java`: classe principal Spring Boot.
- `src/main/java/com/br/infnet/tp1dr1/controller/MathController.java`: endpoints REST.
- `src/main/java/com/br/infnet/tp1dr1/dto/`: DTOs de resposta.
- `src/test/java/com/br/infnet/tp1dr1/MathControllerTest.java`: testes automatizados dos endpoints.
