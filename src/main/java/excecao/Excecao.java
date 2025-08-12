package excecao;

public class Excecao {
    public static void main(String[] args) {


        try {

            int[] vetor = new int[4];

            System.out.println("Antes da exception");

            vetor[4] = 1;

            System.out.println("sera impresso");

            System.out.println("Nao sera exibido");
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("\ntratando a exception");
            System.out.println("Erro ao acessar o indice do vetor: " + exception.getMessage());
        }
        System.out.println("\nSera impresso apos o tratamento da exception");
    }
}
