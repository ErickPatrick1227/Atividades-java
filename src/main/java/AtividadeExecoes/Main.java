package AtividadeExecoes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcao;

        while (true) {
            opcao = obeterOpcaoMenu(ler);

            switch (opcao) {
                case 1:
                    consultarContato(ler, agenda);
                    break;
                case 2:
                    adicionarContato(ler, agenda);
                    break;
                case 3:
                    System.out.println("Saindo do programa...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }
    }

    public static void consultarContato(Scanner ler, Agenda agenda) {
        String nomeContato = lerInformacaoString("Digite o nome do contato a ser pesquisado:", ler);
        try {
            if (agenda.consltarContatosPorNome(nomeContato) >= 0) {
                System.out.println("Contato existente na agenda");
            }
        } catch (ContatoNaoExisteExeption e) {
            System.out.println(e.getMessage());

        }
    }

    public static void adicionarContato(Scanner ler, Agenda agenda) {
        Contato c = new Contato();

        String nome = lerInformacaoString("Digite o nome do contato:", ler);
        c.setNome(nome);
        String telefones = lerInformacaoString("Digite os telefones do contato:", ler);
        c.setTelefones(telefones);
        String endereco = lerInformacaoString("Digite o endereço do contato:", ler);
        c.setEndereco(endereco);

        System.out.println("\nContato a ser adicionado:");
        System.out.println(c);

        try {
            agenda.adicionarContato(c);
            System.out.println("Contato adicionado com sucesso!\n");
        } catch (AgendaCheiaExeption e) {

            System.out.println("Agenda cheia, não foi possível adicionar o contato.\n");
            System.out.println(agenda);

            System.out.println(e.getMessage());

        }
    }

    public static String lerInformacaoString(String msg, Scanner ler) {

        System.out.println(msg);
        return ler.nextLine();
    }

    public static int obeterOpcaoMenu(Scanner ler) {

        boolean entradaValida = false;
        int opcao = 3;

        while (!entradaValida) {

            System.out.println("Escolha a opção desejada: ");
            System.out.println("1 - Consultar contato por nome");
            System.out.println("2 - Adicionar contato");
            System.out.println("3 - Sair");


            try {
                String entrada = ler.nextLine();
                opcao = Integer.parseInt(entrada);

                if (opcao != 1 && opcao != 2 && opcao != 3) {
                    throw new Exception("Entrada inválida");
                } else {
                    entradaValida = true;
                }

            } catch (Exception e) {
                System.out.println("Opção inválida. Digite um número entre 1 e 3.\n");
            }
        }
        return opcao;
    }
}