package Desafios.Desafio06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        BancoDadosNinja banco = new BancoDadosNinja();
        int opcao = 0;
        banco.preencherDados();

        while(opcao != 5){
            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Remover Primeiro Ninja da Lista");
            System.out.println("3. Listar Ninjas");
            System.out.println("4. Buscar Ninja");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch(opcao){
                case 1:
                    banco.adicionar();
                    break;
                case 2:
                    banco.remover();
                    break;
                case 3:
                    banco.listar();
                    break;
                case 4:
                    banco.buscaNome();
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida");
            }
        }
        entrada.close();
    }
}
