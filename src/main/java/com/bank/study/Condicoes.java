package com.bank.study;

import java.util.Scanner;

public class Condicoes {
    public static void main(String[] args) {

        PessoaEncapsulamentoTeste pessoa = new PessoaEncapsulamentoTeste(13,"Rodrigo",41);


        Scanner leia = new Scanner(System.in);
        System.out.println("Digite o seu nome:");
        String nome = leia.next();
        System.out.println("Digite sua idade");
        int idade = leia.nextInt();
        if(idade >= 18){
            System.out.println(nome + " É maior de idade");
        } else {
            System.out.println(nome + " É menor de idade");
        }
    }
}

