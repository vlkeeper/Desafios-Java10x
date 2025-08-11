package Desafios.Desafio04;

public class NinjaAvancado extends NinjaBasico{
    String especialidade;

    public NinjaAvancado() {
        super();
    }

    public NinjaAvancado(String nome, int idade, TipoHabilidade habilidade, String especialidade) {
        super(nome, idade, habilidade);
        this.especialidade = especialidade;
    }

    @Override
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Especialidade: " + especialidade);
    }
}
