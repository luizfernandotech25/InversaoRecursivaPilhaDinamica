
# Inversão Recursiva de Pilha Dinâmica

## Descrição

Este projeto implementa uma pilha dinâmica de números inteiros utilizando uma estrutura encadeada, desenvolvida em Java.

A atividade tem como objetivo aplicar os conceitos de estruturas de dados, alocação dinâmica de memória e recursividade, por meio da implementação de uma operação de inversão da pilha.

## Estrutura do Projeto

O projeto está organizado em três classes:

- **CelulaPilha.java:** representa cada nó da pilha, armazenando um valor inteiro e uma referência para o próximo nó.
- **StackDinamica.java:** implementa a estrutura da pilha dinâmica e suas operações básicas, além dos métodos recursivos de inversão.
- **Main.java:** contém o menu interativo para utilização das funcionalidades do programa.

## Funcionalidades

- Empilhar elementos inteiros.
- Desempilhar elementos.
- Consultar o elemento do topo.
- Exibir os elementos da pilha, do topo à base.
- Inverter recursivamente a ordem dos elementos.
- Liberar os nós da pilha ao encerrar o programa.

## Inversão Recursiva

A inversão utiliza duas funções recursivas:

1. `inverter()`: remove os elementos da pilha recursivamente até que ela fique vazia.
2. `inserirNaBase()`: insere cada elemento removido na base da pilha, reconstruindo sua estrutura em ordem inversa.

As duas funções utilizam exclusivamente as operações básicas da pilha para acessar e modificar seus elementos, sem utilizar estruturas auxiliares ou laços de repetição.

## Tecnologias Utilizadas

- Java
- Apache NetBeans
- Git e GitHub

## Execução

1. Clone ou baixe este repositório.
2. Abra o projeto no Apache NetBeans.
3. Execute a classe `Main.java`.
4. Utilize o menu interativo para realizar as operações disponíveis.

## Testes Realizados

Foram realizados os seguintes testes:

- Inversão de uma pilha vazia.
- Inversão de uma pilha com um elemento.
- Inversão de uma pilha com cinco elementos.
- Inversão com valores repetidos.
- Duas inversões consecutivas, verificando a restauração da ordem original.
- Consulta e remoção de elementos em uma pilha vazia.

Todos os testes apresentaram os resultados esperados.

## Autor

Desenvolvido individualmente como atividade prática da disciplina **Estrutura de Dados I (ED1)**.
