# API de Cadastro de Usuário - Spring Boot 3.x

API REST completa de cadastro de usuários implementada com **Spring Boot 3.2.1** e **Clean Architecture**.

## 🚀 Recursos Implementados

- **Banco de Dados**: H2 em memória (configurado para desenvolvimento)
- **Java Version**: Java 17+
- **Build Tool**: Maven
- **Tratamento de Exceções**: Global Exception Handler (@RestControllerAdvice)
- **Validação**: Bean Validation (@NotBlank, @Email)
- **Arquitetura**: Clean Architecture com camadas bem separadas

## 📁 Estrutura do Projeto (Clean Architecture)

```
src/main/java/com/example/userapi/
├── model/              # Entidades JPA (User)
├── dto/                # DTOs (Request, Response)
├── repository/         # Repositórios JPA
├── service/            # Lógica de Negócio
├── controller/         # Endpoints REST
├── exception/          # Exceções e GlobalExceptionHandler
└── UserApiApplication  # Classe Principal
```

## 🎯 Camadas da Arquitetura

### 1. **Entity Layer** (Model)
- `User.java` - Entidade JPA representando o usuário no banco de dados

### 2. **DTO Layer** (Request/Response)
- `UserRequest.java` - DTO para receber dados do cadastro
- `UserResponse.java` - DTO para retornar dados da API

### 3. **Repository Layer**
- `UserRepository.java` - Interface estendendo JpaRepository com consultas customizadas

### 4. **Service Layer**
- `UserService.java` - Lógica de negócio com validação completa e tratamento de exceções

### 5. **Controller Layer**
- `UserController.java` - Endpoints REST expostos à API

### 6. **Exception Handling**
- `ApiException.java` - Exceção genérica
- `UserAlreadyExistsException.java` - Email duplicado
- `UserNotFoundException.java` - Usuário não encontrado
- `GlobalExceptionHandler.java` - Tratamento global de exceções

## 📡 Endpoints da API

### POST /api/users
**Cria um novo usuário**

- **Método**: POST
- **Content-Type**: application/json
- **Status Sucesso**: 201 Created

#### Corpo do Pedido
```json
{
    "name": "João Silva",
    "email": "joao@email.com"
}
```

#### Resposta de Sucesso (201)
```json
{
    "status": 201,
    "error": null,
    "id": 1,
    "name": "João Silva",
    "email": "joao@email.com"
}
```

#### Resposta de Erro - Email Duplicado (409)
```json
{
    "status": 409,
    "error": "Usuário com este email já existe",
    "message": "Usuário com email 'joao@email.com' já existe. Por favor, use um email diferente.",
    "errorCode": "USER_ALREADY_EXISTS"
}
```

### GET /api/users/{id}
**Busca usuário pelo ID**

- **Método**: GET
- **Status Sucesso**: 200 OK

#### Resposta (200)
```json
{
    "status": 200,
    "error": null,
    "id": 1,
    "name": "João Silva",
    "email": "joao@email.com"
}
```

### GET /api/users/{id}/exists
**Verifica existência de usuário**

- **Método**: GET
- **Status Sucesso**: 200 OK
- **Retorno**: true/false

## 🛠️ Executando a Aplicação

### Requisitos

- Java 17 ou superior
- Maven 3.6+

### Passos

1. **Navegue até o diretório do projeto** (CMD):
```cmd
cd "C:\Ambientes\workspace-ia\TesteQwen3.5_9b_cloude"
```

2. **Compile e empacote**:
```cmd
mvn clean package
```

3. **Execute a aplicação**:
```cmd
java -jar target/user-api-1.0.0.jar
```

### Ou usar Maven para executar direto:
```cmd
mvn spring-boot:run
```

A aplicação iniciará no http://localhost:8080

## 🧪 Testando a API

Use curl, Postman ou qualquer cliente HTTP:

### Criar Primeiro Usuário
```cmd
curl -X POST http://localhost:8080/api/users ^
-H "Content-Type: application/json" ^
-d "{\"name\":\"João Silva\",\"email\":\"joao@email.com\"}"
```

### Tentar Criar Usuário com Email Duplicado (409)
```cmd
curl -X POST http://localhost:8080/api/users ^
-H "Content-Type: application/json" ^
-d "{\"name\":\"Maria Silva\",\"email\":\"joao@email.com\"}"
```

### Buscar Usuário (200)
```cmd
curl http://localhost:8080/api/users/1
```

### Acesso ao Console H2 (DevTools)
```
http://localhost:8080/h2-console
```
- JDBC URL: `jdbc:h2:mem:userdb`
- Username: `sa`
- Password: (vazio)

## 📊 Logs de Exemplo

Ao criar usuário com sucesso:
```
INFO  - Criando novo usuário: email=joao@email.com, nome=João Silva
INFO  - Usuário criado com sucesso! ID=1, email=joao@email.com
```

Ao tentar cadastrar com email duplicado:
```
WARN  - Usuário com email 'joao@email.com' já existe. Por favor, use um email diferente.
```

## 🔧 Configurações Personalizáveis (application.properties)

| Configuração | Padrão | Descrição |
|-------------|--------|-----------|
| `spring.h2.console.enabled` | true | Habilita o console H2 |
| `server.port` | 8080 | Porta do servidor |
| `spring.jpa.hibernate.ddl-auto` | update | Auto-atualização do schema |

## 📝 Validações Implementadas

### Nível de DTO (Request)
- `@NotBlank` - Nome e email não podem ser vazios
- `@Email` - Email deve ter formato válido

### Nível de Serviço
- Verificação de email duplicado no banco de dados
- Tratamento adequado com status HTTP 409 (Conflict)

## 🎯 Exceções Tratadas

| Exceção | Status HTTP | Descrição |
|---------|-------------|-----------|
| Bean Validation Error | 400 Bad Request | Campos inválidos |
| UserAlreadyExistsException | 409 Conflict | Email já existente |
| UserNotFoundException | 404 Not Found | Usuário não encontrado |
| Generic Exception | 500 Internal Server Error | Erros imprevistos |

## 🚀 Próximos Passos (Sugeridos)

1. Adicionar autenticação (Spring Security + JWT)
2. Implementar listagem de usuários (Paginação)
3. Criar endpoints PUT/DELETE para edição e remoção
4. Adicionar testes unitários e de integração
5. Configurar documentação Swagger/OpenAPI

## 📄 Licença

Este projeto é open source. Use conforme necessário.
