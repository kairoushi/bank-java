package com.bank.study;

public class CirculoHeranca extends FormaHeranca {
    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
    }

    private int raio;

    @Override
    public double calcularAreaHeranca(int banana) {
        return ((getRaio()*getRaio())*pi);
    }
}

