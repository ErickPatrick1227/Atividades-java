package excecao.UsandoThrows;

import java.util.Scanner;

public class Throws {
    public static void main(String[] args) {

        System.out.println("Digite um numero: ");
        try {
            double num = lerNum();
        }catch (Exception e){
            System.out.println("Entrada invalida, digite um n��mero v��lido.");
            e.printStackTrace();
        }

    }
    public static double lerNum() throws Exception {
        Scanner ler = new Scanner(System.in);
        double num = ler.nextDouble();
        return num;
    }
}
