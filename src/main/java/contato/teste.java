package contato;

import contato.componentes.Endereco;
import contato.componentes.Telefone;

public class teste {
    public static void main(String[] args) {


        Contato contato = new Contato();

        contato.setNome("João");

        Telefone telefone = new Telefone();
        telefone.setTipo("Celular");
        telefone.setNumero("11987654321");
        telefone.setDdd("11");


        Telefone telefone2 = new Telefone();
        telefone2.setTipo("Fixo");
        telefone2.setNumero("1134567890");
        telefone2.setDdd("91");


        // Adicionando telefones ao array
        Telefone[] telefones = new Telefone[2];
        telefones[0] = telefone;
        telefones[1] = telefone2;

        Endereco ende = new Endereco();
        ende.setNome_da_rua("Rua das Flores");
        ende.setNumero("123");
        ende.setCidade("São Paulo");
        ende.setEstado("SP");
        ende.setCep("01234-567");


        // Definindo os telefones e o endereço no contato
        contato.setTelefones(telefones);
        //contato.setTelefone(telefone);
        contato.setEndereco(ende);

        System.out.println("Nome: " + contato.getNome());

//        if (contato.getTelefone() != null) {
//            System.out.println("telefone: (" + contato.getTelefone().getDdd() + ") " + contato.getTelefone().getTipo() + ": " + contato.getTelefone().getNumero());
//        } else {
//            System.out.println("Telefone não disponível.");
//        }

        if (contato.getEndereco() != null) {
            System.out.println("Endereço: " + contato.getEndereco().getNome_da_rua() + ", " + contato.getEndereco().getCidade());
        } else {
            System.out.println("Endereço não disponível.");
        }

        if (contato.getTelefones() != null) {
            for (Telefone tel : contato.getTelefones()) {
                System.out.println("Telefone: " + tel.getTipo() + " (" + tel.getDdd() + ") " + tel.getNumero());
            }
        } else {
            System.out.println("Telefones não disponíveis.");
        }
    }
}
