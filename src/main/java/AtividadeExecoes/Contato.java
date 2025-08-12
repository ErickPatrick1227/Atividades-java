package AtividadeExecoes;

public class Contato {
    private String nome;
    private String telefones;
    private String endereco;
    private int id;
    private static int contador = 0;

    public Contato() {
        contador++;
        id = contador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefones() {
        return telefones;
    }

    public void setTelefones(String telefones) {
        this.telefones = telefones;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        String s = "Contato ";
                s += "id: " + id;
                s += ", nome='" + nome + '\'';
                s += ", telefones='" + telefones + '\'';
                s += ", endereco='" + endereco + '\'';

                return s;
    }
}
