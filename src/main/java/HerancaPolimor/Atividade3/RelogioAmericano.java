package HerancaPolimor.Atividade3;

public class RelogioAmericano extends Relogio {
    public RelogioAmericano(int hora, int minuto, int segundo) {
        super(hora, minuto, segundo);
    }

    @Override
    public void retornarHora() {
        String sufixo = (getHora() >= 12) ? "PM" : "AM";
        int horaFormatada = getHora() % 12;
        if (horaFormatada == 0) {
            horaFormatada = 12;
        }
        System.out.println("Hora atual (EUA): " + horaFormatada + ":" + getMinuto() + ":" + getSegundo() + " " + sufixo);
    }
}