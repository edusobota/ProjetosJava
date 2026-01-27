# Sistema de Gerenciamento de Mídia

Este projeto simula um sistema de gerenciamento de mídias digitais, focando no uso de classes abstratas e interfaces para manipular diferentes tipos de conteúdo (Filmes e Músicas) e implementar controle de acesso restrito.

## Tecnologias Utilizadas
* **Java (JDK)**
* Conceitos sólidos de POO

## Funcionalidades e Conceitos Aplicados

### 1. Classes Abstratas e Contratos
* **Classe Abstrata:** A classe `Midia` serve como modelo base, definindo atributos comuns como `titulo` e `diretor`.
* **Método Abstrato:** O método `reproduzir()` impõe que qualquer mídia específica deve obrigatoriamente implementar sua própria lógica de execução.

### 2. Encapsulamento e Segurança
* Todos os atributos de estado (título, diretor, duração) são definidos como `private`.
* Proteção de dados sensíveis através de variáveis internas para senhas, acessíveis apenas via métodos de autenticação.

### 3. Herança e Especialização
* As classes `Filme` e `Musica` estendem `Midia`, herdando a estrutura base e adicionando especializações como `genero` ou comportamentos distintos de exibição.
* Uso de `super(titulo, diretor)` para delegar a inicialização de atributos comuns à classe pai.

### 4. Interfaces e Controle de Acesso
* **Interface ConteudoSensivel:** Define um contrato para mídias que exigem segurança.
* Permite que classes de diferentes hierarquias possam compartilhar a funcionalidade de `autenticar`, mantendo a flexibilidade do design.

### 5. Polimorfismo e Listas (List)
* Uso de `List<Midia>` para armazenar diferentes tipos de objetos (`Filme` e `Musica`) em uma única coleção.
* Utilização de **Downcasting** e o operador `instanceof` para verificar dinamicamente se uma mídia possui requisitos de segurança antes de acessar métodos da interface.

### 6. Sobrescrita de Métodos (@Override)
* Implementação customizada do método `reproduzir()` em cada classe filha, permitindo que o sistema exiba informações detalhadas e formatadas de acordo com o tipo de mídia.

---
*Projeto desenvolvido para fins de estudo e fixação de sintaxe e lógica Java.*