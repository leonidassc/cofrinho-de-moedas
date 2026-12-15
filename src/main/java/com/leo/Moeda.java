package com.leo;

/**
 * Classe abstrata mãe que define o comportamento padrão de qualquer moeda.
 */
public abstract class Moeda {

    // Atributo que armazena o valor da moeda
    private double valor;

    // Construtor da classe mãe
    public Moeda(double valor) {
        this.valor = valor;
    }

    // Retorna o valor atual da moeda
    public double getValor() {
        return valor;
    }

    // Atualiza o valor da moeda
    public void setValor(double valor) {
        this.valor = valor;
    }

    // Métodos abstratos implementados pelas classes filhas
    public abstract void info();

    public abstract double converter();
}
