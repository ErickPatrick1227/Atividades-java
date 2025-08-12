package agenda;

import java.util.Scanner;

public class Teste {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Digite o nome da agenda:");
        String nomeAgenda = scan.nextLine();

        Agenda agenda = new Agenda(nomeAgenda);

        Contato[] contatos = new Contato[3];
        for (int i = 0; i < contatos.length; i++) {
            contatos[i] = new Contato();

            contatos[i].setNumContato(String.valueOf(i + 1));
            System.out.println("Digite o nome do contato " + (i + 1) + ":");
            contatos[i].setNome(scan.nextLine());

            System.out.println("Digite o telefone do contato " + (i + 1) + ":");
            contatos[i].setTelefone(scan.nextLine());

            System.out.println("Digite o email do contato " + (i + 1) + ":");
            contatos[i].setEmail(scan.nextLine());
        }
        agenda.setContatos(contatos);

        if (agenda != null) {
            System.out.println(agenda.obterInfo());
        }
    }
}
