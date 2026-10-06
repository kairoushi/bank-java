package com.bank.study.polimorfismo;

public class Circulo implements Forma {
    private final double raio;
    private final double pi = 3.14;

    public Circulo (double raio) { // só coloc valçores não fixos
        this.raio = raio; // como o valor do pi já está definidioo, a ente nao precisa criar um this, porque this é onde a gente vai usar quando o usuario tem q colocar um valor
    }


    @Override
    public double calcularArea() {
        return pi * (this.raio * this.raio);
    }

    @Override
    public String tipo() {
        return "Círculo";
    }
}
