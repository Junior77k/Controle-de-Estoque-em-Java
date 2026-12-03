# Controle de Estoque em Java

Projeto de estudo desenvolvido durante o curso **Java Itaú na DIO (Digital Innovation One)**, para praticar **Programação Orientada a Objetos (POO)**.

O programa controla o estoque de um produto por meio de um menu interativo no terminal.

## Funcionalidades

1. Consultar dados do produto (nome, preço e quantidade)
2. Adicionar unidades ao estoque
3. Vender unidades (mostrando o valor da venda)
4. Consultar o valor total do estoque
5. Verificar se o estoque está baixo
6. Sair

## Regras de negócio

- O produto é criado com **nome**, **preço** e **quantidade inicial**.
- Só é possível adicionar ou vender quantidades **maiores que zero**.
- A venda não pode ultrapassar a quantidade em estoque.
- Vendas de **10 unidades ou mais** recebem **10% de desconto**.
- O valor total do estoque é **preço × quantidade**.
- O estoque é considerado **baixo** com **5 unidades ou menos**.

### Exemplo

Produto com preço R$ 20,00 e 20 unidades:

- Venda de 4 unidades → R$ 80,00
- Venda de 10 unidades → R$ 180,00 (com 10% de desconto)

## Estrutura do projeto

```
Estoque/
├── Produto.java   # Atributos, construtor e regras do produto
└── Main.java      # Menu interativo (Scanner + while)
```

### Conceitos praticados

- Classes, objetos, atributos e métodos
- Construtor e encapsulamento (`private`)
- Métodos que devolvem valores (`int`, `double`, `boolean`)
- Estruturas condicionais (`if / else if / else`)
- Laço de repetição (`while`)
- Leitura de dados com `Scanner`

## Como executar

Pré-requisito: **JDK 11 ou superior**.

```bash
# Na pasta que contém Estoque/
javac Estoque/*.java
java Estoque.Main
```

## Melhorias futuras

- Validar preço e quantidade inicial no construtor.
- Tratar entradas inválidas (letras no lugar de números) com exceções.
- Permitir nomes de produto com mais de uma palavra.
- Controlar vários produtos ao mesmo tempo.

## Autor

Projeto de estudo desenvolvido por **Junior77k**.
