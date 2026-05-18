# Relatório do Projeto: Sistema de Reserva de Passagens de Ônibus

## 1. Introdução

Este projeto implementa uma API RESTful para reserva de passagens de ônibus. A aplicação permite listar, cadastrar, consultar, atualizar, excluir e buscar passagens por destino.

Os dados ficam apenas em memória. Não há banco de dados, JPA, Hibernate, Spring Data ou Bean Validation. Essa escolha segue o objetivo da atividade: praticar CRUD com Spring Boot, `ArrayList`, DTOs, camadas e códigos HTTP.

## 2. Objetivo do projeto

O objetivo foi construir uma API simples para demonstrar:

- separação entre controller, service, DTO e model;
- armazenamento temporário com `ArrayList`;
- criação e atualização de recursos usando DTOs;
- retorno dos status HTTP pedidos na rubrica;
- uso de `ResponseStatusException` para erros `400` e `404`.

## 3. Tecnologias utilizadas

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Spring Boot DevTools
- Lombok
- Maven
- JUnit 5

As dependências ficam no `pom.xml`. O projeto principal usa `spring-boot-starter-web`, `spring-boot-devtools`, `lombok` e `spring-boot-starter-test`.

## 4. Criação dos projetos

O projeto principal foi mantido como um projeto Maven com Spring Boot. A estrutura foi ajustada para atender ao enunciado de reserva de passagens.

A atividade também pede um projeto secundário criado pela Spring Boot CLI.
```bash
spring init --target=https://start.spring.io --type=maven-project --build=maven --boot-version=4.0.6 --java-version=21 --dependencies=web,devtools,lombok --group-id=com.br.infnet --artifact-id=tp2dr1-cli --name=tp2dr1-cli --package-name=com.br.infnet.tp2dr1cli --packaging=jar --extract --force tp2dr1-cli
```

O comando usou o Spring Initializr em `https://start.spring.io` e extraiu o projeto secundário no diretório da entrega. No `pom.xml` gerado, a opção `web` foi resolvida pelo Initializr do Spring Boot 4.0.6 como `spring-boot-starter-webmvc`, além de `spring-boot-devtools` e `lombok`.

## 5. Organização em camadas

A aplicação principal foi organizada no pacote base `com.br.infnet.tp2dr1`:

| Camada | Caminho | Responsabilidade |
|---|---|---|
| Controller | `controllers/PassagemController.java` | Receber as requisições HTTP e retornar os status corretos. |
| Service | `services/PassagemService.java` | Manter a lista em memória, aplicar regras de negócio e converter objetos. |
| DTOs | `dtos/PassagemRequestDTO.java` e `dtos/PassagemResponseDTO.java` | Separar dados de entrada e saída da API. |
| Model | `models/Passagem.java` | Representar a passagem usada internamente pelo service. |

## 6. Model e DTOs

A classe `Passagem` usa Lombok com `@Data`, `@AllArgsConstructor` e `@NoArgsConstructor`. Ela contém os campos exigidos:

- `id`
- `passageiro`
- `assento`
- `origem`
- `destino`
- `data`
- `status`

O DTO de entrada, `PassagemRequestDTO`, recebe os dados enviados pelo cliente na criação e na atualização. O DTO de saída, `PassagemResponseDTO`, inclui o `id` gerado pela aplicação.

Nenhum DTO usa anotações como `@NotBlank`, `@NotNull` ou `@Size`, pois a atividade pede para não usar Bean Validation.

## 7. Armazenamento em memória

O `PassagemService` mantém os dados em:

```java
private List<Passagem> passagens = new ArrayList<>();
private Long idCounter = 1L;
```

No construtor do service, três passagens iniciais são cadastradas. Cada uma recebe um ID gerado por `idCounter`, e o contador é incrementado após cada inserção.

O service também concentra os métodos auxiliares de conversão:

- `toModel`
- `toResponseDTO`
- `atualizarDados`

Essa organização evita repetir a montagem de objetos no controller.

## 8. Endpoints implementados

| Fluxo | Método e endpoint | Status de sucesso |
|---|---|---|
| Listar passagens | `GET /passagens` | `200 OK` |
| Criar passagem | `POST /passagens` | `201 Created` |
| Buscar por ID | `GET /passagens/{id}` | `200 OK` |
| Atualizar por ID | `PUT /passagens/{id}` | `200 OK` |
| Excluir por ID | `DELETE /passagens/{id}` | `204 No Content` |
| Buscar por destino | `GET /passagens/busca?destino=...` | `200 OK` |

A busca por ID usa `stream().filter().findFirst()`. A exclusão usa `removeIf`, conforme o enunciado.

## 9. Tratamento de erros

O service usa `ResponseStatusException` nos casos de erro:

| Situação | Status |
|---|---|
| Assento já reservado na criação | `400 Bad Request` |
| Assento já reservado na atualização | `400 Bad Request` |
| Assento ausente ou nulo | `400 Bad Request` |
| ID inexistente na busca | `404 Not Found` |
| ID inexistente na atualização | `404 Not Found` |
| ID inexistente na exclusão | `404 Not Found` |

Na atualização, o service permite manter o mesmo assento da passagem atual. Se o novo assento pertencer a outra passagem, a API retorna `400 Bad Request`.

## 10. Exemplos de requisições

Criação de passagem:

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

Atualização de passagem:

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

Busca por destino:

```bash
curl -i "http://localhost:8080/passagens/busca?destino=Rio%20de%20Janeiro"
```

## 11. Testes realizados

Foram criados testes automatizados em `PassagemControllerTest`, usando a aplicação em porta aleatória. Os testes exercitam os endpoints por HTTP.

| Fluxo testado | Resultado esperado |
|---|---|
| `GET /passagens` | Retorna as 3 passagens iniciais com `200 OK`. |
| `POST /passagens` | Cria uma passagem com `201 Created`. |
| `POST /passagens` com assento repetido | Retorna `400 Bad Request`. |
| `POST /passagens` com assento nulo | Retorna `400 Bad Request`. |
| `GET /passagens/{id}` existente | Retorna `200 OK`. |
| `GET /passagens/{id}` inexistente | Retorna `404 Not Found`. |
| `PUT /passagens/{id}` existente | Atualiza e retorna `200 OK`. |
| `PUT /passagens/{id}` inexistente | Retorna `404 Not Found`. |
| `PUT /passagens/{id}` com assento de outra passagem | Retorna `400 Bad Request`. |
| `DELETE /passagens/{id}` existente | Retorna `204 No Content`. |
| `DELETE /passagens/{id}` inexistente | Retorna `404 Not Found`. |
| `GET /passagens/busca?destino=...` | Retorna apenas passagens com o destino informado. |

Comando executado:

```bash
./mvnw test
```

Resultado obtido:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Também foi feita uma rodada manual com `curl` em `http://localhost:8080`:

| Chamada manual | Status obtido |
|---|---|
| `GET /passagens` | `200` |
| `GET /passagens/1` | `200` |
| `GET /passagens/999` | `404` |
| `POST /passagens` | `201` |
| `POST /passagens` com assento repetido | `400` |
| `POST /passagens` com assento nulo | `400` |
| `PUT /passagens/1` | `200` |
| `PUT /passagens/999` | `404` |
| `PUT /passagens/1` com assento de outra passagem | `400` |
| `DELETE /passagens/1` | `204` |
| `DELETE /passagens/999` | `404` |
| `GET /passagens/busca?destino=Rio%20de%20Janeiro` | `200` |

## 12. Conclusão

A aplicação atende à proposta da atividade principal: expõe um CRUD REST para passagens, usa armazenamento em memória com `ArrayList`, separa responsabilidades em camadas, trabalha com DTOs e aplica os status HTTP pedidos.

Além da aplicação principal, a entrega inclui a pasta `tp2dr1-cli`, criada pela Spring Boot CLI para atender à prática de geração por linha de comando.

## 13. Referências

- Spring Boot Documentation: https://docs.spring.io/spring-boot/
- Spring Initializr: https://start.spring.io/
- Maven Documentation: https://maven.apache.org/guides/
- Lombok: https://projectlombok.org/
