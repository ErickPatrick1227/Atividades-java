package HerancaPolimor.Atividade1;

public class Gerente extends Pessoa {
    public Gerente(String email, String nome, String senha) {
        super(email, nome, senha, true);
    }

    public Gerente() {
        super( true);
    }
    public void gerarRelatorioFinaceiro(Atendente atendente){
     System.out.println("\nRelatório Financeiro do Atendente: " + atendente.getNome());
     System.out.println("Valor em caixa: R$ " + atendente.getValorCaixa());
     System.out.println("Relatório de vendas gerado com sucesso! " );
    }
    public void consultarvendas(Vendedor vendedor){
        System.out.println("Quantidade de vendas realizadas: " + vendedor.getQuantidaVendas());

    }
    @Override
    public void realizarLogin(String email, String senha){
        if(this.getEmail().equals(email) && this.getSenha().equals(senha)){
            System.out.println("Login realizado com sucesso! Bem vindo Gerente " + this.getNome());
        }else{
            System.out.println("Email ou senha incorretos!");
        }
    }

    @Override
    public String toString() {
        return "Gerente nome = " + this.getNome() +
                ", email = " + this.getEmail() +
                " admin = " + isAdmin();
    }
}
