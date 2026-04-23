## Autor
Claudio Guilherme Gomes Alves RA:75955

# Sistema Automotivo - Gestão de Estoque de Veículos

Projeto backend em Java com Spring Boot e MySQL para cadastro, consulta, atualização e remoção de veículos.

## Tecnologias utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman

## Rodando o projeto
No terminal, dentro da pasta do projeto:

```bash
mvn spring-boot:run
```

## Funcionalidades
- Cadastro de marcas
- Cadastro de modelos
- Cadastro de veículos
- Listagem de veículos
- Atualização de veículos
- Remoção de veículos
- Filtro por marca
- Filtro por modelo
- Filtro por ano
- Filtro por status
- Filtro por preço

## Estrutura do projeto
- controller: endpoints da API
- model: entidades do sistema
- repository: acesso ao banco de dados
- service: regras de negócio
- resources: arquivo de configuração application.properties

## Como executar o projeto

### Pré-requisitos
- Java 17
- Maven
- MySQL

### Configuração do banco
No arquivo `application.properties`, configure:

spring.datasource.url=jdbc:mysql://localhost:3306/sistema_automotivo?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root

### Executando
No terminal, dentro da pasta do projeto, execute:

mvn spring-boot:run

## Endpoints principais

### Marcas
- GET /marcas
- POST /marcas

### Modelos
- GET /modelos
- POST /modelos

### Veículos
- GET /veiculos
- GET /veiculos/{id}
- POST /veiculos
- PUT /veiculos/{id}
- DELETE /veiculos/{id}

### Filtros
- GET /veiculos/filtro/marca?nome=Toyota
- GET /veiculos/filtro/modelo?nome=Corolla
- GET /veiculos/filtro/ano?ano=2022
- GET /veiculos/filtro/status?status=DISPONIVEL
- GET /veiculos/filtro/preco?maximo=130000