# Sistema de Gerenciamento de Livraria

Este projeto é um exercício prático de **Programação Orientada a Objetos (POO)** em Java, simulando o backend de uma livraria. O sistema gerencia o cadastro de livros, controle de estoque limitado (Estante), atualização de preços e vendas.

## Tecnologias Utilizadas
* **Java (JDK)**
* Conceitos sólidos de POO

## Funcionalidades e Conceitos Aplicados

### 1. Classes e Composição
* Criação das classes `Livro`, `Autor` e `Estante`.
* **Composição:** A classe `Livro` possui um objeto do tipo `Autor` como atributo, demonstrando relacionamento entre objetos.

### 2. Encapsulamento
* Todos os atributos são `private` para garantir a integridade dos dados.
* Uso de **Getters e Setters** com validações (ex: impedir cadastro de preço negativo).

### 3. Construtores e Sobrecarga
* **Constructor Chaining (this):** Um construtor chama o outro para evitar repetição de código.
* **Sobrecarga (Overloading):** Criação de livros com ou sem preço definido inicialmente.

### 4. Arrays e Lógica de Armazenamento
* A classe `Estante` gerencia um array fixo de 5 posições.
* Lógica de verificação de espaço (`null check`) para armazenar livros em posições vazias.
* Validação de limite máximo de armazenamento.

### 5. Varargs e Métodos
* Uso de **Varargs** (`int... quantidades`) no método de venda para aceitar múltiplos lotes de venda simultâneos.
* **Sobrecarga de Métodos:** O método `atualizarPreco` aceita tanto um valor fixo (double) quanto uma porcentagem (int).

### 6. Relatórios e Tratamento de Nulos
* Método `gerarRelatorio` que percorre o array e imprime os dados, com verificações de segurança para evitar `NullPointerException` caso a estante não esteja cheia.

---

*Projeto desenvolvido para fins de estudo e fixação de sintaxe e lógica Java.*
