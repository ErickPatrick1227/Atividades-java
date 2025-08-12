package agenda;

public class Agenda {
    private String nomeAgenda;
    private Contato[] contatos;

    public Contato[] getContatos() {
        return contatos;
    }

    public void setContatos(Contato[] contatos) {
        this.contatos = contatos;
    }

    public Agenda(String nomeAgenda) {
        this.nomeAgenda = nomeAgenda;
    }

    public Agenda() {

    }

    public String getNome() {
        return nomeAgenda;
    }

    public void setNome(String nomeAgenda) {
        this.nomeAgenda = nomeAgenda;
    }

    public String obterInfo() {
        String info = "Nome da agenda: " + nomeAgenda;
        if (contatos != null) {
            for (Contato contato : contatos) {
                info += "\n" + contato.obterInfo();
            }
        }

        return info;
    }
}
