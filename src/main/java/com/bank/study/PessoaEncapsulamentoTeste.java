package com.bank.study;

public class PessoaEncapsulamentoTeste {
    private int idade;
    private String nome;
    private int altura;

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "PessoaEncapsulamentoTeste{" +
                "idade=" + idade +
                ", nome='" + nome + '\'' +
                ", altura=" + altura +
                '}';
    }

    public String getNome() {
        return nome;
    }

    public PessoaEncapsulamentoTeste(int idade, String nome, int altura) {
        this.idade = idade;
        this.nome = nome;
        this.altura = altura;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }
}


