package AtividadeExecoes;

public class ContatoNaoExisteExeption extends Exception{
    private String nomeContato;

   public ContatoNaoExisteExeption(String nomeContato) {
        this.nomeContato = nomeContato;
    }

    @Override
    public String getMessage() {
        return "O contato '" + nomeContato + "' não existe na agenda.\n";
    }
}
