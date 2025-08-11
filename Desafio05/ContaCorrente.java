package Desafios.Desafio05;

public class ContaCorrente extends ContaBancaria{

    TipoConta tipo;

    @Override
    public void depositar(double valor) {
        System.out.println("Tipo de Conta: " + tipo);
        System.out.println("Valor Depositado: R$" + valor);
        saldo += (valor - (valor * 0.01));
        System.out.println("Seu saldo agora é de: R$" + saldo);
    }

    public void depositar(double valor, double transferencia) {
        System.out.println("Tipo de Conta: " + tipo);
        System.out.println("Valor Depositado: R$" + valor);
        saldo += (valor - (valor * 0.05));
        System.out.println("Seu saldo agora é de: R$" + saldo);
        System.out.println("Transferindo R$" + transferencia + " para a Conta Corrente");
        saldo -= transferencia;
        System.out.println("Seu saldo agora é de: R$" + saldo);
        System.out.println("=========================================");

    }

    public ContaCorrente() {
        super();
    }

    public ContaCorrente(Double saldo, String nome, TipoConta tipo) {
        super(saldo, nome);
        this.tipo = tipo;
    }
}
