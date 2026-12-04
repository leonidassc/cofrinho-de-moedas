package com.leo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/*
  Classe responsável por gerenciar a coleção de moedas de forma encapsulada[cite: 1, 107].
  Possui a lista privada e métodos públicos para manipular os dados[cite: 1].
*/
public class Cofrinho {
    // Atributo privado conforme exigido no diagrama UML do trabalho[cite: 1]
    private ArrayList<Moeda> listaMoedas;
    private final List<String> historico = new ArrayList<>();

    public Cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }

    // Adiciona uma nova moeda à lista
    public void adicionar(Moeda m) {
        listaMoedas.add(m);
        String nome = m.getClass().getSimpleName().replace("Dolar", "Dólar");
        registrar(String.format(new Locale("pt", "BR"), "+ %.2f (%s)", m.getValor(), nome));
        System.out.println("Moeda adicionada com sucesso!");
    }

    public void registrar(String movimentacao) {
        historico.add(movimentacao);
    }

    public List<String> getHistorico() {
        return historico;
    }

    // Exibe os totais acumulados por tipo de moeda para a opção 3
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio!");
            return;
        }

        double somaReal = 0, somaDolar = 0, somaEuro = 0;

        // Varre a lista somando os valores de cada tipo de moeda
        for (Moeda m : listaMoedas) {
            if (m instanceof Real) {
                somaReal += m.valor;
            } else if (m instanceof Dolar) {
                somaDolar += m.valor;
            } else if (m instanceof Euro) {
                somaEuro += m.valor;
            }
        }

        System.out.println("\n--- Totais Acumulados por Tipo de Moeda ---");
        System.out.println("Reais: Subtotal: R$ " + String.format("%.2f", somaReal));
        System.out.println("Dólares: Subtotal: US$ " + String.format("%.2f", somaDolar));
        System.out.println("Euros: Subtotal: € " + String.format("%.2f", somaEuro));
    }

    // Calcula o valor total acumulado no cofrinho convertido para Reais[cite: 1]
    public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter(); // Polimorfismo aplicado aqui[cite: 25]
        }
        return total;
    }

    // Getter público para permitir que os serviços acessem a lista de forma controlada
    public ArrayList<Moeda> getListaMoedas() {
        return listaMoedas;
    }
}