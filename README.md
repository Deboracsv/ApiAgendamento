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

## Endpoints da API

A API utiliza o formato JSON para enviar e receber dados.

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/auth/login` | Realiza autenticação e retorna o token JWT |
| GET | `/pacientes` | Lista pacientes |
| POST | `/pacientes` | Cadastra paciente |
| GET | `/pacientes/{id}` | Busca paciente por ID |
| PUT | `/pacientes/{id}` | Atualiza paciente |
| DELETE | `/pacientes/{id}` | Exclui paciente |
| GET | `/profissionais` | Lista profissionais |
| POST | `/profissionais` | Cadastra profissional |
| GET | `/especialidades` | Lista especialidades |
| POST | `/especialidades` | Cadastra especialidade |
| GET | `/agendamentos` | Lista agendamentos |
| POST | `/agendamentos` | Cadastra agendamento |
| PATCH | `/agendamentos/{id}/cancelar` | Cancela agendamento |

## Controle de acesso

A API utiliza autenticação JWT e controle de acesso baseado em perfis.

| Perfil | Permissões |
|---|---|
| ADMIN | Acesso a todos os endpoints |
| RECEPCIONISTA | Acesso a pacientes e agendamentos |

O endpoint `/auth/login` é público e não exige autenticação.