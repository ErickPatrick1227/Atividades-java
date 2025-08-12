package IMC;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean continuar = true;
        Scanner ler = new Scanner(System.in);
        String resposta;

        while (continuar) {

            DadosPaciente paciente = new DadosPaciente();
            paciente.lerDados(ler);
            double imc = CalculoImc.calcularImc(paciente.getPeso(), paciente.getAltura());
            String classificacao = CalculoImc.classificarImc(imc);

            System.out.println("=====RESULTADO=====");
            System.out.println("Nome: " + paciente.getNome());
            System.out.println("Idade: " + paciente.getIdade());
            System.out.println("Peso: " + paciente.getPeso() + " kg");
            System.out.println("Altura: " + paciente.getAltura() + " m");
            System.out.printf("IMC: %.2f%n", imc);
            System.out.println("Classificação: " + classificacao);
            System.out.println("===================");

            do {
                System.out.println("Deseja calcular novamente? (S/N)");
                resposta = ler.nextLine();

                if (!resposta.equalsIgnoreCase("S") && !resposta.equalsIgnoreCase("N")) {
                    System.out.println("Opção inválida. Por favor, digite S ou N.");
                }
            }
            while (!resposta.equalsIgnoreCase("S") && !resposta.equalsIgnoreCase("N"));
        }
        ler.close();
    }
}