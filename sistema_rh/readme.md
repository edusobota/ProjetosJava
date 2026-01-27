# Sistema de Gerenciamento de RH

Este projeto é um exercício prático de **Programação Orientada a Objetos (POO)** em Java, simulando o backend de um sistema de Recursos Humanos. O sistema gerencia funcionários, cargos específicos como Gerentes, e integra um sistema de autenticação para diferentes níveis de acesso, incluindo clientes especiais.

## Tecnologias Utilizadas
* **Java (JDK)**
* Conceitos sólidos de POO

## Funcionalidades e Conceitos Aplicados

### 1. Herança e Extensibilidade
* **Herança:** A classe `Gerente` estende `Funcionario`, herdando atributos fundamentais como nome, ID e salário, enquanto adiciona comportamentos específicos como `bonus`.
* Reutilização do método `toString()` através do `super.toString()` para manter a padronização dos dados.

### 2. Encapsulamento
* Uso de modificadores de acesso `private` para proteger dados sensíveis, como a `senhaSecreta` e o `salario`.
* Acesso controlado via métodos **Getters e Setters**.

### 3. Interfaces e Polimorfismo
* **Interface Autenticavel:** Define um contrato de segurança que pode ser assinado por qualquer classe, seja ela um funcionário (Gerente) ou um agente externo (ClienteVip).
* **Polimorfismo de Interface:** Uso de um array do tipo `Autenticavel[]` para processar logins de objetos de classes completamente diferentes de forma genérica.

### 4. Membros Estáticos (static)
* **Atributo Estático:** Controle do número total de funcionários (`numeroDeFuncionarios`) compartilhado entre todas as instâncias da classe.
* **Método Estático:** Implementação de `imprimirTotalFuncionarios` que permite acessar informações da classe sem a necessidade de instanciar um objeto.

### 5. Sobrescrita de Métodos
* Uso da anotação `@Override` para redefinir o comportamento dos métodos `toString` e `autenticar`, garantindo que cada classe responda de acordo com sua necessidade específica.

### 6. Lógica de Autenticação
* Implementação de validação de credenciais comparando parâmetros recebidos com atributos internos, demonstrando lógica básica de segurança em sistemas orientados a objetos.

---
*Projeto desenvolvido para fins de estudo e fixação de sintaxe e lógica Java.*