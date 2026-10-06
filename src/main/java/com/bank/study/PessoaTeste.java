package com.bank.study;

public class PessoaTeste {
   public String nome;
   private String cidade;
   protected int idade;
   public final String pais = "Brasil";
   public static String sobrenome;

    public PessoaTeste (String nome, String cidade, int idade){
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;

    }

    public PessoaTeste(){
    }

    @Override
    public String toString() {
        return "PessoaTeste{" +
                "nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", idade=" + idade +
                '}';
    }
}

