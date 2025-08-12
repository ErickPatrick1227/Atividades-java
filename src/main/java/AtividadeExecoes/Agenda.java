package AtividadeExecoes;

public class Agenda {
    private Contato[] contatos;

    public Agenda() {
        this.contatos = new Contato[1];
    }

    public void adicionarContato(Contato c) throws AgendaCheiaExeption {
        boolean cheia = true;
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i] == null) {
                contatos[i] = c;
                cheia = false;
                break;
            }
        }
        if (cheia) {
            throw new AgendaCheiaExeption();
        }
    }

    public int consltarContatosPorNome(String nome) throws ContatoNaoExisteExeption {
        for (int i = 0; i < contatos.length; i++) {
            if (contatos[i] != null) {
                if (contatos[i].getNome().equalsIgnoreCase(nome)) {
                    return i;
                }
            }
        }
        throw new ContatoNaoExisteExeption(nome);
    }

    @Override
    public String toString() {
        String s = "Agenda:\n";
        for (Contato c : contatos) {
            if (c != null) {
                s += c.toString() + "\n";
            }
        }
        return s;
    }
}

