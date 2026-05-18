# TP2DR1 - Reserva de Passagens

API Spring Boot para cadastro de reservas de passagens de onibus.

## Rodando o projeto

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

Para executar os testes:

```bash
./mvnw test
```

## Rotas

| Metodo | Rota | Uso |
|---|---|---|
| GET | `/passagens` | Lista as passagens |
| POST | `/passagens` | Cria uma passagem |
| GET | `/passagens/{id}` | Busca por id |
| PUT | `/passagens/{id}` | Atualiza por id |
| DELETE | `/passagens/{id}` | Remove por id |
| GET | `/passagens/busca?destino=Rio%20de%20Janeiro` | Filtra por destino |

## Criar passagem

```bash
curl -i -X POST http://localhost:8080/passagens \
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

Retorna `201 Created`.

## Atualizar passagem

```bash
curl -i -X PUT http://localhost:8080/passagens/1 \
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

Retorna `200 OK`.

## Tratamento de erros

- Assento já reservado: `400 Bad Request`
- Assento ausente ou nulo: `400 Bad Request`
- Passagem inexistente: `404 Not Found`

## Estrutura

- `controllers`: endpoints
- `services`: regras e lista em memoria
- `dtos`: entrada e saida da API
- `models`: classe `Passagem`

O diretorio `tp2dr1-cli` fica junto da entrega como projeto criado pela Spring Boot CLI.
