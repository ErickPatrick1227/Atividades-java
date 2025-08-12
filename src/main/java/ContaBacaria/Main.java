package ContaBacaria;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao sistema de Conta Bacaria!");
        ContaBanco contaS = new ContaBanco();


        contaS.setNomeCliente("João da Silva");
        contaS.setNumeroConta("123456789");

        System.out.println(contaS);
        contaS.depositar(120);
        System.out.println("Saldo após depósito: R$ " + contaS.getSaldo());
        realizarSaque(contaS, 50);
        realizarSaque(contaS, 80);
        System.out.println(contaS);
        System.out.println("-----------------------------------");


        System.out.println("\nBem-vindo ao sistema de Conta Poupança!");
        ContaPoupanca contaPoupanca = new ContaPoupanca();


        contaPoupanca.setNomeCliente("João da Silva || Poupança");
        contaPoupanca.setNumeroConta("131313131231");
        contaPoupanca.setDiaRendimento(7);

        System.out.println(contaPoupanca);
        contaPoupanca.depositar(200);
        System.out.println("Saldo após depósito: R$ " + contaPoupanca.getSaldo());
        realizarSaque(contaPoupanca, 100);
        realizarSaque(contaPoupanca, 120);

        if (contaPoupanca.calcularNovoSaldo(0.5)) {
            System.out.println("Rendimento aplicado! Novo saldo: R$ " + contaPoupanca.getSaldo());
        } else {
            System.out.println("Hoje não é dia de rendimento. Saldo permanece: R$ " + contaPoupanca.getSaldo());
        }
        System.out.println(contaPoupanca);
        System.out.println("-----------------------------------");


        System.out.println("\nBem-vindo ao sistema de Conta Especial!");
        ContaEspecial contaEspecial = new ContaEspecial();


        contaEspecial.setNomeCliente("João da Silva || Especial");
        contaEspecial.setNumeroConta("131313131231");
        contaEspecial.setLimite(50);

        System.out.println(contaEspecial);
        contaEspecial.depositar(100);
        System.out.println("Saldo após depósito: R$ " + contaEspecial.getSaldo());
        realizarSaque(contaEspecial, 50);
        realizarSaque(contaEspecial, 70);
        realizarSaque(contaEspecial, 800);
        System.out.println(contaEspecial);
        System.out.println("-----------------------------------");


    }

    private static void realizarSaque(ContaBanco conta, double valor) {
        if (conta.sacar(valor)) {
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!" + " Saldo atual: R$ " + conta.getSaldo());
        } else {
            System.out.println("Saque de R$ " + valor + " não realizado. Verifique o saldo ou o valor." + " Saldo atual: R$ " + conta.getSaldo());
        }
    }
}
