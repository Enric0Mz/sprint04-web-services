# API de Serviços e Web Services com Spring Boot

## Integrantes to projeto

- Breno Silva - RM97864
- Enrico Marquez - RM99325
- Gustavo Dias - RM550820
- Joel Barros - RM550378
- Leonardo moreira - RM550988

## Visão Geral

Este projeto consiste em uma API RESTful desenvolvida em Java com o framework Spring Boot para a disciplina de Arquitetura Orientada a Serviços e Web Services. A aplicação implementa um sistema de autenticação e autorização seguro utilizando JSON Web Tokens (JWT), seguindo as melhores práticas de desenvolvimento, como os princípios SOLID, separação de responsabilidades em camadas e código limpo.

## Critérios Atendidos

O projeto foi desenvolvido para atender aos seguintes critérios de avaliação:

#### 1. Estruturação do projeto, código limpo e princípios SOLID (peso 25%)

- **Separação de Camadas:** A arquitetura do projeto está claramente dividida em `controller` (apresentação), `service` (regras de negócio) e `repository` (acesso a dados).
- **Princípios SOLID:** As responsabilidades são bem definidas (ex: `TokenService` tem a responsabilidade única de gerenciar tokens), e o uso de injeção de dependência promove o desacoplamento.
- **Código Legível e Modularizado:** O uso de DTOs (Data Transfer Objects) para a comunicação com o cliente e a organização em pacotes tornam o código mais limpo e de fácil manutenção.

#### 2. Configurações de segurança e autenticação (peso 20%)

- **Segurança Stateless:** A aplicação não armazena estado de sessão no servidor, utilizando a política `SessionCreationPolicy.STATELESS`. Toda autenticação é validada a cada requisição através do token.
- **Uso de JWT:** A autenticação é realizada através de um token JWT gerado no login e validado a cada requisição em rotas protegidas.
- **Senhas Criptografadas:** As senhas dos usuários são criptografadas utilizando o `BCryptPasswordEncoder` antes de serem persistidas no banco de dados.
- **Filtro de Interceptação:** Um `SecurityFilter` customizado intercepta todas as requisições para validar o token JWT presente no cabeçalho `Authorization`.

#### 3. Regras de negócio implementadas como serviços (peso 15%)

- **Lógica Encapsulada:** Todas as regras de negócio, como a validação de usuário existente e a criptografia de senha no momento do registro, estão contidas na camada de `service`, separadas da camada de `controller`.

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.3.1**
- **Spring Security** (Para autenticação e autorização)
- **Spring Data JPA** (Para persistência de dados)
- **Maven** (Gerenciador de dependências e build)
- **H2 Database** (Banco de dados em memória para desenvolvimento)
- **Lombok** (Para reduzir código boilerplate)
- **Java JWT (auth0)** (Para geração e validação de tokens JWT)

## Pré-requisitos

Para executar o projeto, você precisará ter instalado em sua máquina:

- **JDK 21 ou superior**
- **Apache Maven 3.8 ou superior**

## Como Executar a Aplicação

1.  Clone este repositório para a sua máquina local.
2.  Abra um terminal e navegue até a pasta raiz do projeto (onde o arquivo `pom.xml` está localizado).
3.  Execute o seguinte comando Maven para iniciar a aplicação:
    ```bash
    mvn spring-boot:run
    ```
4.  Aguarde o build e a inicialização. O servidor estará rodando na porta `8080` quando você vir a mensagem `Tomcat started on port(s): 8080 (http)`.

## How to Run the Tests

To execute the project's unit and integration tests, use the following Maven command in the project's root directory:

```bash
mvn test
```

## Como Testar os Endpoints no Postman

O fluxo de teste consiste em **Registrar um usuário**, **Fazer login** para obter um token e, finalmente, **Acessar uma rota protegida** com esse token.

---

### Passo 1: Registrar um Novo Usuário

Crie um usuário para poder testar o login.

- **Método:** `POST`
- **URL:** `http://localhost:8080/auth/register`
- **Body:** Vá para a aba `Body`, selecione a opção `raw` e o formato `JSON`. Insira o seguinte conteúdo:

  ```json
  {
    "username": "meu_usuario",
    "password": "uma_senha_forte_123"
  }
  ```

- **Resposta Esperada:**
- **Status:** `201 Created`
- **Body:** Vazio

---

### Passo 2: Realizar Login para Obter o Token JWT

Use as credenciais que você acabou de criar para se autenticar.

- **Método:** `POST`
- **URL:** `http://localhost:8080/auth/login`
- **Body:** Vá para a aba `Body`, selecione a opção `raw` e o formato `JSON`. Insira o seguinte conteúdo:

  ```json
  {
    "username": "meu_usuario",
    "password": "uma_senha_forte_123"
  }
  ```

- **Resposta Esperada:**
  - **Status:** `200 OK`
  - **Body:** Um JSON contendo o token de acesso.
    ```json
    {
      "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOi..."
    }
    ```
- **Ação:** **Copie o valor completo do token** para usar no próximo passo.

---

### Passo 3: Acessar uma Rota Protegida

Agora, vamos usar o token para acessar um endpoint que requer autenticação.

- **Método:** `GET`
- **URL:** `http://localhost:8080/users/me`
- **Headers:** Vá para a aba `Headers` e adicione a seguinte chave-valor:
  - **Key:** `Authorization`
  - **Value:** `Bearer <seu_token_copiado_aqui>`
    _(Substitua `<seu_token_copiado_aqui>` pelo token que você copiou no passo anterior, mantendo a palavra `Bearer` e o espaço)_
- **Resposta Esperada:**
  - **Status:** `200 OK`
  - **Body:**
    ```
    Olá, meu_usuario! Você está autenticado e acessou um endpoint protegido.
    ```

Se você tentar acessar esta rota sem o cabeçalho `Authorization`, receberá um erro `403 Forbidden`, provando que a segurança está funcionando.
