package HerancaPolimor.Atividade1;

public class Pessoa {
    private String nome;
    private String email;
    private String senha;
    private boolean admin;

    public Pessoa(String email, String nome, String senha, boolean admin) {
        this.email = email;
        this.nome = nome;
        this.senha = senha;
        this.admin = admin;
    }

    public Pessoa() {
    }

    public Pessoa(boolean admin) {
        this.admin = admin;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
    public boolean isAdmin() {
        return admin;
    }
    public void setAdmin(boolean admin) {
        this.admin = admin;
    }


    public void realizarLogin(String email, String senha){
        if(this.getEmail().equals(email) && this.getSenha().equals(senha)){
            System.out.println("Login realizado com sucesso!");
        }else{
            System.out.println("Email ou senha incorretos!");
        }
    }

    public void realizarLogout(){
        System.out.println("Logout realizado com sucesso!");
    }
    public void alterDados(String nome, String email){
        this.setNome(nome);
        this.setEmail(email);
    }
    public void alterarSenha(String senhaAntiga, String senhaNova){
        if(this.getSenha().equals(senhaAntiga)){
            this.setSenha(senhaNova);
            System.out.println("Senha alterada com sucesso!");
        }else{
            System.out.println("Senha antiga incorreta!");
        }
    }

    @Override
    public String toString() {
        return "Pessoa" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                ", senha='" + senha + '\'' +
                ", admin=" + admin;
    }

}
