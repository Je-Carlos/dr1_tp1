# Relatório do Projeto: Serviço REST de Operações Matemáticas

## 1. Introdução

Este projeto implementa um serviço REST sem estado para operações matemáticas básicas. A aplicação foi desenvolvida com Spring Boot, Java e Maven, mantendo uma estrutura simples para facilitar execução, avaliação e manutenção.

## 2. Objetivo do Projeto

O objetivo é disponibilizar endpoints HTTP para adição, subtração, multiplicação, divisão e exponenciação. Cada operação aceita chamadas por GET e POST com o mesmo comportamento.

## 3. Tecnologias Utilizadas

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Maven
- JUnit 5
- IntelliJ IDEA
- Git

## 4. Escolha da Ferramenta de Construção

O Maven foi escolhido como ferramenta de build por sua padronização no ecossistema Java, estrutura previsível e integração direta com o Spring Boot e o IntelliJ IDEA. O arquivo `pom.xml` permite declarar dependências de forma clara e reproduzível.

Em comparação, o Gradle oferece maior flexibilidade, scripts mais customizáveis e pode ser mais performático em projetos grandes. Para este projeto acadêmico, o Maven é mais adequado por ser simples, direto, fácil de revisar e fácil de reproduzir por professores, monitores e colegas.

## 5. Criação do Projeto com Spring Initializr

O projeto pode ser criado pelo Spring Initializr Web com os seguintes passos:

1. Acessar o Spring Initializr.
2. Selecionar Maven como ferramenta de build.
3. Selecionar Java como linguagem.
4. Configurar os metadados do projeto.
5. Adicionar a dependência Spring Web.
6. Gerar e baixar o projeto.
7. Importar a pasta no IntelliJ IDEA.

Configuração usada neste projeto:

- Project: Maven
- Language: Java
- Java: 21
- Packaging: Jar
- Dependency: Spring Web
- Group: `com.br.infnet`
- Artifact: `tp1dr1`
- Package: `com.br.infnet.tp1dr1`

## 6. Criação do Projeto com Spring Boot CLI

Também seria possível iniciar um projeto equivalente pela Spring Boot CLI:

```bash
spring init \
  --build=maven \
  --java-version=21 \
  --dependencies=web \
  --group-id=com.br.infnet \
  --artifact-id=tp1dr1 \
  --name=tp1dr1 \
  tp1dr1
```

O Spring Initializr Web é preferível para quem está começando ou quer conferir visualmente as opções. A Spring Boot CLI é melhor para quem já conhece as configurações e deseja automatizar a criação de projetos por terminal ou scripts.

## 7. Gerenciamento de Dependências

As dependências foram configuradas no `pom.xml`. O projeto usa `spring-boot-starter-web` para habilitar controllers REST, servidor Tomcat embutido e conversão JSON. O projeto também usa `spring-boot-starter-test` para testes automatizados.

O uso de starters oficiais reduz conflitos de versão, simplifica configuração e permite que o Spring Boot gerencie versões compatíveis.

## 8. Uso da Autoconfiguração do Spring Boot

A classe principal `Tp1dr1Application` possui a anotação `@SpringBootApplication`, que combina:

- `@Configuration`
- `@EnableAutoConfiguration`
- `@ComponentScan`

Com a dependência `spring-boot-starter-web`, o Spring Boot configura automaticamente o Tomcat embutido, o `DispatcherServlet`, conversão JSON e mapeamento de controllers REST.

## 9. Configuração do IntelliJ IDEA

Etapas para abrir e executar no IntelliJ IDEA:

1. Abrir o IntelliJ IDEA.
2. Selecionar `Open`.
3. Escolher a pasta do projeto.
4. Aguardar a importação Maven.
5. Conferir o SDK Java 21.
6. Abrir o `pom.xml` e sincronizar dependências.
7. Executar `Tp1dr1Application`.

Capturas de tela incluídas:

![Spring Initializr configurado](img/spring-initializr.png)
![Projeto no IntelliJ IDEA](img/intellij-projeto.png)
![SDK Java configurado](img/sdk-java.png)
![Maven sincronizado](img/maven-sincronizado.png)
![Estrutura de pastas](img/estrutura-pastas.png)
![Classe principal](img/classe-principal.png)
![MathController](img/math-controller.png)
![Aplicação em execução](img/app-running.png)
![Teste endpoint GET](img/teste-get.png)
![Teste endpoint POST](img/teste-post.png)
![Teste divisão por zero](img/teste-divisao-zero.png)
![Repositório Git](img/repositorio-git.png)

## 10. Organização do Código

O código foi organizado no pacote base `com.br.infnet.tp1dr1`:

- `Tp1dr1Application`: classe principal da aplicação.
- `controller/MathController`: controller REST com as rotas matemáticas.
- `dto/MathResponse`: resposta para operações com parâmetros `a` e `b`.
- `dto/PowerResponse`: resposta específica para exponenciação com `base` e `exponent`.
- `MathControllerTest`: testes HTTP automatizados dos endpoints.

## 11. Desenvolvimento dos Endpoints REST

O controller usa `@RestController` e `@RequestMapping("/api/math")`. Cada rota usa `@RequestMapping` com `method = {RequestMethod.GET, RequestMethod.POST}`, garantindo o mesmo comportamento para GET e POST.

Endpoints implementados:

| Operação | Endpoint | Parâmetros |
|---|---|---|
| Adição | `/api/math/add` | `a`, `b` |
| Subtração | `/api/math/subtract` | `a`, `b` |
| Multiplicação | `/api/math/multiply` | `a`, `b` |
| Divisão | `/api/math/divide` | `a`, `b` |
| Exponenciação | `/api/math/power` | `base`, `exponent` |

## 12. Exemplos de Chamadas e Respostas

Adição:

```bash
curl "http://localhost:8080/api/math/add?a=10&b=5"
```

```json
{
  "operation": "addition",
  "a": 10.0,
  "b": 5.0,
  "result": 15.0
}
```

Subtração:

```bash
curl "http://localhost:8080/api/math/subtract?a=10&b=5"
```

```json
{
  "operation": "subtraction",
  "a": 10.0,
  "b": 5.0,
  "result": 5.0
}
```

Multiplicação:

```bash
curl "http://localhost:8080/api/math/multiply?a=10&b=5"
```

```json
{
  "operation": "multiplication",
  "a": 10.0,
  "b": 5.0,
  "result": 50.0
}
```

Divisão:

```bash
curl "http://localhost:8080/api/math/divide?a=10&b=5"
```

```json
{
  "operation": "division",
  "a": 10.0,
  "b": 5.0,
  "result": 2.0
}
```

Divisão por zero:

```bash
curl "http://localhost:8080/api/math/divide?a=10&b=0"
```

```json
{
  "error": "Division by zero is not allowed"
}
```

Exponenciação:

```bash
curl "http://localhost:8080/api/math/power?base=2&exponent=3"
```

```json
{
  "operation": "power",
  "base": 2.0,
  "exponent": 3.0,
  "result": 8.0
}
```

## 13. Testes Realizados

Foram criados testes automatizados com JUnit 5 e `HttpClient`, subindo a aplicação em porta aleatória. Os testes verificam:

- GET e POST da adição.
- GET e POST da subtração.
- GET e POST da multiplicação.
- GET e POST da divisão.
- GET e POST da exponenciação.
- HTTP 400 para divisão por zero em GET e POST.

Comandos usados:

```bash
./mvnw test
./mvnw clean package
```

## 14. Repositório Git

O projeto foi preparado para versionamento com Git. Comandos locais:

```bash
git init
git add .
git commit -m "Initial Spring Boot math REST service"
```

Caso seja usado GitHub, GitLab ou Bitbucket, o remoto pode ser configurado com:

```bash
git remote add origin https://github.com/seu-usuario/tp1dr1.git
git branch -M main
git push -u origin main
```

Link do repositório remoto: adicionar aqui quando disponível.

## 15. Conclusão

A aplicação atende aos requisitos propostos: usa Maven, Spring Boot e Spring Web; expõe cinco operações matemáticas por GET e POST; trata divisão por zero com HTTP 400; possui testes automatizados; e inclui documentação para execução, testes e avaliação acadêmica.

## 16. Referências

- Spring Initializr: https://start.spring.io/
- Spring Boot Documentation: https://docs.spring.io/spring-boot/
- Maven Documentation: https://maven.apache.org/guides/
- JUnit 5 Documentation: https://junit.org/junit5/docs/current/user-guide/
