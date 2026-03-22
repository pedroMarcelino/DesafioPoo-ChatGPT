# DesafioPoo-ChatGPT
# 📚 Sistema de Cadastro de Pessoas em Java (POO)

## 🧠 Sobre o Projeto

Este projeto foi desenvolvido com o objetivo de praticar conceitos fundamentais de **Programação Orientada a Objetos (POO)** em Java, incluindo:

* Herança
* Encapsulamento
* Polimorfismo
* Sobrescrita de métodos (Override)
* Entrada de dados com `Scanner`
* Uso de `ArrayList`

O sistema permite cadastrar diferentes tipos de pessoas (Alunos e Funcionários), armazenando todos em uma única lista utilizando o conceito de polimorfismo.

---

## 🚀 Funcionalidades

* Cadastro de:

  * 👨‍🎓 Alunos
  * 👨‍💼 Funcionários
* Geração automática de matrícula para alunos
* Armazenamento de dados em uma lista dinâmica (`ArrayList`)
* Entrada de dados via terminal
* Estrutura baseada em herança (`Pessoa` como classe base)

---

## 🏗️ Estrutura do Projeto

### 🔹 Classe `Pessoa` (Superclasse)

Responsável por representar uma pessoa genérica.

**Atributos:**

* `nome`
* `idade`

---

### 🔹 Classe `Aluno` (Subclasse de Pessoa)

Representa um aluno.

**Atributos adicionais:**

* `matricula`
* `curso`

---

### 🔹 Classe `Funcionario` (Subclasse de Pessoa)

Representa um funcionário.

**Atributos adicionais:**

* `salario`
* `cargo`

---

## 🧩 Conceitos Aplicados

### 🔗 Herança

As classes `Aluno` e `Funcionario` herdam atributos e comportamentos da classe `Pessoa`.

### 🔒 Encapsulamento

Os atributos são privados (`private`) e acessados por meio de getters e setters, garantindo controle sobre os dados.

### 🔄 Polimorfismo

Todos os objetos (`Aluno` e `Funcionario`) são armazenados em uma lista do tipo `Pessoa`, permitindo tratá-los de forma genérica.

---

## 💻 Fluxo do Sistema

1. O sistema inicia e exibe um menu:

   * 1 → Cadastrar Aluno
   * 2 → Cadastrar Funcionário
   * 3 → Sair

2. O usuário escolhe o tipo de cadastro

3. O sistema solicita os dados necessários

4. O objeto é criado (`Aluno` ou `Funcionario`)

5. O objeto é armazenado em uma lista de `Pessoa`

---

## ⚠️ Observações Importantes

* Ao utilizar `Scanner`, é necessário ter cuidado ao misturar:

  * `nextInt()` / `nextDouble()` com `nextLine()`
* Pode ser necessário consumir o `ENTER` pendente para evitar erros na leitura de dados

---

## 🎯 Melhorias Futuras

* Implementar método `exibirDados()` com polimorfismo
* Adicionar validações de dados (nome, idade, salário)
* Permitir busca por nome
* Listar apenas alunos ou funcionários
* Persistência de dados (arquivo ou banco de dados)

---

## 🛠️ Tecnologias Utilizadas

* Java
* Programação Orientada a Objetos (POO)
* IntelliJ / Eclipse / VS Code

---

## 👨‍💻 Autor

Desenvolvido por **Pedro Marcelino**
Em processo de evolução como desenvolvedor backend 🚀

---

## 📌 Objetivo

Este projeto tem como foco o aprendizado prático de POO, simulando um cenário real de cadastro de usuários com diferentes comportamentos e características.

---
