# 🏋️ Academia: Gerenciamento de Treinos

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk)
![SQLite](https://img.shields.io/badge/Banco-SQLite-blue?logo=sqlite)
![POO](https://img.shields.io/badge/Paradigma-POO-green)

Sistema de terminal para **gerenciar uma academia**: cadastro de alunos, instrutores e planos, controle de matrículas e montagem de treinos com exercícios. Os dados ficam salvos em um banco **SQLite**.

Projeto da disciplina de **Programação Orientada a Objetos (UFERSA)**, feito a partir de um diagrama de classes para praticar encapsulamento, herança, polimorfismo, abstração, interfaces, generics e exceções.

## 👥 Perfis

| Perfil | Entra com | O que pode fazer |
|---|---|---|
| 👨‍🏫 **Instrutor** | CREF + senha | Gerenciar alunos, planos, matrículas e treinos |
| 🧑 **Aluno** | CPF + senha | Ver seus dados, matrículas e treinos e atualizar o telefone |

## 🚀 Como executar

Pré-requisito: **Java 8 ou mais novo**.

```
javac --release 8 -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/academia/app/Main.java
```

```
java -cp "out;lib/*" academia.app.Main
```

No Linux ou macOS, troque `;` por `:` no segundo comando.

Na primeira execução o banco `data/academia.db` é criado com dados de exemplo:

| Perfil | Login | Senha |
|---|---|---|
| Instrutor | CREF `000001-G/RN` | `1234` |
| Aluno | CPF `11111111111` | `1234` |

## 📁 Estrutura

```
src/main/java/academia
├── app/         ponto de partida e dados de exemplo
├── model/       classes do diagrama
├── service/     regras de negócio
├── repository/  persistência em SQLite (JDBC)
├── exception/   erros do sistema
├── util/        validação e formatação
└── view/        menus do terminal
```
