# CRUD API em andamento

## Sobre o Projeto

Projeto de estudo API REST de gerenciamento de produtos desenvolvida com Spring Boot e banco de dados H2 em memória.

## Tecnologias Utilizadas

| Tecnologia | Finalidade |
| :--- | :--- |
| **Java 27** | Linguagem principal do projeto |
| **Spring Boot 4.2.1** | Framework base da aplicação |
| **Spring Web MVC** | Criação dos endpoints REST |
| **Spring Data JPA** | Persistência e comunicação com o banco de dados |
| **H2 Database** | Banco de dados relacional em memória + Console Web |
| **Lombok** | Redução de código boilerplate (`@Getter`, `@Setter`) |
| **Spring Boot DevTools** | Recarregamento rápido durante o desenvolvimento |
| **Maven** | Gerenciamento de dependências e build |


## Endpoints da API

Base URL local: `http://localhost:8080`

| Método | Rota | Descrição |
| :---: | :--- | :--- |
| `POST` | `/produtos/post` | Cadastra um novo produto (gera o `id` automaticamente) |
| `GET` | `/produtos/get/{id}` | Retorna um produto específico pelo seu `id` |


## Como Executar

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/FelipeEstival/CRUD-Spring-e-H2.git
   cd CRUD-Spring-e-H2
   ```

2. **Execute a aplicação**
    - As tabelas são criadas na hora da execução em `data.sql`

3. **Acesse a API:**
   - API rodando em: `http://localhost:8080`
   - Console H2 em: `http://localhost:8080/h2-console`

4. **Teste usando alguma ferramenta (Postman, Python, etc)**
    - `http://localhost:8080/post`
    - `http://localhost:8080/get/`

