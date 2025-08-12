package IMC;

import java.util.Scanner;

public class DadosPaciente {
    private String nome;
    private int idade;
    private double peso;
    private double altura;

    public void lerDados(Scanner ler) {

        System.out.println("informe seu nome: ");
        nome = ler.nextLine();

        System.out.println("Informe sua idade");
        idade = ler.nextInt();

        System.out.println("Informe seu peso");
        String inserirPeso = ler.next().replace(",", ".");
        peso = Double.parseDouble(inserirPeso);

        System.out.println("Informe sua altura");
        String entradaAltura = ler.next();
        ler.nextLine();

        if (entradaAltura.contains(".") || entradaAltura.contains(",")) {
            altura = Double.parseDouble(entradaAltura.replace(",", "."));
        } else {
            int alturaCm = Integer.parseInt(entradaAltura);
            altura = alturaCm / 100.0;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getPeso() {
        return peso;
    }

    public double getAltura() {
        return altura;
    }
}

