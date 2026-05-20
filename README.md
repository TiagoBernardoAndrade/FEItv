# Relatório do Projeto de Sistema de Gerenciamento de Catálogo de Vídeos

---

# Configuração do Banco de Dados

Antes de executar a aplicação, é necessário criar e popular o banco de dados PostgreSQL. Siga os passos abaixo.

## Pré-requisitos

- **PostgreSQL 13+** instalado e em execução
- Acesso ao terminal (`psql`) ou a uma ferramenta gráfica como **pgAdmin** ou **DBeaver**

---

## Passo 1 — Criar o banco de dados

Conecte-se ao PostgreSQL com o usuário `postgres` e crie o banco:

```bash
psql -U postgres
```

```sql
CREATE DATABASE feitv;
\q
```

---

## Passo 2 — Executar o script SQL

Na raiz do projeto, execute o arquivo `sql/banco.sql` para criar as tabelas e inserir os dados de exemplo:

```bash
psql -U postgres -d feitv -f sql/banco.sql
```

> O script cria todas as tabelas (`usuario`, `video`, `filme`, `serie`, `lista_reproducao`, `lista_video`, `usuario_curtida`) e insere 12 filmes e 10 séries como catálogo inicial.

---

## Passo 3 — Ajustar as credenciais na aplicação

Abra o arquivo `src/main/java/com/feitv/util/ConexaoBanco.java` e ajuste os campos conforme o seu ambiente:

```java
private static final String URL     = "jdbc:postgresql://localhost:5432/feitv";
private static final String USUARIO = "postgres";   // seu usuário do PostgreSQL
private static final String SENHA   = "sua_senha";  // sua senha
```

> Por padrão, a aplicação se conecta em `localhost:5432` com o banco `feitv`.

---

## Passo 4 — Executar a aplicação

Com o banco configurado, compile e execute o projeto via Maven:

```bash
mvn compile exec:java
```

Ou abra o projeto no **NetBeans / IntelliJ IDEA** e execute a classe `Main.java`.

---

# 1. Introdução

Este relatório tem como objetivo apresentar o desenvolvimento de um sistema em linguagem Java voltado para o gerenciamento de um catálogo de vídeos, denominado **FEItv**. O projeto simula uma plataforma acadêmica onde usuários autenticados podem visualizar vídeos e organizar listas de reprodução personalizadas.

O sistema foi desenvolvido utilizando **Java SE**, com interface gráfica construída através da biblioteca **Swing**, organização arquitetural baseada no padrão **MVC (Model-View-Controller)** e persistência de dados utilizando **JDBC com PostgreSQL**.

A aplicação permite que diferentes usuários realizem operações como cadastro, login, visualização de vídeos e gerenciamento de listas de reprodução. Cada usuário possui suas próprias listas, garantindo independência entre contas e organização das informações.

---

# 2. Funcionalidades Implementadas

## 2.1 Funcionalidades do Usuário

### Cadastro de Usuário

O usuário informa nome, e-mail e senha, que são armazenados na tabela `usuario` do banco PostgreSQL.

### Login

O sistema solicita e-mail e senha e valida os dados consultando a tabela `usuario` via JDBC. Caso as credenciais estejam corretas, o acesso é autorizado e o usuário é redirecionado à tela principal.

---

## 2.2 Funcionalidades de Vídeos e Listas

### Catálogo e Interação
* **Visualização:** Listagem completa de filmes e séries com detalhes técnicos.
* **Sistema de Curtidas:** Usuários podem curtir e descurtir vídeos. O sistema controla a duplicidade (um like por usuário por vídeo) através da tabela `usuario_curtida` e atualiza o contador global em tempo real.
* **Validações:** O sistema valida a integridade dos dados de entrada, como formato de e-mail e confirmação de senha.

### Gestão de Séries e Filmes
* **Especialização:** Uso de herança para distinguir atributos de Filmes (Diretor, Duração) e Séries (Temporadas, Episódios).
* **Situação das Séries:** Implementação da interface `Situacao` para exibir o status atual das séries (Em Andamento, Encerrada ou Cancelada).

### Listas de Reprodução
* **Personalização:** Criação, edição e exclusão de listas.
* **Gerenciamento de Conteúdo:** Adição e remoção dinâmica de vídeos às listas do usuário logado.
### Catálogo de Vídeos

O usuário pode visualizar todos os vídeos disponíveis no catálogo. O sistema exibe informações como título e descrição dos conteúdos cadastrados.

### Criação de Listas de Reprodução

O usuário informa o nome da lista e adiciona vídeos existentes no catálogo. Cada lista é associada exclusivamente ao usuário criador e armazenada na tabela `lista_reproducao`.

Estrutura utilizada:

```text
lista_reproducao (id, nome, usuario_id)
lista_video      (lista_id, video_id)
```

### Edição de Listas

#### Adicionar Vídeo

O sistema permite adicionar vídeos existentes às listas de reprodução.

#### Remover Vídeo

O usuário pode remover vídeos previamente associados à lista.

### Exclusão de Listas

O usuário pode excluir listas de reprodução existentes, removendo também as associações correspondentes entre listas e vídeos.

---

# 3. Estrutura do Banco de Dados

O banco de dados PostgreSQL utiliza o conceito de herança de tabela (Class Table Inheritance) para otimizar o armazenamento.

| Tabela | Função |
| :--- | :--- |
| `usuario` | Armazena credenciais e dados de perfil. |
| `video` | Tabela base com atributos comuns (Título, Ano, Gênero, Curtidas). |
| `filme` | Extensão da tabela vídeo com dados de Direção e Duração. |
| `serie` | Extensão da tabela vídeo com Temporadas, Episódios e Situação. |
| `lista_reproducao` | Cabeçalho das listas criadas pelos usuários. |
| `lista_video` | Tabela associativa (N:N) que vincula vídeos às listas. |
| `usuario_curtida` | Gerencia o relacionamento (N:N) de curtidas entre usuários e vídeos. |
# 4. Funcionamento do Sistema

## 4.1 Fluxo Geral

Ao iniciar o sistema, o usuário pode:

* realizar login;
* criar um cadastro;
* encerrar o programa.

Após autenticação, o sistema permite:

* visualizar o catálogo de vídeos;
* criar listas de reprodução;
* editar listas;
* remover vídeos das listas;
* excluir listas existentes.

---

## 4.2 Lógica Operacional

### Busca de vídeos

O sistema consulta os vídeos cadastrados no banco de dados e os exibe na interface gráfica.

### Criação de listas

O usuário informa o nome da lista e adiciona vídeos disponíveis no catálogo.

### Edição de listas

O sistema permite adicionar ou remover vídeos associados às listas de reprodução.

### Exclusão

O sistema remove a lista selecionada e suas associações correspondentes.

---

## 4.3 Persistência dos Dados

Todas as operações realizadas na aplicação são persistidas no banco PostgreSQL através do JDBC.

A classe utilitária `ConexaoBanco` é responsável pela centralização da conexão com o banco de dados, encapsulando as credenciais e facilitando o acesso pelas demais camadas do sistema.

A persistência relacional garante que as informações permaneçam armazenadas mesmo após o encerramento da aplicação.

---

# 5. Diagrama de Classes

> ![Diagrama de Classes](docs/diagrama_classes.png)

O diagrama representa a estrutura de classes do sistema FEItv, incluindo:

* Models;
* Controllers;
* Views;
* relações entre listas, usuários e vídeos;
* organização em camadas baseada no padrão MVC.

---

# 6. Diagrama SQL

> ![Diagrama SQL](docs/diagrama_sql.png)

O diagrama representa o esquema relacional do banco de dados utilizado pela aplicação FEItv, incluindo tabelas, chaves primárias e relacionamentos.

---

# 7. Tecnologias Utilizadas

O projeto foi desenvolvido utilizando as seguintes tecnologias:

* Java SE
* Java Swing
* JDBC
* PostgreSQL
* Apache Maven

---

# 8. Conclusão

O desenvolvimento do sistema FEItv possibilitou aplicar conceitos fundamentais da programação orientada a objetos e da engenharia de software, como:

* separação de responsabilidades com MVC;
* persistência relacional utilizando JDBC;
* organização modular do código;
* desenvolvimento de interfaces desktop com Swing;
* integração entre aplicação Java e PostgreSQL.

O projeto proporcionou experiência prática na construção de sistemas desktop conectados a banco de dados relacional, consolidando conhecimentos de arquitetura em camadas, manipulação de interfaces gráficas e persistência de dados em Java.
