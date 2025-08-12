package contato.componentes;

public class Endereco {
    private String nome_da_rua;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;

    public String getNome_da_rua() {
        return nome_da_rua;
    }

    public void setNome_da_rua(String nome_da_rua) {
        this.nome_da_rua = nome_da_rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
}
