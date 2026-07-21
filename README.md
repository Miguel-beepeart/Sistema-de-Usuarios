# Sistema de Usuários - Java + SQLite

Sistema de cadastro de usuários desenvolvido em Java com integração a um banco de dados SQLite.

O projeto foi criado para colocar em prática meus estudos de Java, SQL e banco de dados, principalmente para entender como uma aplicação Java consegue se conectar e realizar operações em um banco utilizando JDBC.

O sistema funciona pelo terminal e possui as principais operações de um CRUD: cadastrar, consultar, atualizar e excluir usuários.

## Funcionalidades

O sistema possui as seguintes opções:

- Cadastrar usuário
- Listar usuários
- Buscar usuário pelo ID
- Atualizar os dados de um usuário
- Excluir usuário
- Validação de nome e idade
- Confirmação antes de excluir um usuário
- Armazenamento dos dados utilizando SQLite

## Tecnologias utilizadas

- Java 21
- SQL
- SQLite
- JDBC
- Maven
- Docker

## Estrutura do projeto

O projeto foi separado em pacotes para manter cada parte da aplicação com sua própria responsabilidade.

```text
sistema-usuarios/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── sistemausuarios/
│                   │
│                   ├── Main.java
│                   │
│                   ├── model/
│                   │   └── Usuario.java
│                   │
│                   ├── dao/
│                   │   └── UsuarioDAO.java
│                   │
│                   └── database/
│                       └── Conexao.java
│
├── pom.xml
├── Dockerfile
├── .dockerignore
├── .gitignore
└── README.md
```

### Main.java

É a classe principal da aplicação.

Ela é responsável pelo menu do sistema, entrada de dados pelo terminal e chamada das operações disponíveis.

### Usuario.java

Representa um usuário dentro da aplicação.

Cada usuário possui:

- ID
- Nome
- Idade

Essa classe também possui os construtores, getters e setters utilizados pelo sistema.

### UsuarioDAO.java

Classe responsável pelo acesso aos dados.

Nela ficam as operações SQL utilizadas para cadastrar, consultar, atualizar e excluir usuários.

A ideia foi separar o acesso ao banco da lógica principal do programa.

### Conexao.java

Responsável por criar a conexão entre a aplicação Java e o banco SQLite através do JDBC.

Por padrão, quando o programa é executado normalmente, é utilizado:

```text
jdbc:sqlite:banco.db
```

Também é possível definir o caminho do banco utilizando a variável de ambiente `DATABASE_URL`.

Isso é utilizado principalmente durante a execução com Docker.

## Banco de dados

O sistema utiliza SQLite.

A tabela `usuarios` é criada automaticamente caso ainda não exista.

Sua estrutura é:

| Campo | Tipo | Descrição |
|---|---|---|
| id | INTEGER | Identificador único do usuário |
| nome | TEXT | Nome do usuário |
| idade | INTEGER | Idade do usuário |

O ID utiliza `AUTOINCREMENT`, então não é necessário informar manualmente um ID ao cadastrar um usuário.

## SQL utilizado

Para criar a tabela:

```sql
CREATE TABLE IF NOT EXISTS usuarios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    idade INTEGER NOT NULL
);
```

Para cadastrar:

```sql
INSERT INTO usuarios (nome, idade)
VALUES (?, ?);
```

Para listar:

```sql
SELECT id, nome, idade
FROM usuarios
ORDER BY id;
```

Para buscar pelo ID:

```sql
SELECT id, nome, idade
FROM usuarios
WHERE id = ?;
```

Para atualizar:

```sql
UPDATE usuarios
SET nome = ?, idade = ?
WHERE id = ?;
```

Para excluir:

```sql
DELETE FROM usuarios
WHERE id = ?;
```

Os valores recebidos pelo usuário são enviados utilizando `PreparedStatement`.

## CRUD

O projeto possui as quatro operações básicas de um CRUD:

| Operação | SQL |
|---|---|
| Create | INSERT |
| Read | SELECT |
| Update | UPDATE |
| Delete | DELETE |

## Maven

O Maven é utilizado para gerenciar as dependências e realizar o build do projeto.

A dependência do SQLite JDBC é definida diretamente no `pom.xml`, então não é necessário baixar e adicionar o driver `.jar` manualmente ao projeto.

Para gerar o projeto:

```bash
mvn clean package
```

Depois do build, os arquivos compilados serão criados dentro da pasta:

```text
target/
```

O arquivo executável será:

```text
target/sistema-usuarios-1.0.0.jar
```

## Executando sem Docker

Depois de realizar o build com Maven:

```bash
mvn clean package
```

Execute:

```bash
java -jar target/sistema-usuarios-1.0.0.jar
```

O banco `banco.db` será criado automaticamente caso ainda não exista.

## Menu

Ao executar o sistema será apresentado o seguinte menu:

```text
====================================
       SISTEMA DE USUÁRIOS
====================================
1 - Cadastrar usuário
2 - Listar usuários
3 - Buscar usuário
4 - Atualizar usuário
5 - Excluir usuário
0 - Sair
====================================
```

Basta informar o número correspondente à operação desejada.

## Docker

O projeto também pode ser executado utilizando Docker.

O Dockerfile utiliza uma etapa com Maven para realizar o build da aplicação e depois cria uma imagem menor contendo o Java necessário para executar o arquivo JAR.

### Construindo a imagem

Na raiz do projeto execute:

```bash
docker build -t sistema-usuarios .
```

Para verificar se a imagem foi criada:

```bash
docker images
```

A imagem deverá aparecer com o nome:

```text
sistema-usuarios
```

### Executando o container

Como o sistema recebe informações pelo terminal, é necessário utilizar o modo interativo.

Execute:

```bash
docker run -it --name sistema-usuarios-app -v usuarios-data:/app/data sistema-usuarios
```

O container será iniciado e o menu da aplicação ficará disponível no terminal.

## Persistência dos dados no Docker

O SQLite armazena os dados em um arquivo.

Dentro do container, o banco fica localizado em:

```text
/app/data/banco.db
```

Para evitar perder os dados quando um container for removido, o projeto utiliza um volume Docker chamado:

```text
usuarios-data
```

A ligação é feita através de:

```bash
-v usuarios-data:/app/data
```

Dessa forma, o banco não depende diretamente do ciclo de vida do container.

É possível visualizar os volumes existentes com:

```bash
docker volume ls
```

## Executando novamente o container

Depois de sair do programa, o container ficará parado.

É possível verificar os containers com:

```bash
docker ps -a
```

Para iniciar novamente o mesmo container de forma interativa:

```bash
docker start -ai sistema-usuarios-app
```

## Removendo o container

Para remover o container:

```bash
docker rm sistema-usuarios-app
```

Depois é possível criar outro utilizando novamente:

```bash
docker run -it --name sistema-usuarios-app -v usuarios-data:/app/data sistema-usuarios
```

Os usuários cadastrados anteriormente continuarão disponíveis enquanto o volume `usuarios-data` existir.

## Validações

O sistema possui algumas validações básicas.

O nome não pode ser vazio.

A idade precisa ser um número válido entre 0 e 130.

Caso seja informado um texto onde deveria existir um número, o programa informa o erro e solicita novamente o valor.

Também existe uma confirmação antes da exclusão de um usuário.

## Conceitos praticados

Durante o desenvolvimento deste projeto foram utilizados conceitos como:

- Programação Orientada a Objetos
- Classes e objetos
- Construtores
- Encapsulamento
- Getters e setters
- Métodos
- Scanner
- While e do-while
- Switch
- Tratamento de exceções
- List e ArrayList
- JDBC
- Connection
- Statement
- PreparedStatement
- ResultSet
- SQL
- CRUD
- SQLite
- DAO
- Maven
- Variáveis de ambiente
- Docker
- Imagens e containers
- Docker Volume
- Persistência de dados

## Objetivo do projeto

O principal objetivo deste projeto foi entender na prática como diferentes partes de uma aplicação Java trabalham juntas.

O Java é responsável pela lógica do sistema e pela interação com o usuário.

O JDBC permite a comunicação entre Java e o banco de dados.

O SQL é utilizado para enviar comandos e consultas ao SQLite.

O Maven é responsável pelo gerenciamento das dependências e pelo processo de build.

O Docker permite executar a aplicação dentro de um ambiente isolado e reproduzível.

Com isso, o projeto serviu como uma introdução prática ao desenvolvimento de aplicações Java com banco de dados, organização em camadas e containerização.