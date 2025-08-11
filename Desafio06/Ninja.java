package Desafios.Desafio06;

public class Ninja {
    private String nome;
    private int idade;
    private Vilas vila;

    @Override
    public String toString(){
        return "Nome: " + getNome() + " | Idade: " + getIdade() + " | Vila: " + getVila();
    }

    public Ninja() {
    }

    public Ninja(String nome, int idade, Vilas vila) {
        this.nome = nome;
        this.idade = idade;
        this.vila = vila;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Vilas getVila() {
        return vila;
    }

    public void setVila(Vilas vila) {
        this.vila = vila;
    }
}
