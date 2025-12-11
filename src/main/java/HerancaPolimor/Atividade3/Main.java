package HerancaPolimor.Atividade3;

public class Main {
    public static void main(String[] args) {
        Relogio relogioBrasil = new RelogioBrasil(14, 30, 45);
        Relogio relogioAmericano = new RelogioAmericano(14, 30, 45);

        relogioBrasil.retornarHora();
        relogioAmericano.retornarHora();
    }
}