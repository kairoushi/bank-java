package com.bank.study;

import java.util.ArrayList;
import java.util.List;

public class Repetição {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();

        nomes.add("Rodrigo");
        nomes.add("Bruno");
        nomes.add("Julia");
        nomes.add("Camila");
        System.out.println(nomes);

        for (int i = 0; i < nomes.size(); i++) {
            String nome = nomes.get(i);
            System.out.println(nome);
        }

        for (String nome : nomes) {
            System.out.println(nome);
        }

        nomes.forEach(nome-> System.out.println(nome));
    }
}