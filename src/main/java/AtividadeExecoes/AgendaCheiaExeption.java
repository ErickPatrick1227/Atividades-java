package AtividadeExecoes;

public class AgendaCheiaExeption extends Exception{
    public String getMessage() {
        return "Agenda já esta cheia, não é possível adicionar mais contatos.\n";
    }
}
