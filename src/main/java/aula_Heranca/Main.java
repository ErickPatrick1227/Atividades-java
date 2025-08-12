package aula_Heranca;

public class Main {
    public static void main(String[] args) {

        //Pessoa pessoa = new Pessoa(); //super classe
        Aluno aluno = new Aluno();
        Pessoa professor = new Professor();

        //pessoa.setEndereco("Rua A, 123");
        aluno.setCurso("Ciencia da computação");
        double[] notas = {10, 9.7, 8.1, 7};
        aluno.setNotas(notas);
        aluno.setEndereco("Rua B, 456");
        aluno.setNome("João da Silva");
        aluno.setTelefone("1234-5678");
        aluno.setCpf("123.456.789-00");

        professor.setEndereco("Rua C, 789");

        //System.out.println(pessoa.obterEtiquetaEndereco());


        System.out.println(aluno.obterEtiquetaEndereco());
        System.out.println(aluno);
        System.out.println(professor.obterEtiquetaEndereco());
    }
}
