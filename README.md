# Listas-Ligadas

Projeto acadêmico em Java com implementações próprias (do zero, sem usar `java.util`) de diferentes variações de listas ligadas, desenvolvido como exercício de estruturas de dados.

Cada implementação é genérica (`<X>`), baseada em nós encadeados manualmente, e segue um padrão consistente de operações de inserção, remoção, busca e manipulação.

## Estrutura do projeto

```
Listas/
├── ListaSimplesCircular/                    # Lista simplesmente ligada circular
├── ListaSimplesCircularDuplamenteLigada/     # Lista duplamente ligada e circular
├── ListaSimplesDuplamenteLigada/             # Lista duplamente ligada (não circular)
└── ListasSimplesDesordenada/                 # Lista simplesmente ligada desordenada
```

## Implementações

### `ListaSimplesCircular`
Lista simplesmente ligada em que o último nó aponta de volta para o primeiro, formando um círculo. Inclui construtor de cópia e `clone()` profundo (via reflexão, chamando `clone()` dos elementos quando `Cloneable`).

### `ListaSimplesCircularDuplamenteLigada`
Combina as duas variações acima: cada nó tem ponteiro para o próximo (`prox`) e para o anterior (`ant`), e a lista é circular.

### `ListaSimplesDuplamenteLigada`
Lista duplamente ligada linear (não circular). Além das operações básicas, oferece navegação (`voltarParaAnterior`), busca de elemento/posição anterior a um item (`recupereAnteriorDe`, `recupereAnteriorDaPosicao`) e remoção por item ou por posição (`removaItemIndicado`).

### `ListaSimplesDesordenada`
Lista simplesmente ligada sem ordenação, com suporte a remoção por item ou por posição, além de construtor de cópia e `clone()`.

## Operações comuns

Todas as implementações compartilham (com pequenas variações) os seguintes métodos:

| Método | Descrição |
|---|---|
| `guardeUmItemNoInicio(X i)` | Insere um item no início da lista |
| `guardeUmItemNoFinal(X i)` | Insere um item no final da lista |
| `recupereItemDoInicio()` | Retorna o item do início |
| `recupereItemDoFinal()` | Retorna o item do final |
| `removaItemDoInicio()` | Remove o item do início |
| `removaItemDoFinal()` | Remove o item do final |
| `removaItemIndicado(X i)` / `removaItemIndicado(int posicao)` | Remove um item específico ou por posição |
| `getQuantidade()` | Retorna a quantidade de itens |
| `tem(X i)` | Verifica se um item está presente |
| `isVazia()` | Verifica se a lista está vazia |
| `toString()`, `equals()`, `hashCode()`, `clone()` | Métodos de suporte (`Object`) |

## Como compilar e executar

Cada pasta possui sua própria classe `Main` de teste:

```bash
cd Listas/ListaSimplesCircular
javac *.java
java Main
```

Repita o processo dentro de cada uma das outras pastas (`ListaSimplesCircularDuplamenteLigada`, `ListaSimplesDuplamenteLigada`, `ListasSimplesDesordenada`) para testar as respectivas implementações.

## Requisitos

- JDK instalado (versão compatível com o projeto)

## Sobre

Projeto desenvolvido para a disciplina de Estrutura de Dados, com foco na implementação manual de diferentes topologias de listas ligadas (simples, circular, duplamente ligada) e na aplicação prática dos conceitos de encadeamento de nós.
