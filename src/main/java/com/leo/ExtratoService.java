package com.leo;

/*
  Classe extra dedicada a gerar o relatório de extrato e resumo detalhado.
  Isola as regras de exibição, mantendo o código limpo.
*/
public class ExtratoService {

    public static void gerarExtrato(Cofrinho cofrinho) {
        System.out.println("\n========== EXTRATO / RESUMO DO COFRINHO ==========");

        // Exibe a listagem detalhada de todos os itens inseridos
        if (cofrinho.getListaMoedas().isEmpty()) {
            System.out.println("O cofrinho está vazio!");
        } else {
            System.out.println("\n--- ITENS NO COFRINHO ---");
            for (int i = 0; i < cofrinho.getListaMoedas().size(); i++) {
                System.out.print((i + 1) + ". ");
                cofrinho.getListaMoedas().get(i).info(); // Polimorfismo
            }
        }

        System.out.println("==================================================");
    }
}