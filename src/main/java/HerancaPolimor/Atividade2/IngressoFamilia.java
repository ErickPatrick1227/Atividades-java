package HerancaPolimor.Atividade2;

public class IngressoFamilia extends Ingressos {
    private int numeroDePessoas;
    private double precoSemDesconto, desconto;

    public IngressoFamilia(double preco, String nomeFilme, boolean dublado, int numeroDePessoas) {
        super(preco, nomeFilme, dublado);
        this.numeroDePessoas = numeroDePessoas;
        setTipo("Ingresso Familia");

        precoSemDesconto = preco * numeroDePessoas;
    }

    public int getNumeroDePessoas() {
        return numeroDePessoas;
    }

    public void setNumeroDePessoas(int numeroDePessoas) {
        this.numeroDePessoas = numeroDePessoas;
    }

    public void IngressoDesconto() {
        if (numeroDePessoas >= 3) {
            desconto = precoSemDesconto * 0.95;
            setPreco(desconto);
        } else {
            System.out.println("Número de pessoas insuficiente para desconto.");
            setPreco(precoSemDesconto); // Mantém o preço sem desconto
        }
    }

    @Override
    public String toString() {
        return "\nTipo: " + getTipo() +
                "\nNome do Filme: " + getNomeFilme() +
                "\nDublado: " + (isDublado() ? "Sim" : "Não") +
                "\nNúmero de Pessoas: " + numeroDePessoas +
                "\nPreço Total sem Desconto: R$ " + String.format("%.2f", precoSemDesconto) +
                "\nPreço Total com Desconto: R$ " + String.format("%.2f", desconto);
    }
}
