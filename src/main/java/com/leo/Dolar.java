package com.leo;

/*
  Classe filha que representa a moeda Dólar, herdando características de Moeda[cite: 6].
*/
public class Dolar extends Moeda {

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Moeda: Dólar | Valor: US$ " + String.format("%.2f", valor));
    }

    @Override
    public double converter() {
        // Converte o valor em Dólar para Real usando uma cotação fictícia
        return this.valor * 5.25;
    }
}