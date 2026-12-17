package com.bank.study;

public class CírculoHeranca extends FormaHeranca {
    public int getRaio() {
        return raio;
    }

    public void setRaio(int raio) {
        this.raio = raio;
    }

    private int raio;

    @Override
    public double calcularAreaHeranca() {
        return ((getRaio()*getRaio())*pi);
    }
}
