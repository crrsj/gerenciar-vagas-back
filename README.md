MeuTracker - Backend
📋 Sobre o Projeto
API REST para gerenciamento de vagas de emprego, candidatos e cursos desenvolvida em Spring Boot.

🚀 Tecnologias
Java 21

Spring Boot 3.5.7

PostgreSQL - Banco de dados

Spring Data JPA - Persistência

Spring Validation - Validações

SpringDoc OpenAPI - Documentação

ModelMapper - Mapeamento DTO/Entity

🏗️ Arquitetura
text
Controller (REST) → Service (Regras) → Repository (Dados) → Entity
        ↓
      DTO (Data Transfer Object)
📊 Entidades
Candidato
java
- id, dataCadastro, nome, telefone, email
- uriLinkedin, urlGithub, urlYoutube
- formacao (Enum: ENSINO_FUNDAMENTAL, GRADUACAO, etc.)
Vaga
java
- id, empresa, dataInscricao, titulo
- plataforma (Enum: GUPY, PROGRAMATHOR, etc.)
- etapa, descricaoVaga
- localDeTrabalho (Enum: REMOTO, PRESENCIAL)
- contratacao (Enum: CLT, PJ)
- salario, candidato (Relacionamento)
Curso
java
- id, nomeCurso, instituicao
- anoInicio, anoFim, descricao (max 500)
- candidato (Relacionamento)
🔌 Endpoints Implementados
Candidatos
GET /candidatos - Listar paginado

POST /candidatos - Criar candidato

GET /candidatos/{id} - Buscar por ID

PUT /candidatos/{id} - Atualizar candidato

DELETE /candidatos/{id} - Excluir candidato

Vagas
GET /vagas - Listar paginado

POST /vagas/{candidatoId} - Criar vaga associada

GET /vagas/{id} - Buscar por ID

PUT /vagas/{id} - Atualizar vaga

DELETE /vagas/{id} - Excluir vaga

Cursos
GET /cursos - Listar paginado

POST /cursos/{candidatoId} - Criar curso associado

GET /cursos/{id} - Buscar por ID

PUT /cursos/{id} - Atualizar curso

DELETE /cursos/{id} - Excluir curso

⚡ Features
✅ Validações
Bean Validation (@NotNull, @Size, @Email)

Validações customizadas

Tratamento de campos obrigatórios

✅ Tratamento de Exceções
CandidatoNaoEncontradoException

VagaNaoEncontradaException

CursoNaoEncontradoException

Handler global com ResponseEntity

✅ DTO Pattern
Separação entre entidades e objetos de transferência

Mapeamento automático com ModelMapper

Validações específicas por camada

✅ Documentação
Swagger/OpenAPI em: http://localhost:8081/swagger-ui.html

Descrição de todos os endpoints

Schemas das entidades e DTOs

✅ Configurações
CORS habilitado para frontend

Paginação em todos os listings

PostgreSQL com configuração de pool

🛠️ Configuração
application.properties
properties
spring.datasource.url=jdbc:postgresql://localhost:5432/minhasVagas
spring.jpa.hibernate.ddl-auto=update
springdoc.api-docs.path=/api-docs
Dependências Principais
xml
spring-boot-starter-web
spring-boot-starter-data-jpa
spring-boot-starter-validation
springdoc-openapi-starter-webmvc-ui
postgresql
modelmapper

API: http://localhost:8081

Swagger: http://localhost:8081/swagger-ui.html

📝 Próximas Implementações
![pg4](https://github.com/user-attachments/assets/e33a3b70-944e-4a39-b5be-9876d9a4d3b0)

![pg5](https://github.com/user-attachments/assets/6a46b1d2-ca9b-4d92-b028-245c0671c8ed)

![pg6](https://github.com/user-attachments/assets/a0c24a1b-b9fe-4a3b-a529-8454d3181a97)
