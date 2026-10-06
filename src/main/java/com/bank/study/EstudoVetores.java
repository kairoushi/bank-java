package com.bank.study;

public class EstudoVetores {
    public static void main(String[] args) {
        String[] frutas = new String[10];
        frutas[0] = "Abacaxi";
        frutas[1] = "Limão";
        frutas[2] = "Banana";
        for (int i = 0; i < frutas.length; i++) {
            String fruta = frutas[i];
            System.out.println(fruta);
        }
        for (int i = 0; i < frutas.length; i++) {
            String fruta = frutas[i];
            if ( fruta != null && fruta.equals ("Banana")) {
                frutas[i] = "Abacate";
            }
        }
        frutas[1] = "Maçã";
        for (int i = 0; i < frutas.length; i++) {
            String fruta = frutas[i];
            System.out.println(fruta);
        }
    }
}
