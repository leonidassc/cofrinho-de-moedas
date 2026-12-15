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

## Arquitetura

<p align="center">
  <img src="assets/diagrama-arquitetura.png" alt="Diagrama da arquitetura do Cofrinho de Moedas" width="750">
</p>

O menu (`Principal`) chama o `Cofrinho` diretamente para adicionar, listar e calcular o total convertido. A retirada e o extrato passam pelas classes de serviço, que também usam o `Cofrinho`. O `Cofrinho` guarda uma lista de `Moeda`, e `Real`, `Dolar` e `Euro` herdam dessa classe abstrata.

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

- **Abstração:** a classe `Moeda` define o comportamento comum e deixa `info()` e `converter()` para as classes filhas.
- **Herança:** `Real`, `Dolar` e `Euro` estendem `Moeda`.
- **Polimorfismo:** o `Cofrinho` guarda tudo como `Moeda` e chama `converter()` sem precisar saber qual é a moeda.
- **Encapsulamento:** o valor da moeda é privado e acessado por getter e setter.

## Como executar

É necessário ter um JDK instalado (versão 25, usada no desenvolvimento). Na raiz do projeto, compile com o Gradle Wrapper.

Windows (PowerShell):

```powershell
.\gradlew.bat build
java -cp build\classes\java\main com.leo.Principal
```

Linux / macOS:

```bash
./gradlew build
java -cp build/classes/java/main com.leo.Principal
```

## Limitações

- Os dados ficam apenas em memória e são perdidos ao encerrar o programa.
- Os valores usam `double`; em um sistema financeiro real o ideal seria `BigDecimal`.
 