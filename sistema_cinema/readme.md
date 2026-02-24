# Sistema de Gerenciamento de Cinema (Backend)

Este projeto é um exercício prático de **Programação Orientada a Objetos (POO)** em Java, simulando o backend de uma sala de cinema. O sistema gerencia o mapa de assentos via matrizes, precificação dinâmica (VIP e Meia-entrada), validação de idade e emissão de ingressos.

## Tecnologias Utilizadas
* **Java (JDK)**
* Conceitos sólidos de POO

## Funcionalidades e Conceitos Aplicados

### 1. Matrizes e Lógica de Coordenadas
* Utilização de **Matriz Bidimensional (String[][])** para representar visualmente a sala de cinema 5x5.
* Lógica de formatação e busca para mapear a escolha do usuário (ex: "A1") para os índices corretos da matriz.

### 2. Modificadores Estáticos (Static)
* Uso de atributos `static` na classe `Cinema` para configurações globais (Nome Fantasia).
* **Métodos Utilitários:** Criação de conversor de classificação etária acessível sem instanciar objetos, otimizando o código.

### 3. Sobrecarga de Métodos (Overloading)
* Implementação de múltiplas versões dos métodos `reservarAssento` e `finalizaVendas`.
* O sistema suporta vendas normais e vendas com parâmetro opcional (`boolean ehMeia`), aplicando lógica de desconto diferenciada sem duplicar código.

### 4. Switch Case e Regras de Negócio
* Uso de **Switch Case** para determinar preços baseados na fileira escolhida.
* **Lógica VIP:** Assentos nas fileiras 0 e 1 (A e B) sofrem acréscimo automático de 50% no valor base.

### 5. Encapsulamento e Validações
* Todos os atributos são `private` para garantir a integridade dos dados.
* **Validação de Regras:** O sistema impede a venda se a idade do cliente for menor que a classificação do filme ou se o assento já estiver ocupado.

### 6. Separação de Responsabilidades
* Aplicação de conceitos de Clean Code, separando a lógica de "Gerente" (quem recebe o pedido) da lógica de "Especialista" (quem calcula preços e marca o lugar).

---
*Projeto desenvolvido para fins de estudo e fixação de sintaxe e lógica Java (Matrizes, Static e Sobrecarga).*