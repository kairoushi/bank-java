package com.bank.study.polimorfismo;

public class Quadrado implements Forma {
    private final double lado; //quando a pessoa criar um quadrado ela é obrigada a dizer o numero dele

    public Quadrado ( double lado){
        this.lado = lado; // atribui o valor que colocarem no lado, pra criar o espaço onde o valor de lado vai entrar
    }

    @Override
    public double calcularArea() {
        return this.lado * this.lado;
    }

    @Override
    public String tipo() {
        return "Quadrado";
    }
}
