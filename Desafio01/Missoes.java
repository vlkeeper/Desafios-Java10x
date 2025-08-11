package Desafios.Desafio01;

public class Missoes {
    public static void main(String[] args) {

        String nomeNinja1 = "Naruto";
        short idadeNinja1 = 13;
        String nomeNinja2 = "Sasuke";
        short idadeNinja2 = 15;
        String nomeNinja3 = "Sakura";
        short idadeNinja3 = 14;

        String nomeMissao1 = "Cozinhar Macarrão";
        char nivelMissao1 = 'D';
        String statusMissao1;
        String nomeMissao2 = "Subir o Morro de Konoha";
        char nivelMissao2 = 'B';
        String statusMissao2;
        String nomeMissao3 = "Tankar o Bostil";
        char nivelMissao3 = 'S';
        String statusMissao3;

        System.out.println("Ninja 01");
        System.out.println("Nome = " + nomeNinja1);
        System.out.println("Idade = " + idadeNinja1);
        System.out.println("Missão = " + nomeMissao1);
        System.out.println("Nível da Missão = " + nivelMissao1);

        if (idadeNinja1 >= 15){
            statusMissao1 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao1);
        }else if (idadeNinja1 < 15 && (nivelMissao1 == 'C' || nivelMissao1 == 'D')){
            statusMissao1 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao1);
        } else {
            statusMissao1 = "Não Concluída";
            System.out.println("Status da Missão = " + statusMissao1);
        }

        System.out.println();
        System.out.println("Ninja 02");
        System.out.println("Nome = " + nomeNinja2);
        System.out.println("Idade = " + idadeNinja2);
        System.out.println("Missão = " + nomeMissao2);
        System.out.println("Nível da Missão = " + nivelMissao2);

        if (idadeNinja2 >= 15){
            statusMissao2 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao2);
        } else if (idadeNinja2 < 15 && (nivelMissao2 == 'C' || nivelMissao2 == 'D')){
            statusMissao2 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao2);
        } else {
            statusMissao2 = "Não Concluída";
            System.out.println("Status da Missao = " + statusMissao2);
        }

        System.out.println();
        System.out.println("Ninja 03");
        System.out.println("Nome = " + nomeNinja3);
        System.out.println("Idade = " + idadeNinja3);
        System.out.println("Missão = " + nomeMissao3);
        System.out.println("Nível da Missão = " + nivelMissao3);

        if (idadeNinja3 >= 15){
            statusMissao3 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao3);
        } else if (idadeNinja3 < 15 && (nivelMissao3 == 'C' || nivelMissao3 == 'D')){
            statusMissao3 = "Concluída";
            System.out.println("Status da Missão = " + statusMissao3);
        } else {
            statusMissao3 = "Não Concluída";
            System.out.println("Status da Missao = " + statusMissao3);
        }
    }
}
