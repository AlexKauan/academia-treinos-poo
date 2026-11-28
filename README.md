# 🏋️ Academia: Gerenciamento de Treinos

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk)
![SQLite](https://img.shields.io/badge/Banco-SQLite-blue?logo=sqlite)
![POO](https://img.shields.io/badge/Paradigma-POO-green)

Sistema de terminal para **gerenciar uma academia**. Com ele é possível cadastrar alunos, instrutores e planos, controlar matrículas e montar fichas de treino com exercícios.

O projeto foi feito para a disciplina de **Programação Orientada a Objetos (UFERSA)**. O objetivo é colocar em prática os conceitos de POO a partir de um diagrama de classes, com código limpo, organizado em camadas e fácil de explicar.

---

## 💡 A ideia

Em uma academia acontecem três coisas principais:

1. **O aluno se matricula em um plano** (mensal, trimestral, anual...). A matrícula tem início, fim e pode ser cancelada ou reativada.
2. **O instrutor monta treinos para o aluno**, cada um com um objetivo (hipertrofia, força...).
3. **Cada treino tem uma lista de exercícios**, com séries, repetições e carga sugerida, e a carga pode ser ajustada com o tempo.

O sistema tem dois perfis:

| Perfil | Entra com | O que pode fazer |
|---|---|---|
| 👨‍🏫 **Instrutor** | CREF + senha | Gerenciar alunos, planos, matrículas e treinos |
| 🧑 **Aluno** | CPF + senha | Ver os próprios dados, matrículas e treinos e atualizar o telefone |

Tudo fica salvo em um banco **SQLite**, então os dados continuam lá depois de fechar o programa.

---

## 🚀 Como executar

> Pré-requisito: **Java 8 ou mais novo** (o `javac` precisa ser 9+ por causa do `--release`).

**1. Compilar** (na pasta do projeto):

```
javac --release 8 -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/academia/app/Main.java
```

**2. Executar**

Windows:
```
java -cp "out;lib/*" academia.app.Main
```

Linux / macOS (só troca `;` por `:`):
```
java -cp "out:lib/*" academia.app.Main
```

| Parte do comando | Para que serve |
|---|---|
| `-sourcepath` | o `javac` encontra e compila sozinho todas as classes usadas a partir do `Main` |
| `--release 8` | gera classes que rodam em qualquer Java 8 ou mais novo |
| `lib/*` | coloca o driver do SQLite (`lib/sqlite-jdbc-3.46.1.3.jar`) no classpath |

O banco `data/academia.db` é criado sozinho na primeira execução. Para começar do zero, é só apagar a pasta `data/`.

### 🔑 Usuários de teste

Criados automaticamente quando o banco está vazio (`DadosIniciais.java`):

| Perfil | Login | Senha |
|---|---|---|
| Instrutor | CREF `000001-G/RN` | `1234` |
| Aluno | CPF `11111111111` | `1234` |

---

## 🧭 Navegação pelos menus

```
Menu Principal
├── 1) Entrar como aluno ──────► Área do Aluno
│                                 ├── Meus dados
│                                 ├── Atualizar telefone
│                                 ├── Minhas matrículas
│                                 └── Meus treinos
├── 2) Entrar como instrutor ──► Área do Instrutor
│                                 ├── Meus dados
│                                 ├── Gerenciar alunos      (cadastrar, listar, consultar, atualizar telefone)
│                                 ├── Gerenciar planos      (cadastrar, listar, atualizar)
│                                 ├── Gerenciar matrículas  (matricular, listar, situação, cancelar, reativar)
│                                 └── Gerenciar treinos     (criar, listar, add/remover exercício, atualizar carga)
├── 3) Cadastrar instrutor
└── 0) Sair
```

Todo menu tem a opção **`0) Voltar`**, então dá para ir e voltar entre as telas. Os erros, como CPF repetido, data inválida ou ID inexistente, aparecem como `[ERRO] ...` sem fechar o programa.

---

## 📐 Diagrama de classes

```mermaid
classDiagram
    direction LR

    class Pessoa {
        <<abstract>>
        -int id
        -String nome
        -String senha
        +autenticar(login, senha) boolean
        +getLogin()* String
        +consultarDados()* String
    }

    class Aluno {
        -String cpf
        -LocalDate dataNascimento
        -String telefone
        +cadastrar(nome, cpf, dataNascimento, telefone, senha)
        +atualizarDados(telefone)
        +consultarDados() String
    }

    class Instrutor {
        -String cref
        -String turno
        +cadastrar(nome, cref, turno, senha)
        +criarTreino(aluno, objetivo) Treino
    }

    class Plano {
        -int id
        -String nome
        -int duracaoMeses
        -double valor
        +cadastrarPlano(nome, duracaoMeses, valor)
        +atualizarPlano(nome, duracaoMeses, valor)
    }

    class Matricula {
        -int id
        -int idAluno
        -int idPlano
        -LocalDate dataInicio
        -LocalDate dataFim
        -boolean statusAtiva
        +ativar()
        +cancelar()
        +consultarSituacao() boolean
    }

    class Treino {
        -int id
        -int idAluno
        -int idInstrutor
        -String objetivo
        -LocalDate dataCriacao
        +adicionarExercicio(exercicio)
        +removerExercicio(exercicio) boolean
        +consultarExercicios() List
    }

    class Exercicio {
        -int id
        -int idTreino
        -String nome
        -String grupoMuscular
        -int series
        -int repeticoes
        -double cargaSugerida
        +atualizarCarga(cargaSugerida)
        +consultarExercicio() String
    }

    Pessoa <|-- Aluno
    Pessoa <|-- Instrutor
    Plano "1" -- "0..*" Matricula : associado a
    Aluno "1" -- "0..*" Matricula : possui
    Aluno "1" -- "0..*" Treino : possui
    Instrutor "1" -- "0..*" Treino : cria
    Treino "1" *-- "1..*" Exercicio : contém
```

> A classe `Pessoa` não está no diagrama original. Ela foi criada para juntar o que `Aluno` e `Instrutor` têm em comum (id, nome, senha e login) e assim mostrar **herança** e **polimorfismo**.

---

## 🏗️ Arquitetura

O código é dividido em camadas. Cada camada tem uma responsabilidade:

```mermaid
flowchart LR
    V["🖥️ view<br/>menus do terminal"] --> S["⚙️ service<br/>regras de negócio"]
    S --> M["📦 model<br/>objetos do diagrama"]
    S --> R["🗄️ repository<br/>interface Repositorio&lt;T&gt;"]
    R --> J["💾 jdbc<br/>SQLite"]
```

**Exemplo:** quando o instrutor matricula um aluno:

1. **`MenuMatriculas`** (view) lê o ID do aluno e o ID do plano.
2. **`MatriculaService`** (service) confere se o aluno e o plano existem e se o aluno já não tem uma matrícula ativa.
3. **`new Matricula(aluno, plano)`** (model) calcula a data de fim e ativa a matrícula.
4. **`MatriculaRepositorioJdbc`** (repository) faz o `INSERT` no banco.

### 📁 Onde está cada coisa

```
src/main/java/academia
├── app/                 ▶ ponto de partida
│   ├── Main.java              cria o banco, carrega dados de exemplo e abre o menu
│   ├── Academia.java          monta os services com seus repositórios
│   └── DadosIniciais.java     instrutor, planos, aluno e treino de exemplo
├── model/               ▶ classes do diagrama
│   ├── Identificavel.java     interface (getId / setId)
│   ├── Pessoa.java            classe abstrata
│   ├── Aluno.java · Instrutor.java · Plano.java
│   └── Matricula.java · Treino.java · Exercicio.java
├── service/             ▶ regras que envolvem mais de um objeto
│   └── AlunoService · InstrutorService · PlanoService · MatriculaService · TreinoService
├── repository/          ▶ persistência
│   ├── Repositorio.java       interface genérica
│   └── jdbc/
│       ├── ConexaoBanco.java      conexão + criação das tabelas
│       ├── RepositorioJdbc.java   classe abstrata com o que é comum a todas as tabelas
│       └── AlunoRepositorioJdbc · InstrutorRepositorioJdbc · PlanoRepositorioJdbc
│           MatriculaRepositorioJdbc · TreinoRepositorioJdbc
├── exception/           ▶ erros do sistema
│   ├── AcademiaException.java (abstrata)
│   └── DadosInvalidos · NaoEncontrado · RegraNegocio · BancoDados
├── util/                ▶ Validador (validações) e Formatador (datas e dinheiro)
└── view/                ▶ telas do terminal
    ├── Console.java           leitura e escrita no terminal
    ├── Menu.java              classe abstrata com o laço padrão de menu
    └── MenuPrincipal · MenuAreaAluno · MenuAreaInstrutor
        MenuAlunos · MenuPlanos · MenuMatriculas · MenuTreinos
```

---

## 🧠 Conceitos de POO aplicados

| Conceito | Onde ver no código |
|---|---|
| **Encapsulamento** | Todos os atributos são `private` e só mudam por métodos que validam, como `atualizarCarga()` e `atualizarDados()`. |
| **Herança** | `Aluno` e `Instrutor` herdam de `Pessoa`, todos os menus herdam de `Menu` e as exceções herdam de `AcademiaException`. |
| **Abstração** | Classes abstratas `Pessoa`, `Menu`, `AcademiaException` e `RepositorioJdbc`. |
| **Polimorfismo** | `getLogin()` devolve o CPF no aluno e o CREF no instrutor. Cada menu implementa `opcoes()` e `executar()` do seu jeito. `toString()` é sobrescrito. |
| **Sobrecarga** | `Validador.positivo(int)` e `Validador.positivo(double)`. `Treino` e `Matricula` têm dois construtores: um cria o objeto novo e o outro o recarrega do banco. |
| **Interface** | `Identificavel` e `Repositorio<T>`. |
| **Generics e coleções** | `Repositorio<T extends Identificavel>`, `List<Exercicio>` e `ArrayList`. |
| **Composição** | O `Treino` contém e controla seus `Exercicio`, e não deixa o treino ficar sem nenhum. |
| **Exceções personalizadas** | Os erros são lançados no model ou no service com `throw` e tratados num único `try/catch` em `Menu`. |
| **`static` / `final`** | `Validador`, `Formatador` e constantes de SQL. |
| **Visibilidade de pacote** | `Exercicio.setIdTreino()` só pode ser chamado pelo `Treino` (mesmo pacote). |

### Diagrama → código

| Do diagrama | Implementado em |
|---|---|
| `Plano.cadastrarPlano / atualizarPlano` | `model/Plano.java` |
| `Matricula.ativar / cancelar / consultarSituacao` | `model/Matricula.java` |
| `Aluno.cadastrar / atualizarDados / consultarDados` | `model/Aluno.java` |
| `Instrutor.cadastrar / criarTreino` | `model/Instrutor.java` |
| `Treino.adicionarExercicio / removerExercicio / consultarExercicios` | `model/Treino.java` |
| `Exercicio.atualizarCarga / consultarExercicio` | `model/Exercicio.java` |

---

## 💾 Banco de dados

O banco usa **SQLite com JDBC puro** (`Connection`, `PreparedStatement`, `ResultSet`). Não precisa instalar nem configurar servidor.

```mermaid
erDiagram
    ALUNO ||--o{ MATRICULA : possui
    PLANO ||--o{ MATRICULA : "associado a"
    ALUNO ||--o{ TREINO : possui
    INSTRUTOR ||--o{ TREINO : cria
    TREINO ||--|{ EXERCICIO : contem

    ALUNO {
        int id PK
        text nome
        text cpf UK
        text data_nascimento
        text telefone
        text senha
    }
    INSTRUTOR {
        int id PK
        text nome
        text cref UK
        text turno
        text senha
    }
    PLANO {
        int id PK
        text nome
        int duracao_meses
        real valor
    }
    MATRICULA {
        int id PK
        int id_aluno FK
        int id_plano FK
        text data_inicio
        text data_fim
        int status_ativa
    }
    TREINO {
        int id PK
        int id_aluno FK
        int id_instrutor FK
        text objetivo
        text data_criacao
    }
    EXERCICIO {
        int id PK
        int id_treino FK
        text nome
        text grupo_muscular
        int series
        int repeticoes
        real carga_sugerida
    }
```

**Como a persistência foi pensada:**

- Os services só conhecem a **interface `Repositorio<T>`**. Quem entrega a implementação com SQLite é a classe `Academia`. Por isso, trocar de banco não exige mudar nenhum model, service ou menu.
- **`RepositorioJdbc<T>`** concentra a parte repetida: abrir a conexão, decidir entre `INSERT` (quando o id é 0) e `UPDATE`, fazer o `SELECT` e transformar `SQLException` em `BancoDadosException`. Cada repositório filho só escreve o próprio SQL.
- O **treino é salvo junto com os exercícios** na mesma transação, respeitando a composição do diagrama.
