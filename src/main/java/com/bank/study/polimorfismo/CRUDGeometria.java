package com.bank.study.polimorfismo;

import java.util.Scanner;

public class CRUDGeometria {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int contador = 0;
        while (true) {
            System.out.println("Digite 1 para calcular a área do Quadrado");
            System.out.println("Digite 2 para calcular a área do Retângulo");
            System.out.println("Digite 3 para calcular a área do Círculo");
            System.out.println("Digite 0 para sair");
            int menu = scan.nextInt();
            boolean verificador = false;
            scan.nextLine();
            if (menu == 0) {
                System.out.println("O programa está sendo encerrado");
                break;
            }
            else if{

            }
            Forma quadrado = new Quadrado(4); // Forma tem um conbtrato com a classe quadrado, usa esse contrato pra calcauylar a area do quadrado
            System.out.println("A área do quadrado é igual a " + quadrado.calcularArea() + " m²");
            Forma[] formas = new Forma[3];
            formas[0] = new Quadrado(4);
            formas[1] = new Retangulo(3, 5);
            formas[2] = new Circulo(5);
            for (int i = 0; i < formas.length; i++) {
                System.out.println("O valor da área do " + formas[i].tipo() + " é igual a " + formas[i].calcularArea() + " m²");

            }
        }
    }
}