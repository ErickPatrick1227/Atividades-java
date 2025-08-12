package agenda;

public class Contato {
    private String nome;
    private String telefone;
    private String email;
    private String numContato;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNumContato() {
        return numContato;
    }

    public void setNumContato(String numContato) {
        this.numContato = numContato;
    }

    public String obterInfo() {
        return "contato " + numContato +
                " Nome: " + nome +
                ", Telefone: " + telefone +
                ", Email: " + email;
    }
}
