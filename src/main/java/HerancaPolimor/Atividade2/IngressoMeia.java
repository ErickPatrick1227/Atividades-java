package HerancaPolimor.Atividade2;

public class IngressoMeia extends Ingressos {
    private double precoSemDesconto, precoComDesconto;
    public IngressoMeia(double preco, String nomeFilme, boolean dublado) {
        super(preco, nomeFilme, dublado);
        setTipo("Meia-entrada");
        precoSemDesconto = preco;
    }

    public void aplicarDesconto() {
        precoComDesconto = getPreco() / 2;
        setPreco(precoComDesconto);
    }
    @Override
    public String toString() {
        return "\nTipo: " + getTipo() +
                "\nNome do Filme: " + getNomeFilme() +
                "\nDublado: " + (isDublado() ? "Sim" : "Não") +
                "\nPreço Total sem Desconto: R$ " + String.format("%.2f", precoSemDesconto) +
                "\nPreço Total com Desconto: R$ " + String.format("%.2f", precoComDesconto);
    }
}
