package Atividades_DIO.Atv1_01122025;

public class MaquinaBanho {
    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet;

    public void takeAShower() {
        if (this.pet == null) {
            System.out.println("Coloque o pet na maquina para banho");
            return;
        }

        if (this.pet.isClean()) {
            System.out.println("O pet já está limpo.");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;
        pet.setClean(true);

        this.clean = false;
        System.out.println("O pet " + pet.getName() + " esta limpo");
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("A capacidade de agua da maquina esta no maximo");
            return;
        }
        water += 2;
    }

    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("A capacidade de Shampoo da maquina esta no maximo");
            return;
        }
        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("A maquina esta suja, limpe antes de colocar o proximo pet");
            return;
        }
        if (hasPet()) {
            System.out.println("O pet " + pet.getName() + " esta no banho");
            return;
        }
        this.pet = pet;
        System.out.println("Pet " + pet.getName() + " adicionado na maquina de banho.");
    }

    public void removePet() {
        this.clean = false;
        System.out.println("O pet foi removido da maquina de banho");
        this.pet = null;
    }

    public void wash() {
        if (this.water < 10 || this.shampoo < 2) {
            System.out.println("Nao ha recursos suficientes para limpar a maquina");
            System.out.println("Por favor, adicione mais agua e shampoo");
            return;
        }
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = true;
        System.out.println("A maquina foi limpa");
    }
}
