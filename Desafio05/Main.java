package Desafios.Desafio05;

public class Main {
    public static void main(String[] args) {

        ContaCorrente naruto = new ContaCorrente(1000.00, "Naruto", TipoConta.CORRENTE);
        ContaPoupanca sasuke = new ContaPoupanca(5000.00, "Sasuke", TipoConta.POUPANCA);

        naruto.consultarSaldo();
        naruto.depositar(200, 20);
        sasuke.consultarSaldo();
        sasuke.depositar(500, 100);
    }
}
