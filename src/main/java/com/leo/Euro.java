package com.leo;

/*
  Classe filha que representa a moeda Euro, herdando características de Moeda[cite: 6].
*/
public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Moeda: Euro | Valor: € " + String.format("%.2f", valor));
    }

    @Override
    public double converter() {
        // Converte o valor em Euro para Real usando uma cotação fictícia
        return this.valor * 5.65;
    }
}