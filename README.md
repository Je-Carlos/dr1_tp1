# TP2DR1 Sistema de Reserva de Passagens

API RESTful desenvolvida com Spring Boot para gerenciar reservas de passagens de ônibus em memória.

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Spring Boot DevTools
- Lombok
- Maven

## Como executar

```bash
./mvnw spring-boot:run
```

A aplicação inicia por padrão em `http://localhost:8080`.

## Como testar

```bash
./mvnw test
```

## Endpoints

| Operação | Método | Endpoint |
|---|---|---|
| Listar passagens | GET | `/passagens` |
| Criar passagem | POST | `/passagens` |
| Buscar por ID | GET | `/passagens/{id}` |
| Atualizar por ID | PUT | `/passagens/{id}` |
| Excluir por ID | DELETE | `/passagens/{id}` |
| Buscar por destino | GET | `/passagens/busca?destino=Rio%20de%20Janeiro` |

## Exemplo de criação

```bash
curl -i -X POST "http://localhost:8080/passagens" \
  -H "Content-Type: application/json" \
  -d '{
    "passageiro": "Carlos Souza",
    "assento": 10,
    "origem": "Sao Paulo",
    "destino": "Curitiba",
    "data": "2026-06-15",
    "status": "Reservada"
  }'
```

Resposta esperada:

```http
HTTP/1.1 201 Created
```

```json
{
  "id": 4,
  "passageiro": "Carlos Souza",
  "assento": 10,
  "origem": "Sao Paulo",
  "destino": "Curitiba",
  "data": "2026-06-15",
  "status": "Reservada"
}
```

## Exemplo de atualização

```bash
curl -i -X PUT "http://localhost:8080/passagens/1" \
  -H "Content-Type: application/json" \
  -d '{
    "passageiro": "Carlos Souza Atualizado",
    "assento": 11,
    "origem": "Sao Paulo",
    "destino": "Florianopolis",
    "data": "2026-06-20",
    "status": "Confirmada"
  }'
```

Resposta esperada:

```http
HTTP/1.1 200 OK
```

## Tratamento de erros

- Assento já reservado: `400 Bad Request`
- Assento ausente ou nulo: `400 Bad Request`
- Passagem inexistente: `404 Not Found`

Os erros de negócio e de recurso não encontrado são lançados com `ResponseStatusException`.

## Estrutura principal

- `src/main/java/com/br/infnet/tp2dr1/Tp2dr1Application.java`: classe principal.
- `src/main/java/com/br/infnet/tp2dr1/controllers/PassagemController.java`: endpoints REST.
- `src/main/java/com/br/infnet/tp2dr1/services/PassagemService.java`: regras de negócio e lista em memória.
- `src/main/java/com/br/infnet/tp2dr1/dtos/`: DTOs de entrada e saída.
- `src/main/java/com/br/infnet/tp2dr1/models/Passagem.java`: modelo da passagem.
- `src/test/java/com/br/infnet/tp2dr1/PassagemControllerTest.java`: testes automatizados dos fluxos principais.

## Projeto secundário

A pasta `tp2dr1-cli` foi criada com a Spring Boot CLI para cumprir a prática de geração via linha de comando.
