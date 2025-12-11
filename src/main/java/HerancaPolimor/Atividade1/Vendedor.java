package HerancaPolimor.Atividade1;

public class Vendedor extends Pessoa{
    private int quantidaVendas;

    public Vendedor(String email, String nome, String senha, int quantidaVendas) {
        super(email, nome, senha, false);
        this.quantidaVendas = quantidaVendas;
    }

    public Vendedor() {
        super(false);
    }

 public void realizarVenda(){
        this.quantidaVendas += 1;
    }
    public void consultarvendas(){
     System.out.println("Quantidade de vendas realizadas: " + this.quantidaVendas);
    }
    public int getQuantidaVendas() {
        return quantidaVendas;
    }

    public void setQuantidaVendas(int quantidaVendas) {
        this.quantidaVendas = quantidaVendas;
    }
    @Override
    public void realizarLogin(String email, String senha){
        if(this.getEmail().equals(email) && this.getSenha().equals(senha)){
            System.out.println("Login realizado com sucesso! Bem vindo Vendedor " + this.getNome());
        }else{
            System.out.println("Email ou senha incorretos!");
        }
    }

    @Override
    public String toString(){
        return "Vendedor  nome = " + this.getNome() +
                ", email = " + this.getEmail() +
                ", quantidaVendas = " + this.quantidaVendas +
                " admin =" + isAdmin();
    }

}
