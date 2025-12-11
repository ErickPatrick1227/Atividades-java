package Atividades_DIO.Atv1_01122005;

import java.util.Scanner;

public class Main {
    private final static Scanner ler = new Scanner(System.in);
    private final static MaquinaBanho petMachine = new MaquinaBanho();

    public static void main(String[] args) {
        ler.useDelimiter("\\n");
        var opcao = -1;

        do {
            System.out.println("===Escolha uma opcao: ===");
            System.out.println("1 - Adicionar pet na maquina de banho");
            System.out.println("2 - Adicionar agua na maquina de banho");
            System.out.println("3 - Adicionar shampoo na maquina de banho");
            System.out.println("4 - Dar banho no pet");
            System.out.println("5 - Remover pet da maquina de banho");
            System.out.println("6 - Verificar niveis de agua e shampoo");
            System.out.println("7 - Verificar se ha um pet na maquina de banho");
            System.out.println("8 - Limpar a maquina de banho");
            System.out.println("0 - Sair");
            opcao = ler.nextInt();

            switch (opcao) {
                case 1:
                    setPetInMachine();
                    break;
                case 2:
                    addWaterInMachine();
                    break;
                case 3:
                    addShampooInMachine();
                    break;
                case 4:
                    petMachine.takeAShower();
                    break;
                case 5:
                    petMachine.removePet();
                    break;
                case 6:
                    verifyWaterAndShampoo();
                    break;
                case 7:
                    checkPetInMachine();
                    break;
                case 8:
                    petMachine.wash();
                    break;
                case 0:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }

        } while (true);
    }

    private static void addShampooInMachine() {
        System.out.println("Adicionando shampoo na maquina de banho...");
        petMachine.addShampoo();
    }

    private static void addWaterInMachine() {
        System.out.println("Adicionando agua na maquina de banho...");
        petMachine.addWater();
    }

    private static void verifyWaterAndShampoo() {
        var amout = petMachine.getWater();
        var shamp = petMachine.getShampoo();
        System.out.println("Nivel de agua: " + amout + "L");
        System.out.println("Nivel de shampoo: " + shamp + "L");
    }

    private static void checkPetInMachine() {
        var hasPet = petMachine.hasPet();
        System.out.println("Ha um pet na maquina de banho? " + (hasPet ? "Sim" : "Nao"));
    }

    public static void setPetInMachine() {
        String name = "";

        while (name == null || name.isEmpty()) {
            System.out.println("Digite o nome do pet:");
            name = ler.next();
        }
        var pet = new Pet(name);
        petMachine.setPet(pet);

    }
}
