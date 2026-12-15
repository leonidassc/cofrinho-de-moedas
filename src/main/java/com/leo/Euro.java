package com.leo;

/*
  Classe filha que representa a moeda Euro, herdando características de Moeda
*/
public class Euro extends Moeda {

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Moeda: Euro | Valor: € " + String.format("%.2f", getValor()));
    }

    @Override
    public double converter() {
        // Converte o valor em Euro para Real usando uma cotação fictícia
        return this.getValor() * 5.65;
    }
}