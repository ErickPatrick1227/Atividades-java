package HerancaPolimor.Atividade1;

public class Atendente extends Pessoa{
    private double valorCaixa;
    public Atendente(String email, String nome, String senha, double valorCaixa) {
        super(email, nome, senha, false);
        this.valorCaixa = valorCaixa;
    }
    public Atendente() {
        super(true);
    }

    public double getValorCaixa() {
        return valorCaixa;
    }

    public void setValorCaixa(double valorCaixa) {
        this.valorCaixa = valorCaixa;
    }

    public void receberPagamento(double valorCaixa){
        this.valorCaixa += valorCaixa;
    }
    public void fecharCaixa(){
        this.valorCaixa = 0;
        System.out.println("Caixa fechado com sucesso!");
    }
@Override
    public void realizarLogin(String email, String senha){
        if(this.getEmail().equals(email) && this.getSenha().equals(senha)){
            System.out.println("Login realizado com sucesso! Bem vindo Atendente " + this.getNome());
        }else{
            System.out.println("Email ou senha incorretos!");
        }
    }

    @Override
    public String toString() {
        return "Atendente" + "nome = " + getNome() +
                ", email=" + this.getEmail() +
                " valorCaixa=" + valorCaixa +
                "ADMIN = " + isAdmin();
    }
}
