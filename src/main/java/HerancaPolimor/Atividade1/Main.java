package HerancaPolimor.Atividade1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Sistema de Gestão de Vendas");

        System.out.println("\n--- Criando um Gerente ---");
        Gerente gerente = new Gerente("cobal@email.com", "Antonio Cobal", "admin123");
        System.out.println(gerente.toString());
        gerente.realizarLogin( "cobal@email.com", "admin123");
        gerente.alterarSenha("admin123", "novaSenha123");


        System.out.println("\n--- Criando um Vendedor ---");
        Vendedor vendedor = new Vendedor();
        vendedor.setNome("Ana Silva");
        vendedor.setEmail("ana@gmail.com");
        vendedor.setQuantidaVendas(200);
        vendedor.setSenha("vendedor123");
        System.out.println(vendedor.toString());
        vendedor.realizarLogin("ana@com", "vendedor123");  // erro para o login
        vendedor.realizarVenda();
        vendedor.consultarvendas();
        vendedor.realizarLogout();


        System.out.println("\n--- Criando um Atendente ---");
        Atendente atendente = new Atendente();
        atendente.setNome("Carlos Souza");
        atendente.setEmail("adk@jnaid");
        atendente.setValorCaixa(500.0);
        atendente.setSenha("atendente123");
        System.out.println(atendente.toString());
        atendente.realizarLogin("adk@jnaid", "atendente123");
        atendente.receberPagamento(150.0);
        System.out.println("Valor em caixa após pagamento: R$ " + atendente.getValorCaixa());
        atendente.fecharCaixa();
        atendente.realizarLogout();

        gerente.gerarRelatorioFinaceiro(atendente);
        gerente.consultarvendas(vendedor);
        gerente.realizarLogout();
    }
}