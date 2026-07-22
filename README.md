# 🛒 Sistema de E-Commerce CLI — Arquitetura Java & POO

Um sistema de gerenciamento de compras e checkout desenvolvido em **Java puro** via Linha de Comando (CLI). Este projeto foi construído com o objetivo de aplicar, na prática, os **4 Pilares da Orientação a Objetos (POO)** e padrões de projeto fundamentais, garantindo um código limpo, escalável e desacoplado.

---

## 🎯 Objetivo do Projeto

O sistema simula o fluxo real de um e-commerce: o usuário adiciona produtos (físicos ou digitais) ao carrinho, visualiza o resumo financeiro com cálculo dinâmico de frete e realiza o checkout selecionando diferentes estratégias de pagamento.

O foco principal da implementação foi evitar código procedural ("inferno de `if/else`") através da aplicação rigorosa de conceitos de **Engenharia de Software** e princípios **SOLID**.

---

## 🏛️ Pilares da POO e Arquitetura Aplicados

### 1. Encapsulamento (`private` + Getters/Setters)
* Todos os atributos sensíveis das classes (como preços, saldos, senhas e chaves de pagamento) são estritamente privados.
* A manipulação e leitura desses dados é controlada via métodos específicos, garantindo que as regras de negócio nunca sejam corrompidas por acessos externos indeferidos.

### 2. Herança (`extends`)
* A classe mãe `Produto` centraliza os atributos e comportamentos comuns (nome e preço base).
* As classes filhas `ProdutoFisico` e `ProdutoDigital` herdam toda a estrutura base e adicionam apenas suas especializações (ex: `pesoEmKg` para físicos e `linkDownload` para digitais), eliminando duplicação de código (DRY — *Don't Repeat Yourself*).

### 3. Polimorfismo (`@Override`)
* O cálculo do frete é tratado de forma polimórfica. A classe mãe define o contrato `calcularFrete()`, mas cada especialização executa sua própria regra de negócio:
    * **`ProdutoFisico`:** Calcula taxa base + taxa por quilo.
    * **`ProdutoDigital`:** Sobrescreve o método retornando frete grátis (`0.0`).
* O carrinho de compras (`ArrayList<Produto>`) itera sobre os itens acionando o método sem precisar saber qual é o tipo específico do produto em tempo de compilação.

### 4. Abstração, Interfaces & Desacoplamento (*Strategy Pattern*)
* Para o processamento do checkout, foi implementada a interface `FormaPagamento`.
* O caixa da loja é totalmente **desacoplado** dos bancos ou provedores financeiros. Ele apenas exige que o objeto passe o contrato `processarPagamento(double valor)`.
* As implementações específicas (`Pix` e `CartaoCredito`) contêm suas próprias regras (descontos à vista ou cálculo de parcelamento), permitindo que novas formas de pagamento sejam adicionadas no futuro sem modificar o código do sistema de vendas (*Open/Closed Principle*).

---

## 💻 Estrutura de Classes do Projeto

```text
├── Produto.java               # Classe mãe (Abstração de Produto)
├── ProdutoFisico.java         # Herda Produto + regra de frete por peso
├── ProdutoDigital.java        # Herda Produto + regra de frete grátis
├── FormaPagamento.java        # Interface (Contrato de checkout)
├── Pix.java                   # Implementa FormaPagamento (+ Desconto à vista)
├── CartaoCredito.java         # Implementa FormaPagamento (+ Lógica de parcelas)
└── Main.java                  # Motor CLI, Loop Interativo e Carrinho de Compras