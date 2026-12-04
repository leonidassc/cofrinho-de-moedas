
package com.leo;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Classe responsável por realizar as retiradas de dinheiro do cofrinho.
 * Permite esvaziar o cofrinho ou retirar um valor de uma moeda específica.
 */
public class RetiradaService {

    public static void retirarMoeda(Cofrinho cofrinho, Scanner scanner) {

        // Obtém a lista de moedas que estão armazenadas no cofrinho.
        ArrayList<Moeda> lista = cofrinho.getListaMoedas();

        // Verifica se existe alguma moeda antes de iniciar a retirada.
        if (lista.isEmpty()) {
            System.out.println("O cofrinho está vazio, não há saldo para retirar.");
            return;
        }

        // Variáveis que indicam quais tipos de moeda estão disponíveis.
        boolean temReal = false;
        boolean temDolar = false;
        boolean temEuro = false;

        // Percorre a lista para descobrir quais moedas estão armazenadas.
        for (Moeda moeda : lista) {
            if (moeda instanceof Real) {
                temReal = true;
            } else if (moeda instanceof Dolar) {
                temDolar = true;
            } else if (moeda instanceof Euro) {
                temEuro = true;
            }
        }

        int opcao;
        boolean opcaoValida;

        // Exibe o menu novamente caso o usuário escolha uma opção inválida.
        do {
            System.out.println("\n--- RETIRADA DE DINHEIRO ---");
            System.out.println("0. Valor total (Esvaziar cofrinho)");

            // Mostra somente os tipos de moeda que existem no cofrinho.
            if (temReal) {
                System.out.println("1. Real");
            }

            if (temDolar) {
                System.out.println("2. Dólar");
            }

            if (temEuro) {
                System.out.println("3. Euro");
            }

            System.out.print("Deseja retirar o valor total ou escolher uma moeda? ");
            opcao = scanner.nextInt();

            // Uma opção é válida se for zero ou corresponder a uma moeda disponível.
            opcaoValida = opcao == 0
                    || (opcao == 1 && temReal)
                    || (opcao == 2 && temDolar)
                    || (opcao == 3 && temEuro);

            if (!opcaoValida) {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (!opcaoValida);

        // A opção zero remove todas as moedas do cofrinho.
        if (opcao == 0) {
            lista.clear();
            System.out.println("Cofrinho totalmente esvaziado!");
            return;
        }

        // Identifica a classe e o nome da moeda escolhida.
        Class<? extends Moeda> classeAlvo;
        String nomeMoeda;

        if (opcao == 1) {
            classeAlvo = Real.class;
            nomeMoeda = "Real";
        } else if (opcao == 2) {
            classeAlvo = Dolar.class;
            nomeMoeda = "Dólar";
        } else {
            classeAlvo = Euro.class;
            nomeMoeda = "Euro";
        }

        // Soma os valores de todas as moedas do tipo escolhido.
        double saldoDisponivel = 0;

        for (Moeda moeda : lista) {
            if (classeAlvo.isInstance(moeda)) {
                saldoDisponivel += moeda.getValor();
            }
        }

        // Confere se existe saldo positivo para a moeda escolhida.
        if (saldoDisponivel <= 0) {
            System.out.println("Não há saldo em " + nomeMoeda + " no cofrinho.");
            return;
        }

        double valorRetirar;

        /*
         * Solicita o valor até que ele seja maior que zero
         * e não ultrapasse o saldo disponível.
         */
        while (true) {
            System.out.printf("Saldo disponível em %s: %.2f%n",
                    nomeMoeda, saldoDisponivel);

            System.out.print("Qual valor deseja retirar em " + nomeMoeda + "?: ");
            valorRetirar = scanner.nextDouble();

            // Não permite retirar zero ou valores negativos.
            if (valorRetirar <= 0) {
                System.out.println(
                        "O valor da retirada deve ser maior que zero.\n");
                continue;
            }

            // Se o saldo for insuficiente, solicita outro valor sem voltar ao menu.
            if (valorRetirar > saldoDisponivel) {
                System.out.println(
                        "Saldo insuficiente para essa retirada.\n");
                continue;
            }

            // Encerra o laço quando o valor informado é válido.
            break;
        }

        // Controla quanto ainda falta retirar do valor solicitado.
        double restanteRetirar = valorRetirar;

        /*
         * Percorre a lista procurando moedas do tipo escolhido.
         * Remove uma moeda inteira quando seu valor cabe na retirada.
         * Caso contrário, reduz o valor armazenado naquela moeda.
         */
        for (int i = 0;
             i < lista.size() && restanteRetirar > 0.001; ) {

            Moeda moeda = lista.get(i);

            // Ignora moedas de outros tipos.
            if (!classeAlvo.isInstance(moeda)) {
                i++;
                continue;
            }

            double valorMoeda = moeda.getValor();

            // Remove a moeda inteira se seu valor não ultrapassar o restante.
            if (valorMoeda <= restanteRetirar + 0.001) {
                restanteRetirar -= valorMoeda;
                lista.remove(i);

                // Não incrementa o índice porque o próximo elemento ocupa essa posição.
            } else {
                // Mantém na lista somente o valor que sobrou dessa moeda.
                moeda.setValor(valorMoeda - restanteRetirar);
                restanteRetirar = 0;
            }
        }

        // Informa que a retirada foi concluída.
        System.out.printf("Retirada de %.2f em %s realizada com sucesso!%n",
                valorRetirar, nomeMoeda);
    }
}
