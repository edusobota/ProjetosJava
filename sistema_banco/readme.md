# Sistema Bancário Simples (Backend)

Este projeto é um exercício prático de **Programação Orientada a Objetos (POO)** em Java, simulando o backend de um sistema bancário. O sistema gerencia diferentes tipos de contas (Corrente e Poupança), depósitos, saques com validação de limite, autenticação de segurança e persistência de dados em arquivo.

## Tecnologias Utilizadas
* **Java (JDK)**
* Conceitos sólidos de POO
* **Java IO** (Escrita de arquivos)

## Funcionalidades e Conceitos Aplicados

### 1. Classes Abstratas e Herança
* **Classe Abstrata:** A classe `Conta` define a base para todas as contas, impedindo que uma "conta genérica" seja instanciada.
* **Herança:** `ContaCorrente` e `ContaPoupanca` herdam atributos e métodos de `Conta`, reutilizando código de titular, número e saldo.

### 2. Encapsulamento
* Atributos como `titular` e `numero` são `private`, protegidos por **Getters**.
* O atributo `saldo` é `protected` para permitir acesso direto pelas subclasses, mantendo a segurança externa.

### 3. Polimorfismo e Sobrescrita
* **Sobrescrita (@Override):** Cada tipo de conta implementa sua própria lógica no método `sacar`. A poupança valida apenas o saldo, enquanto a corrente considera o limite adicional.
* **Polimorfismo:** Uso de um `ArrayList<Conta>` para tratar diferentes tipos de contas de forma uniforme durante o processamento.

### 4. Interfaces e Contratos
* Criação da interface `Autenticacao`.
* A classe `ContaCorrente` implementa essa interface, obrigando a definição do método `autenticar` para garantir a segurança do acesso.

### 5. Tratamento de Exceções
* Uso de `try-catch` para lidar com erros de entrada/saída (IO) ao salvar arquivos.
* Lançamento de `RuntimeException` para validar regras de negócio, como saldo insuficiente.

### 6. Persistência de Dados
* Implementação do método `salvarDados`, que utiliza `FileWriter` para exportar o estado atual das contas para um arquivo externo `.txt`, permitindo o registro das operações.

---
*Projeto desenvolvido para fins de estudo e fixação de sintaxe e lógica Java.*