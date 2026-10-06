package com.bank.study.polimorfismo;

import java.util.Scanner;

public class CálculosGeométricos {
    public static void main(String[] args) {
            Forma quadrado = new Quadrado(4); // Forma tem um conbtrato com a classe quadrado, usa esse contrato pra calcauylar a area do quadrado
            System.out.println("A área do quadrado é igual a " + quadrado.calcularArea() + " m²");
            Forma[] formas = new Forma[3];
            formas[0] = new Quadrado(4);
            formas[1] = new Retangulo(3,5);
            formas[2] = new Circulo(5);
            for(int i = 0; i < formas.length;i++)
                System.out.println("O valor da área do " + formas[i].tipo() + " é igual a " + formas[i].calcularArea() + " m²");
    }
}

