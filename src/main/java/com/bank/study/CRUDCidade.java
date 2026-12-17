package com.bank.study;

import java.util.Scanner;

public class CRUDCidade {
    public static void main(String[] args) {

        CirculoHeranca circulo = new CirculoHeranca();
        circulo.setRaio(4);
        circulo.calcularAreaHeranca(circulo.getRaio());



        String[] cidades = new String[20];
        Scanner scan = new Scanner(System.in);
        int contador = 0;
        while (true) {
            System.out.println("Digite 1 para adicionar sua cidade");
            System.out.println("Digite 2 para verificar uma cidade");
            System.out.println("Digite 3 para atualizar uma cidade");
            System.out.println("Digite 4 para excluir uma cidade");
            System.out.println("Digite 5 para listar todas as cidade");
            System.out.println("Digite 0 para encerrar o programa");
            int menu = scan.nextInt();
            boolean verificador = false;
            scan.nextLine();
            if (menu == 0) {
                System.out.println("O programa está sendo encerrado");
                break;
            } else if (menu == 1) {
                System.out.println("Digite a cidade que você quer adicionar");
                String cidadeAdicionada = scan.nextLine();
                cidades[contador] = cidadeAdicionada;
                contador++;
            } else if (menu == 2) {
                System.out.println("Digite a cidade que deseja verificar");
                String cidadeVerificada = scan.nextLine();
                for (int i = 0; i < cidades.length; i++) {
                    if (cidades[i] != null && cidades[i].equals(cidadeVerificada)) {
                        System.out.println("Cidade Existe");
                        verificador = true;
                    }
                }
                if (!verificador) {
                    System.out.println("Cidade Não Existe");
                }
            }else if (menu == 3) {
                System.out.println("Digite a cidade que deseja atualizar");
                String cidadeAtualizada = scan.nextLine();
                for (int i = 0; i < cidades.length; i++) {
                    if ((cidades[i] != null && cidades[i].equals(cidadeAtualizada))) {
                        System.out.println("Digite o novo nome");
                        verificador = true;
                        String cidadeAtualizadaVerdadeira = scan.nextLine();
                        cidades[i] = cidadeAtualizadaVerdadeira;
                        System.out.println("Cidade Atualizada com sucesso");
                    }
                }
                if (!verificador) {
                    System.out.println("Cidade Não Existe");
                }
            }else if (menu == 4) {
                System.out.println("Digite a cidade que deseja excluir");
                String CidadeExcluir = scan.nextLine();
                for (int i = 0; i < cidades.length; i++) {
                    if ((cidades[i] != null && cidades[i].equals(CidadeExcluir))) {
                        verificador = true;
                        cidades[i] = cidades[contador-1]; // substituo o valor deletado pelo último valor preenchido
                        cidades[contador-1] = null; // substituo o valor do ultimo preenchido por null
                        System.out.println("Cidade Excluída com sucesso"); // Contador == 4. Cidades[4] == null. contador-1 == 3. | cidades[3] = Cosmópolis | cidades [1] = cosmopolis | lista fica> campinas, cosmopolis, bertioga cvosmopolis
                        // cidades[contador-1] == cosmopolis == [i] == 3 | cidades[contador-1] = null | cosmopolis [3] = null | campinas, cosmopolis, bertioga, null
                    }
                } if (!verificador) {
                    System.out.println("Cidade Não Existe");
                }
            }else if (menu == 5) {
                for (int i = 0; i < cidades.length; i++) {
                    String cidade = cidades[i];
                    System.out.println(cidade);
                }
            };
         }
    }
}

/*
PessoaEncapsulamentoTeste pssoa = new PessoaEncapsulamentoTeste();
Scanner scan = new Scanner(System.in);
String nome = scan.nextLine();
        if (nome != null){
        pssoa.setNome(nome);
            System.out.println(pssoa.getNome());
        }
        if(pssoa.getNome().equals("Rodrigo")){
        System.out.println(pssoa.getNome());
        }
*/