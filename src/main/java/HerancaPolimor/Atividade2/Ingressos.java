package HerancaPolimor.Atividade2;

public class Ingressos {
    private double preco = 30.0;
    private String tipo;
    private String nomeFilme;
    private boolean dublado;
    private double semDesconto;

    public Ingressos(double preco, String nomeFilme, boolean dublado) {
        this.preco = preco;
        this.nomeFilme = nomeFilme;
        this.dublado = dublado;
    }

    public Ingressos() {
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public void setNomeFilme(String nomeFilme) {
        this.nomeFilme = nomeFilme;
    }

    public boolean isDublado() {
        return dublado;
    }

    public void setDublado(boolean dublado) {
        this.dublado = dublado;
    }

    public double getSemDesconto() {
        return semDesconto;
    }

    public void setSemDesconto(double semDesconto) {
        this.semDesconto = semDesconto;
    }
}
