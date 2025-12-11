package HerancaPolimor.Atividade3;

public class RelogioBrasil extends Relogio {
    public RelogioBrasil(int hora, int minuto, int segundo) {
        super(hora, minuto, segundo);
    }

    @Override
    public void retornarHora() {
        System.out.println("Hora atual (Brasil): " + formatarHora());
    }
}