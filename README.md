# API de Gerenciamento de Pessoas - SCCON Geospatial

Esta é uma aplicação de exemplo desenvolvida em Spring Boot 3 e Java 17 para a avaliação da SCCON Geospatial. A aplicação consiste em uma API RESTful para gerenciar informações de pessoas em memória, incluindo operações de CRUD e cálculos de idade e salário.

A documentação da API é gerada automaticamente com o **Swagger UI**.

## O que o programa faz

A aplicação gerencia um "banco de dados" em memória (um `HashMap`) de objetos `Person` e oferece os seguintes endpoints da API:

| Método | Endpoint                                        | Descrição |
| :--- |:------------------------------------------------| :--- |
| `GET` | `/person`                                       | Retorna a lista de todas as pessoas, ordenada por nome. |
| `GET` | `/person/{id}`                                  | Retorna uma pessoa específica pelo seu ID. |
| `POST` | `/person`                                       | Cria uma nova pessoa. Gera um ID automaticamente se não for fornecido. |
| `PUT` | `/person/{id}`                                  | Atualiza todos os dados de uma pessoa existente. |
| `PATCH`| `/person/{id}`                                  | Atualiza um ou mais atributos de uma pessoa existente. |
| `DELETE`| `/person/{id}`                                  | Remove uma pessoa do registro. |
| `GET` | `/person/{id}/age?output={days; months; years}` | Calcula a idade da pessoa em dias, meses ou anos. |
| `GET` | `/person/{id}/salary?output={min; full}`        | Calcula o salário da pessoa em reais ou em salários mínimos. |

## Pré-requisitos

Para baixar e executar este projeto, você precisará ter o seguinte software instalado:

- **Git**: Para clonar o repositório.
- **Java Development Kit (JDK) 17 ou superior**: Para compilar e executar a aplicação.
- **Maven**: Para gerenciar as dependências e o build do projeto.
- **IDE (opcional)**: Uma IDE como IntelliJ IDEA, VS Code ou Eclipse para facilitar o desenvolvimento.

## Como Baixar e Executar

Siga os passos abaixo para baixar o projeto do GitHub e executá-lo em sua máquina local.

### 1\. Clonar o Repositório

Abra seu terminal ou prompt de comando e execute o seguinte comando para clonar o projeto:

```bash
git clone git@github.com:wagnerlsr/sccon.git
```

(ou use a URL HTTPS se preferir: `https://github.com/wagnerlsr/sccon.git`)

### 2\. Navegar para o Diretório do Projeto

Entre na pasta do projeto recém-clonado:

```bash
cd sccon
```

### 3\. Executar a Aplicação

Você pode executar a aplicação de duas maneiras:

#### Opção A: Usando o Maven

Execute o comando `mvn spring-boot:run` no terminal. Isso fará o download das dependências, compilará o código e iniciará o servidor embutido do Spring Boot.

```bash
mvn spring-boot:run
```

#### Opção B: Compilando e Executando o JAR

Primeiro, compile o projeto para gerar o arquivo JAR executável:

```bash
mvn clean package
```

Após a compilação, o arquivo JAR estará localizado na pasta `target`. Execute-o com o comando `java`:

```bash
java -jar target/geospatial-0.0.1-SNAPSHOT.jar
```

### 4\. Acessar a Aplicação

Depois de iniciar a aplicação, ela estará rodando na porta padrão `8080`.

- **Endpoint da API:** `http://localhost:8080/person`
- **Documentação da API (Swagger UI):** `http://localhost:8080/swagger-ui.html`

Abra a URL do Swagger UI no seu navegador para explorar todos os endpoints e testá-los diretamente pela interface.