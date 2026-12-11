# Filtro de Nomes com Lambda

## Sobre o projeto

Aplicação desenvolvida em Java como atividade prática do módulo de Programação Funcional do curso de Desenvolvimento Back-End Java da EBAC.

O projeto tem como objetivo demonstrar a utilização de interfaces funcionais personalizadas, expressões Lambda e Stream API para implementar regras de filtragem em coleções de dados, promovendo a reutilização de comportamentos e a legibilidade do código.

## Funcionalidades

- Armazenamento de nomes em uma lista de Strings.
- Definição de uma regra de filtragem por meio de uma interface funcional personalizada.
- Implementação da regra utilizando expressões Lambda.
- Filtragem dos nomes que começam com a letra A utilizando Stream API.
- Exibição dos resultados no console.

## Conceitos aplicados

- Programação funcional em Java.
- Interfaces funcionais personalizadas.
- Anotação `@FunctionalInterface`.
- Expressões Lambda.
- Stream API.
- Operações intermediárias e terminais.
- Referências de métodos (Method References).
- Generics.
- Collections Framework.
- Listas não modificáveis com `List.of()`.
- Separação de responsabilidades.

## Tecnologias e ferramentas

- Java 25
- JDK 25
- IntelliJ IDEA
- Git
- GitHub

## Estrutura do projeto

```text
filtro-nomes-lambda/
├── src/
│   ├── FiltroNome.java
│   └── Main.java
├── .gitignore
└── README.md
```

## Funcionamento

A aplicação utiliza a interface funcional `FiltroNome`, que define o método abstrato `boolean testar(String nome)`.

A implementação desse método é realizada por meio de uma expressão Lambda, responsável por verificar se um nome começa com a letra A.

A lista de nomes é processada pela Stream API utilizando a operação intermediária `filter()`. Os elementos que atendem à condição são exibidos no console por meio da operação terminal `forEach()`, combinada com uma referência de método.

## Exemplo de saída

```text
Ana
Amanda
André
```

## Como executar

### Pré-requisitos

- JDK 25 instalado e configurado.
- Git instalado.

### Clonando o repositório

```bash
git clone https://github.com/AndreRocksz/filtro-nomes-lambda.git

cd filtro-nomes-lambda
```

### Executando pelo terminal

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Também é possível abrir o projeto no IntelliJ IDEA, configurar o JDK 25 e executar o método `main` da classe `Main`.

## Contexto acadêmico

Projeto desenvolvido como exercício prático do curso de Desenvolvimento Back-End Java da EBAC, com foco na consolidação dos fundamentos de programação funcional e na utilização de recursos modernos da linguagem Java.

## Autor

André Franco da Rocha

GitHub: https://github.com/AndreRocksz