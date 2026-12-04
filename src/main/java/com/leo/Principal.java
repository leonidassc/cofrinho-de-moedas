package com.leo;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/*
  Classe principal que inicializa o sistema, corrige o UTF-8 do console
  e controla o loop do menu interativo[cite: 1].
*/
public class Principal {
    public static void main(String[] args) {
        // Força a codificação UTF-8 no console do IntelliJ para exibir acentos e símbolos corretamente
        System.setOut(new java.io.PrintStream(System.out, true, StandardCharsets.UTF_8));

        Scanner teclado = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();
        int opcaoPrincipal;

        do {
            System.out.println("\n================ COFRINHO DE MOEDAS ================");
            System.out.println("1. Adicionar moeda");
            System.out.println("2. Retirar dinheiro do cofrinho");
            System.out.println("3. Listar moedas");
            System.out.println("4. Calcular total convertido para real");
            System.out.println("5. Extrato / Resumo detalhado");
            System.out.println("0. Encerrar programa");
            System.out.print("Escolha uma opção: ");

            opcaoPrincipal = teclado.nextInt();

            switch (opcaoPrincipal) {
                case 1: // ADICIONAR
                    int tipoMoeda = -1;
                    while (tipoMoeda < 0 || tipoMoeda > 3) {
                        System.out.println("\n--- ADICIONAR MOEDA ---");
                        System.out.println("0. Voltar ao menu");
                        System.out.println("1. Real");
                        System.out.println("2. Dólar");
                        System.out.println("3. Euro");
                        System.out.print("Selecione a moeda: ");
                        tipoMoeda = teclado.nextInt();
                        if (tipoMoeda < 0 || tipoMoeda > 3) {
                            System.out.println("Opção inválida! Tente novamente.");
                        }
                    }

                    if (tipoMoeda == 0) {
                        break;
                    }

                    System.out.print("Digite o valor: ");
                    double valorMoeda = teclado.nextDouble();

                    Moeda novaMoeda = null;
                    if (tipoMoeda == 1) {
                        novaMoeda = new Real(valorMoeda);
                    } else if (tipoMoeda == 2) {
                        novaMoeda = new Dolar(valorMoeda);
                    } else if (tipoMoeda == 3) {
                        novaMoeda = new Euro(valorMoeda);
                    }

                    cofrinho.adicionar(novaMoeda);
                    break;

                case 2: // RETIRADA DINÂMICA
                    RetiradaService.retirarMoeda(cofrinho, teclado);
                    break;

                case 3: // LISTAR
                    cofrinho.listagemMoedas();
                    break;

                case 4: // CALCULAR TOTAL CONVERTIDO
                    System.out.println("\n--- Conversão Total do Cofrinho ---");
                    System.out.printf(java.util.Locale.forLanguageTag("pt-BR"),
                            "Valor em Reais: R$ %.2f%n", cofrinho.totalConvertido());
                    break;

                case 5: // EXTRATO / RESUMO
                    ExtratoService.gerarExtrato(cofrinho);
                    break;

                case 0:
                    System.out.println("Encerrando o programa... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha entre 0 e 5.");
                    break;
            }

        } while (opcaoPrincipal != 0);

        teclado.close();
    }
}