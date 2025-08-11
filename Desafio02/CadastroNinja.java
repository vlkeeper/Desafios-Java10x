package Desafios.Desafio02;

import java.util.Scanner;

public class CadastroNinja {
    public static void main(String[] args) {
        String[] nomeNinja = new String[100];
        Scanner entrada = new Scanner(System.in);
        int opcao;
        int i;

        do {
            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    i = 0;
                    while (i < nomeNinja.length) {
                        if (nomeNinja[i] == null) {
                            System.out.println("Escreva o nome do ninja: ");
                            nomeNinja[i] = entrada.nextLine();
                            System.out.println("Ninja cadastrado com sucesso!");
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i == nomeNinja.length) {
                        System.out.println("Vila Lotada!");
                    }
                    break;
                case 2:
                    if (nomeNinja[0] == null){
                        System.out.println("Nenhum ninja cadastrado!");
                        break;
                    }
                    for (i = 0; i < nomeNinja.length; i++) {
                        if (nomeNinja[i] == null){
                            break;
                        }else{
                            System.out.println(nomeNinja[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);
        entrada.close();
    }
}