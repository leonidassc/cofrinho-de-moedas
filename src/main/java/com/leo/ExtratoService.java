package com.leo;

import java.util.Locale;

/*
  Classe extra dedicada a gerar o relatório de extrato e resumo detalhado.
  Isola as regras de exibição, mantendo o código limpo.
*/
public class ExtratoService {

    public static void gerarExtrato(Cofrinho cofrinho) {
        System.out.println("\n========== EXTRATO / RESUMO DO COFRINHO ==========");

        System.out.println("\n--- MOVIMENTAÇÕES ---");
        if (cofrinho.getHistorico().isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
        } else {
            for (String movimentacao : cofrinho.getHistorico()) {
                System.out.println(movimentacao);
            }
        }

        double somaReal = 0;
        double somaDolar = 0;
        double somaEuro = 0;
        for (Moeda moeda : cofrinho.getListaMoedas()) {
            if (moeda instanceof Real) {
                somaReal += moeda.getValor();
            } else if (moeda instanceof Dolar) {
                somaDolar += moeda.getValor();
            } else if (moeda instanceof Euro) {
                somaEuro += moeda.getValor();
            }
        }

        System.out.println("\n--- SALDO ATUAL ---");
        System.out.printf(new Locale("pt", "BR"), "Reais: R$ %.2f%n", somaReal);
        System.out.printf(new Locale("pt", "BR"), "Dólares: US$ %.2f%n", somaDolar);
        System.out.printf(new Locale("pt", "BR"), "Euros: € %.2f%n", somaEuro);
        System.out.printf(new Locale("pt", "BR"), "Total convertido: R$ %.2f%n",
                cofrinho.totalConvertido());

        System.out.println("==================================================");
    }
}