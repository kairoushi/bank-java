package com.bank.study;

import java.sql.SQLOutput;
import java.util.Scanner;

public class MainAtributos {
    public static void main(String[] args) {
        Scanner leia = new Scanner (System.in);
        System.out.println("Escreva seu nome:");
        String nome = leia.next();
        System.out.println("Escreva sua cidade");
        String cidade = leia.next();
        System.out.println("Escreva sua idade");
        int idade = leia.nextInt();
        System.out.println("Escreva seu sobrenome");
        String sobrenome = leia.next();
        PessoaTeste pessoa = new PessoaTeste(nome, cidade, idade);
        System.out.println("Escreva seu nome:");
        String nome2 = leia.next();
        System.out.println("Escreva sua cidade");
        String cidade2 = leia.next();
        System.out.println("Escreva sua idade");
        int idade2 = leia.nextInt();
        System.out.println("Escreva seu sobrenome");
        String sobrenome2 = leia.next();
        PessoaTeste pessoa2 = new PessoaTeste(nome2, cidade2, idade2);
        System.out.println(pessoa.toString());
    }
}
