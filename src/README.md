# Sistema Bancário em Java

Projeto de um sistema bancário em Java desenvolvido para prática de Programação Orientada a Objetos.

## Funcionalidades

* Criar conta corrente ou poupança
* Listar contas cadastradas
* Depositar dinheiro
* Sacar dinheiro
* Transferir entre contas
* Consultar saldo
* Calcular tributos de contas correntes
* Autenticar acesso de gerente

## Estrutura do Projeto

Conta.java
Classe abstrata base das contas.

ContaCorrente.java
Implementa conta corrente e cálculo de tributo.

ContaPoupanca.java
Implementa conta poupança com rendimento.

Banco.java
Gerencia a lista de contas com ArrayList.

Main.java
Menu interativo no terminal.

Tributavel.java
Interface para cálculo de tributos.

CalculadoraDeImposto.java
Responsável por somar tributos.

Autenticavel.java
Interface para autenticação.

Funcionario.java
Classe base para usuários do sistema.

Gerente.java
Herda de Funcionario e realiza autenticação.

## Tecnologias utilizadas

Java
ArrayList
Scanner
Programação Orientada a Objetos

## Como executar

1. Abrir o projeto em uma IDE Java.
2. Executar a classe Main.java.
3. Utilizar o menu no terminal.
