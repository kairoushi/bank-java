package com.bank.study.polimorfismo;

public class Retangulo implements Forma {
    private final double lado;
    private final double altura;

    public Retangulo (double lado, double altura) {
        this.lado = lado;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return this.lado * this.altura;
    }

    @Override
    public String tipo() {
        return "Retângulo";
    }
}
