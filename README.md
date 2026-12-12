# 🐷 Cofrinho de Moedas

Aplicação de console em Java para guardar moedas, consultar os valores por tipo e calcular o total convertido para reais.

Projeto de estudo desenvolvido em Java puro para praticar Programação Orientada a Objetos: classe abstrata, herança, encapsulamento e polimorfismo.

## Funcionalidades

- Adicionar reais, dólares e euros.
- Retirar uma quantia de uma moeda específica ou esvaziar o cofrinho.
- Consultar os subtotais acumulados por tipo de moeda.
- Calcular o total convertido para reais.
- Exibir o histórico de movimentações e o saldo atual por moeda, com o total convertido.
- Encerrar o programa.

## Cotações

> ⚠️ **Os valores das moedas são fictícios.** Foram definidos no código apenas para fins didáticos e não representam cotações reais.

| Moeda | Valor fictício em reais |
|---|---|
| US$ 1,00 | R$ 5,25 |
| € 1,00 | R$ 5,65 |

## Exemplos

Menu e subtotais por moeda:

![Menu e subtotais por moeda](assets/exemplo-listagem.png)

Extrato detalhado:

![Extrato detalhado](assets/exemplo-extrato.png)

## Como executar

É necessário ter um JDK instalado. Na raiz do projeto, compile com o Gradle Wrapper (Windows / PowerShell):

```powershell
.\gradlew.bat build
```

Em seguida, execute a aplicação:

```powershell
java -cp build\classes\java\main com.leo.Principal
```

## Estrutura principal

| Classe | Responsabilidade |
|---|---|
| `Principal` | Inicia a aplicação e controla o menu interativo |
| `Cofrinho` | Armazena e gerencia a coleção de moedas |
| `Moeda` | Classe abstrata base para os tipos de moeda |
| `Real`, `Dolar`, `Euro` | Implementam as informações e conversões de cada moeda |
| `RetiradaService` | Realiza retiradas parciais ou esvazia o cofrinho |
| `ExtratoService` | Apresenta o extrato detalhado |

## Conceitos aplicados

O projeto usa **herança** e **polimorfismo** para tratar os diferentes tipos de moeda por meio da classe abstrata `Moeda`.