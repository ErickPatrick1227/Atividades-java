package excecao.finallyTeste;

public class Finally {
    public static void main(String[] args) {

        int[] numeros = {4, 8, 16, 32, 64, 128};
        int[] denominadores = {2, 0, 4, 8, 0};

        for (int i = 0; i < numeros.length; i++) {
            try {
                System.out.println(numeros[i] + "/" + denominadores[i] + "= " + (numeros[i] / denominadores[i]));
            } catch (ArithmeticException e1) {
                System.out.println("erro ao dividir por zero");
            } catch (ArrayIndexOutOfBoundsException e2) {
                System.out.println("erro ao acessar o indice do vetor " + e2.getMessage());
            } finally {
                System.out.println(" essa linha sera executada independente de erro ou nao");
            }
        }
    }
}
