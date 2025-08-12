package ContaBacaria;

public class ContaEspecial extends ContaBanco {
    private double limite;

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    @Override
    public String toString() {
        String s = "Detalhes da Conta Especial  :\n";
        s += "limite: " + limite + "\n";
        s += super.toString();
        return s;
    }

    public boolean sacar(double valor) {
        double saldoComLimite = this.getSaldo() + limite;
        if ((saldoComLimite - valor) >= 0) {
            this.setSaldo(this.getSaldo() - valor);
            return true;
        } else {
            return false;
        }
    }
}
