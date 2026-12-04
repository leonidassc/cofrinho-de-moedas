# Cofrinho de Moedas

Aplicação de console em Java para guardar moedas, consultar os valores por tipo e calcular o total convertido para reais. O projeto foi desenvolvido para praticar conceitos de Programação Orientada a Objetos.

## Funcionalidades

- Adicionar reais, dólares e euros.
- Retirar uma quantia de uma moeda específica ou esvaziar o cofrinho.
- Consultar os subtotais acumulados por tipo de moeda.
- Calcular o total em reais.
- Exibir um extrato detalhado das moedas armazenadas.

As conversões usam cotações fixas definidas no código: **US$ 1,00 = R$ 5,25** e **€ 1,00 = R$ 5,65**. Elas não são cotações em tempo real.

## Exemplos

O extrato detalhado é gerado pela classe `ExtratoService`:

![Código do serviço de extrato](assets/exemplo-extrato.png)

Exemplo do menu e da listagem de subtotais no console:

![Menu e subtotais por moeda](assets/exemplo-listagem.png)

## Como executar

É necessário ter um JDK instalado. Na raiz do projeto, compile com o Gradle Wrapper:

```powershell
.\gradlew.bat build
```

Em seguida, execute a aplicação:

```powershell
java -cp build\classes\java\main com.leo.Principal
```

## Estrutura principal

- `Principal`: inicia a aplicação e controla o menu interativo.
- `Cofrinho`: armazena e gerencia a coleção de moedas.
- `Moeda`: classe abstrata base para os tipos de moeda.
- `Real`, `Dolar` e `Euro`: implementam as informações e conversões de cada moeda.
- `RetiradaService`: realiza retiradas parciais ou esvazia o cofrinho.
- `ExtratoService`: apresenta o extrato detalhado.

O projeto usa herança e polimorfismo para tratar os diferentes tipos de moeda por meio da classe base `Moeda`.
