# Auth

Projeto didatico de autenticacao com Spring Boot, Spring Security e Thymeleaf.

Ele mostra um fluxo simples com:

- pagina de login personalizada;
- usuario salvo em memoria;
- rota protegida em `/home`;
- logout voltando para a tela de login;
- testes automatizados para validar o fluxo principal.

## Pre-requisitos

Antes de rodar, instale:

- Java JDK 17 ou superior;
- Git, caso voce va baixar o projeto por `git clone`.

Nao e necessario instalar Maven separadamente. O projeto ja vem com Maven Wrapper (`mvnw` e `mvnw.cmd`).

## Como baixar

Se o professor passou um link de repositorio:

```bash
git clone <url-do-repositorio>
cd Auth
```

Se voce recebeu um arquivo `.zip`, extraia o arquivo e abra no terminal a pasta que contem o `pom.xml`.

## Como rodar

No macOS ou Linux:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Na primeira execucao, o Maven pode demorar um pouco porque baixa as dependencias do projeto.

Depois que aparecer no terminal que o Tomcat iniciou na porta `8080`, acesse:

```text
http://localhost:8080/login
```

Use as credenciais:

```text
Usuario: aluno
Senha: 123
```

Para parar a aplicacao, volte ao terminal e pressione `Ctrl + C`.

## Como testar

No macOS ou Linux:

```bash
./mvnw test
```

No Windows:

```powershell
.\mvnw.cmd test
```

Os testes verificam se:

- a pagina de login abre sem autenticacao;
- `/home` redireciona para login quando o usuario nao esta logado;
- usuario e senha corretos entram no sistema;
- a pagina `/home` renderiza o formulario de logout;
- o logout volta para `/login?logout`.

## Estrutura principal

```text
src/main/java/com/app/AuthApplication.java
src/main/java/com/app/config/SecurityConfig.java
src/main/java/com/app/controller/LoginController.java
src/main/resources/templates/login.html
src/main/resources/templates/home.html
src/test/java/com/app/AuthApplicationTests.java
```

## Problemas comuns

Se aparecer erro de Java, confirme a versao:

```bash
java -version
```

O projeto precisa de Java 17 ou superior.

Se aparecer `Permission denied` no macOS ou Linux:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

Se a porta `8080` ja estiver em uso:

```bash
./mvnw -Dspring-boot.run.arguments=--server.port=8081 spring-boot:run
```

Depois acesse:

```text
http://localhost:8081/login
```

Se o login voltar para a propria tela, confira se digitou exatamente:

```text
aluno
123
```
