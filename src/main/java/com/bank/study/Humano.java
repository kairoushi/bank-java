package com.bank.study;

public class Humano {
    private String CPF;
    private double altura;
    private int idade;
    private String email;
    private String paisorigem;

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPaisorigem() {
        return paisorigem;
    }

    public void setPaisorigem(String paisorigem) {
        this.paisorigem = paisorigem;
    }

    public Humano() {
    }
}
