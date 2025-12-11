package DIO.Atv101225.atv1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.println("INFORME A OPERAÇÃO DESEJADA: (1) SOMA (2) SUBTRAÇÃO");
        var operationOption = ler.nextInt();

         while (operationOption > 2 || operationOption < 1){
             System.out.println("Escolha a operação desejada: (1) SOMA (2) SUBTRAÇÃO");
             operationOption = ler.nextInt();
         }
         var selectedOption = Operation.values()[operationOption - 1];
        System.out.println("Informe os numeros que serao usados seprados por virgula:(ex: 1,2) ");
        var numbers = ler.next();
        var numberArray = Arrays.stream(numbers.split(","))
                .mapToLong(Long::parseLong)
                .toArray();
        var result = selectedOption.getCalculate().exec(numberArray);
        var operationToShow = numbers.replaceAll("," , selectedOption.getSymbol());
        System.out.printf("O resultado da operação é: %s = %s\n  ", operationToShow, result);
        ler.close();
    }

}
