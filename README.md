# API Agendamento

API REST desenvolvida com Java e Spring Boot para gerenciamento de agendamentos.

O projeto permite cadastrar e consultar pacientes, profissionais e especialidades, além de realizar e cancelar agendamentos.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- Spring OAuth2 Resource Server
- JWT
- MySQL
- Maven
- Git e GitHub

## Funcionalidades

- Cadastro e consulta de pacientes.
- Cadastro e consulta de profissionais.
- Cadastro e consulta de especialidades.
- Criação e consulta de agendamentos.
- Cancelamento de agendamentos.
- Validação de dados.
- Tratamento global de exceções.
- Autenticação com JWT.
- Controle de acesso por perfil de usuário.

## Como executar o projeto

### 1. Pré-requisitos

- Java 21 ou superior
- MySQL 8 ou superior
- Git

### 2. Clonar o repositório

```bash
git clone git@github.com:Deboracsv/ApiAgendamento.git
cd ApiAgendamento
```

### 3. Configurar o banco de dados

Crie o banco de dados no MySQL:

```sql
CREATE DATABASE api_agendamento;
```

### 4. Configurar as variáveis de ambiente

Configure as seguintes variáveis de ambiente antes de executar a aplicação:

```properties
DB_USERNAME=seu_usuario
DB_PASSWORD=sua_senha
JWT_SECRET=sua_chave_secreta
```

Não compartilhe suas credenciais ou chave JWT.

### 5. Executar a aplicação

No terminal, dentro da pasta do projeto:

```bash
./mvnw spring-boot:run
```

A API será iniciada localmente.