# Relatório do Projeto de Sistema de Gerenciamento de Catálogo de Vídeos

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

O banco de dados relacional PostgreSQL é composto pelas seguintes tabelas principais:

| Tabela             | Colunas                | Função                           |
| ------------------ | ---------------------- | -------------------------------- |
| `usuario`          | id, nome, email, senha | Armazena usuários cadastrados    |
| `video`            | id, titulo, descricao  | Armazena os vídeos cadastrados   |
| `lista_reproducao` | id, nome, usuario_id   | Armazena listas de reprodução    |
| `lista_video`      | lista_id, video_id     | Associação entre listas e vídeos |

Exemplo de associação:

```text
lista_id=1, video_id=3
lista_id=1, video_id=7
```

---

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
