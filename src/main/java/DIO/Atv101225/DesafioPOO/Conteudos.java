package DIO.Atv101225.DesafioPOO;

public abstract class Conteudos {
   protected static final double XP_PADRAO = 10d;

   private String titulo;
   private String descricao;

   public abstract double calcularXp();

    public Conteudos() {
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
