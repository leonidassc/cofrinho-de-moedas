package com.leo;

/*
  Classe filha que representa a moeda Real, herdando características de Moeda
*/
public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.println("Moeda: Real | Valor: R$ " + String.format("%.2f", getValor()));
    }

    @Override
    public double converter() {
        // O Real vale 1 para 1 dele mesmo
        return this.getValor();
    }
}