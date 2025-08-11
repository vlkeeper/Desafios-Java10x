package Desafios.Desafio05;

public class ContaPoupanca extends ContaBancaria{

    TipoConta tipo;

    @Override
    public void depositar(double valor) {
        System.out.println("Tipo de Conta: " + tipo);
        System.out.println("Valor Depositado: R$" + valor);
        saldo += (valor - (valor * 0.05));
        System.out.println("Seu saldo agora é de: R$" + saldo);
        System.out.println("=========================================");
    }

    public void depositar(double valor, double transferencia) {
        System.out.println("Tipo de Conta: " + tipo);
        System.out.println("Valor Depositado: R$" + valor);
        saldo += (valor - (valor * 0.05));
        System.out.println("Seu saldo agora é de: R$" + saldo);
        System.out.println("Transferindo R$" + transferencia + " para a Conta Poupança");
        saldo -= transferencia;
        System.out.println("Seu saldo agora é de: R$" + saldo);
        System.out.println("=========================================");
    }

    public ContaPoupanca() {
        super();
    }

    public ContaPoupanca(Double saldo, String nome, TipoConta tipo) {
        super(saldo, nome);
        this.tipo = tipo;
    }
}
