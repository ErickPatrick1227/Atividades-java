package excecao.multiplosTryCatch;

public class Multiplos_T_C {
    public static void main(String[] args) {

        int[] numeros = {4, 8, 16, 32, 64, 128};
        int[] denominadores = {2, 0, 4, 8, 0};

        for (int i = 0; i < numeros.length; i++) {
            try {
                System.out.println(numeros[i] + "/" + denominadores[i] + "= " + (numeros[i] / denominadores[i]));
//            } catch (ArithmeticException e1) {
//                System.out.println("erro ao dividir por zero");
//               } catch (ArrayIndexOutOfBoundsException e2){
//                System.out.println("erro ao acessar o indice do vetor " + e2.getMessage());
//                }
//            } catch (Throwable e3) {
//                System.out.println("erro inesperado: " + e3.getMessage());
//            }
            } catch (ArithmeticException | ArrayIndexOutOfBoundsException e){
                System.out.println("aconteceu um erro: " + e.getMessage());
            }
        }

    }
}
