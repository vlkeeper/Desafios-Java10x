package Desafios.Desafio04;

public class Main {
    public static void main(String[] args) {
        NinjaBasico naruto = new NinjaBasico("Naruto", 15, TipoHabilidade.NINJUTSU);
        NinjaAvancado sasuke = new NinjaAvancado("Sasuke", 17, TipoHabilidade.GENJUTSU, "Sharingan");

        naruto.mostrarInformacoes();
        naruto.executarHabilidade();

        sasuke.mostrarInformacoes();
        sasuke.executarHabilidade();
    }
}
