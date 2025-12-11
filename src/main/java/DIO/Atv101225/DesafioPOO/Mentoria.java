package DIO.Atv101225.DesafioPOO;

import java.time.LocalDate;

public class Mentoria extends Conteudos {
    private LocalDate dataDaMentoria;

    public Mentoria() {
    }

    public LocalDate getDataDaMentoria() {
        return dataDaMentoria;
    }

    public void setDataDaMentoria(LocalDate dataDaMentoria) {
        this.dataDaMentoria = dataDaMentoria;
    }

    @Override
    public double calcularXp() {
        return XP_PADRAO + 20d;
    }
    @Override
    public String toString(){
        return "Mentoria " +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", dataDaMentoria=" + dataDaMentoria;
    }
}
