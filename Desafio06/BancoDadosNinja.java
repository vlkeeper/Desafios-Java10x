package Desafios.Desafio06;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

public class BancoDadosNinja extends Ninja implements MetodosNinja{

    LinkedList<Ninja> listDeNinjas = new LinkedList<>();
    Scanner entrada = new Scanner(System.in);

    @Override
    public void preencherDados(){
        listDeNinjas.add(new Ninja("Naruto Uzumaki", 17, Vilas.KONOHAGAKURE));
        listDeNinjas.add(new Ninja("Sasuke Uchiha", 17, Vilas.KONOHAGAKURE));
        listDeNinjas.add(new Ninja("Sakura Haruno", 17, Vilas.KONOHAGAKURE));
        listDeNinjas.add(new Ninja("Kakashi Hatake", 31, Vilas.KONOHAGAKURE));
        listDeNinjas.add(new Ninja("Gaara", 17, Vilas.SUNAGAKURE));
        listDeNinjas.add(new Ninja("Shikamaru Nara", 17, Vilas.KONOHAGAKURE));
        listDeNinjas.add(new Ninja("Temari", 18, Vilas.SUNAGAKURE));
    }

    @Override
    public void adicionar(){
        Ninja ninja = new Ninja();
        int i = 0;
        System.out.println("Digite o nome do Ninja: ");
        ninja.setNome(entrada.nextLine());
        System.out.println("Digite a idade do Ninja: ");
        ninja.setIdade(entrada.nextInt());
        entrada.nextLine();
        System.out.println("Qual é a vila do Ninja: ");
        for (Vilas nomeVila : Vilas.values()){
            i++;
            System.out.print(i + " - " + nomeVila + " ");
        }
        System.out.println();
        int opcaoVila;
        opcaoVila = entrada.nextInt();
        entrada.nextLine();
        switch (opcaoVila){
            case 1:
                ninja.setVila(Vilas.IWAGAKURE);
                break;
            case 2:
                ninja.setVila(Vilas.KIRIGAKURE);
                break;
            case 3:
                ninja.setVila(Vilas.KONOHAGAKURE);
                break;
            case 4:
                ninja.setVila(Vilas.KUMOGAKURE);
                break;
            case 5:
                ninja.setVila(Vilas.SUNAGAKURE);
                break;
            default:
                System.out.println("Opção Inválida!");
        }
        listDeNinjas.add(ninja);
    }

    @Override
    public void remover(){
        if(listDeNinjas.isEmpty()){
            System.out.println("Lista vazia!");
        }else{
            listDeNinjas.removeFirst();
            System.out.println("Lista após a remoção do primeiro elemento: ");
            for (Ninja itens : listDeNinjas) {
                System.out.println(itens);
            }
        }
    }

    @Override
    public void listar(){
        if(listDeNinjas.isEmpty()){
            System.out.println("Lista vazia!");
        }else{
            int opcaoLista = 0;
            System.out.println("\n===== Menu Lista =====");
            System.out.println("1. Listar por idade");
            System.out.println("2. Listar por nome");
            System.out.println("3. Listar por vila");
            System.out.print("Escolha uma opção: ");
            opcaoLista = entrada.nextInt();
            switch (opcaoLista){
                case 1:
                    listDeNinjas.sort(Comparator.comparing(Ninja::getIdade));
                    for (Ninja itens : listDeNinjas) {
                        System.out.println(itens);
                    }
                    break;
                case 2:
                    listDeNinjas.sort(Comparator.comparing(Ninja::getNome));
                    for (Ninja itens : listDeNinjas) {
                        System.out.println(itens);
                    }
                    break;
                case 3:
                    listDeNinjas.sort(Comparator.comparing(Ninja::getVila));
                    for (Ninja itens : listDeNinjas) {
                        System.out.println(itens);
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    @Override
    public void buscaNome(){
        String nomeBusca;
        boolean procurado = false;
        System.out.println("Digite o nome do Ninja que deseja encontrar: ");
        nomeBusca = entrada.nextLine();
        for (Ninja itens : listDeNinjas) {
            if (itens.getNome().equalsIgnoreCase(nomeBusca)){
                System.out.println(itens);
                procurado = true;
            }
        }
        if (!procurado){
            System.out.println("Ninja não encontrado!");
        }
    }

    public BancoDadosNinja() {
        super();
    }
}
