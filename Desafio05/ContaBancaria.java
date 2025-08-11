package Desafios.Desafio05;

public abstract class ContaBancaria implements Conta {

    Double saldo;
    String nome;

    @Override
    public void consultarSaldo() {
        System.out.println("=========================================");
        System.out.println(nome + ", seu saldo atual é de: $" + saldo);
    }

    @Override
    public abstract void depositar(double valor);

    @Override
    public abstract void depositar(double valor, double transferencia);

    public ContaBancaria() {
    }

    public ContaBancaria(Double saldo, String nome) {
        this.saldo = saldo;
        this.nome = nome;
    }
}
