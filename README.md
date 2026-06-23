# 📚 Curso API — Gerenciamento de Cursos

API REST desenvolvida em **Spring Boot** para gerenciamento completo de cursos, alunos e matrículas. Projeto prático com arquitetura em camadas, documentação automática com Swagger e banco de dados H2.

---

## 🎯 Funcionalidades

- **Gerenciamento de Cursos:** Criar, listar, atualizar e deletar cursos
- **Gestão de Alunos:** Cadastro e consulta de informações de alunos
- **Controle de Matrículas:** Registrar matrículas com status de acompanhamento
- **Documentação Interativa:** Swagger UI integrado para testar endpoints
- **Validação de Dados:** Bean Validation com mensagens de erro padronizadas
- **Tratamento de Exceções:** GlobalExceptionHandler para respostas consistentes
- **Banco de Dados em Memória:** H2 Console para visualização de dados

---

## 🚀 Tecnologias

- **Spring Boot 3.3.0:** Framework principal para desenvolvimento da API
- **Java 21 LTS:** Linguagem de programação
- **Spring Data JPA:** Abstração de persistência com Hibernate
- **Spring Web:** Desenvolvimento de APIs REST com @RestController
- **H2 Database:** Banco de dados relacional em memória
- **Lombok:** Redução de boilerplate com @Getter, @Setter, @AllArgsConstructor
- **Bean Validation:** Validação de dados com @NotBlank, @Email, @Valid
- **SpringDoc OpenAPI:** Geração de documentação Swagger
- **JUnit 5 & Mockito:** Testes unitários e mocks
- **Maven:** Gerenciamento de dependências e build

---

## 📋 Pré-requisitos

- **Java 21 LTS** ou superior
- **Maven 3.8+** para build e gerenciamento de dependências
- **Git** para clonar o repositório
- **Postman**, **Insomnia** ou navegador (para testar os endpoints)

---

## 💾 Instalação

1. **Clone o repositório:**

```bash
git clone https://github.com/seu-usuario/curso-api.git
cd curso-api
```

2. **Instale as dependências e compile o projeto:**

```bash
mvn clean install
```

3. **Inicie a aplicação:**

```bash
mvn spring-boot:run
```

4. **A aplicação estará disponível em:**
   - **API Base:** http://localhost:8080/api
   - **Swagger UI:** http://localhost:8080/swagger-ui.html
   - **H2 Console:** http://localhost:8080/h2-console

---

## ▶️ Como Usar

### 1. **Acessar Swagger UI**

Abra seu navegador em `http://localhost:8080/swagger-ui.html` para uma interface interativa com todos os endpoints.

### 2. **Endpoints Principais**

#### **Cursos**
```
GET    /api/cursos              # Listar todos os cursos
POST   /api/cursos              # Criar novo curso
GET    /api/cursos/{id}         # Obter um curso por ID
PUT    /api/cursos/{id}         # Atualizar um curso
DELETE /api/cursos/{id}         # Deletar um curso
```

#### **Alunos**
```
GET    /api/alunos              # Listar todos os alunos
POST   /api/alunos              # Cadastrar novo aluno
GET    /api/alunos/{id}         # Obter um aluno por ID
PUT    /api/alunos/{id}         # Atualizar dados do aluno
DELETE /api/alunos/{id}         # Deletar um aluno
```

#### **Matrículas**
```
GET    /api/matriculas          # Listar todas as matrículas
POST   /api/matriculas          # Criar nova matrícula
GET    /api/matriculas/{id}     # Obter uma matrícula por ID
PUT    /api/matriculas/{id}     # Atualizar status da matrícula
DELETE /api/matriculas/{id}     # Deletar uma matrícula
```

### 3. **Exemplos de Requisição (cURL)**

**Criar um Curso:**
```bash
curl -X POST http://localhost:8080/api/cursos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Java Avançado",
    "descricao": "Aprenda recursos avançados de Java",
    "instrutor": "João Silva"
  }'
```

**Listar todos os Cursos:**
```bash
curl http://localhost:8080/api/cursos
```

**Cadastrar um Aluno:**
```bash
curl -X POST http://localhost:8080/api/alunos \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Santos",
    "email": "maria@email.com"
  }'
```

---

## 📁 Estrutura do Projeto

```
curso-api/
├── src/
│   ├── main/
│   │   ├── java/com/api/cursos/
│   │   │   ├── CursosApplication.java        # Ponto de entrada da aplicação
│   │   │   ├── DataLoader.java               # Carrega dados iniciais no banco
│   │   │   ├── SwaggerConfig.java            # Configuração do Swagger
│   │   │   │
│   │   │   ├── contract/
│   │   │   │   └── CrudOperations.java       # Interface com operações CRUD
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   ├── CursoController.java      # Endpoints para cursos
│   │   │   │   ├── AlunoController.java      # Endpoints para alunos
│   │   │   │   └── MatriculaController.java  # Endpoints para matrículas
│   │   │   │
│   │   │   ├── dto/
│   │   │   │   ├── CursoDTO.java             # DTO para Cursos
│   │   │   │   ├── AlunoDTO.java             # DTO para Alunos
│   │   │   │   └── MatriculaDTO.java         # DTO para Matrículas
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── Curso.java                # Entidade Curso (JPA)
│   │   │   │   ├── Aluno.java                # Entidade Aluno (JPA)
│   │   │   │   ├── Matricula.java            # Entidade Matrícula (JPA)
│   │   │   │   └── base/
│   │   │   │       └── PessoaBase.java       # Classe base para Aluno
│   │   │   │
│   │   │   ├── enums/
│   │   │   │   └── StatusMatricula.java      # Estados da matrícula
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── CursoRepository.java      # Acesso a dados de Cursos
│   │   │   │   ├── AlunoRepository.java      # Acesso a dados de Alunos
│   │   │   │   └── MatriculaRepository.java  # Acesso a dados de Matrículas
│   │   │   │
│   │   │   ├── service/
│   │   │   │   ├── CursoService.java         # Lógica de negócio de Cursos
│   │   │   │   ├── AlunoService.java         # Lógica de negócio de Alunos
│   │   │   │   └── MatriculaService.java     # Lógica de negócio de Matrículas
│   │   │   │
│   │   │   └── exception/
│   │   │       ├── BusinessException.java    # Exceção customizada
│   │   │       ├── ResourceNotFoundException.java  # Recurso não encontrado
│   │   │       └── GlobalExceptionHandler.java    # Tratamento global de erros
│   │   │
│   │   └── resources/
│   │       └── application.properties        # Configurações da aplicação
│   │
│   └── test/
│       └── java/com/api/cursos/
│           ├── AlunoServiceTest.java         # Testes unitários de Alunos
│           └── MatriculaServiceTest.java     # Testes unitários de Matrículas
│
├── target/                                   # Arquivos compilados (gerados)
├── pom.xml                                   # Arquivo de configuração Maven
└── README.md                                 # Este arquivo
```

---

## 🏗️ Arquitetura em Camadas

O projeto segue o padrão **MVC com Camadas**:

```
┌─────────────────────────────────────────┐
│  HTTP Request                           │
└────────────────┬────────────────────────┘
                 ↓
┌─────────────────────────────────────────┐
│  Controller (Camada de Apresentação)    │
│  Recebe requisições e retorna respostas │
└────────────────┬────────────────────────┘
                 ↓
┌─────────────────────────────────────────┐
│  Service (Camada de Negócio)            │
│  Lógica de negócio e validações         │
└────────────────┬────────────────────────┘
                 ↓
┌─────────────────────────────────────────┐
│  Repository (Camada de Persistência)    │
│  Acesso ao banco de dados               │
└────────────────┬────────────────────────┘
                 ↓
┌─────────────────────────────────────────┐
│  Database (H2 em memória)               │
│  Armazenamento dos dados                │
└─────────────────────────────────────────┘
```

---

## 🗄️ Modelo de Dados

### **Aluno**
```
id (Long) - Identificador único
nome (String) - Nome do aluno
email (String) - Email único
dataCadastro (LocalDateTime) - Data de cadastro
```

### **Curso**
```
id (Long) - Identificador único
nome (String) - Nome do curso
descricao (String) - Descrição detalhada
instrutor (String) - Nome do instrutor
dataInicio (LocalDate) - Data de início
dataFim (LocalDate) - Data de término
```

### **Matrícula**
```
id (Long) - Identificador único
aluno (Aluno) - Referência ao aluno
curso (Curso) - Referência ao curso
status (StatusMatricula) - Estado da matrícula (ATIVA, CONCLUÍDA, CANCELADA)
dataCadastro (LocalDateTime) - Data de matrícula
```

---

## 🛠️ Scripts Disponíveis

```bash
# Compilar o projeto
mvn clean compile

# Executar testes unitários
mvn test

# Instalar dependências e compilar
mvn clean install

# Iniciar a aplicação em desenvolvimento
mvn spring-boot:run

# Gerar JAR executável
mvn clean package

# Executar o JAR gerado
java -jar target/cursos-1.0.0.jar

# Verificar dependências
mvn dependency:tree
```

---

## 🧪 Testes

O projeto inclui testes unitários para validar a lógica de negócio:

```bash
# Executar todos os testes
mvn test

# Executar um teste específico
mvn test -Dtest=AlunoServiceTest

# Executar testes com relatório de cobertura
mvn test jacoco:report
```

---

## 📝 Padrões de Desenvolvimento

### **DTOs (Data Transfer Objects)**
Os DTOs separam os dados trafegados da API das entidades JPA internas, proporcionando maior flexibilidade e segurança.

### **Services**
Cada serviço contém a lógica de negócio e orquestra operações entre controllers e repositories.

### **Repositories**
Estendem `JpaRepository` para acesso aos dados com queries customizadas quando necessário.

### **Tratamento de Exceções**
O `GlobalExceptionHandler` padroniza respostas de erro com status HTTP apropriados.

### **Validação**
Bean Validation com anotações `@NotBlank`, `@Email`, `@Valid` garante dados válidos antes de processar.

---

## 🚀 Deploy

### **Gerar JAR Executável**
```bash
mvn clean package
```

### **Executar JAR**
```bash
java -jar target/cursos-1.0.0.jar
```

### **Em Servidor (Linux/Docker)**
```bash
docker build -t curso-api .
docker run -p 8080:8080 curso-api
```

---

## 🤝 Contribuições

Contribuições são bem-vindas! Para contribuir:

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/NovaFuncionalidade`)
3. Commit suas mudanças (`git commit -m 'Add: nova funcionalidade'`)
4. Push para a branch (`git push origin feature/NovaFuncionalidade`)
5. Abra um Pull Request

---

## 📚 Referências e Documentação

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Swagger/OpenAPI](https://swagger.io/)
- [H2 Database](https://www.h2database.com/)
- [Maven Documentation](https://maven.apache.org/guides/)

---

## 📬 Contato

Para dúvidas ou sugestões, abra uma [issue](https://github.com/seu-usuario/curso-api/issues) no repositório.

---

**Status: Em Desenvolvimento 🚀**
