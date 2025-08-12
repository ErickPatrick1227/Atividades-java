package aula_Heranca;

public class Aluno extends Pessoa {

    private String curso;
    private double[] notas;

    public Aluno() {
        super();
    }

    public Aluno(String nome, String endereco, String telefone) {
        super(nome, endereco, telefone);
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double calcularMedia() {
        return 0;
    }

    public boolean verificarAprovado() {
        return true;
    }

    public String obterEtiquetaEndereco() {
        String s = "Endereço do Aluno: ";
        s += super.getEndereco();
        return s;
    }

    public String toString() {
        String s = "Aluno: " + getNome() + ", CPF:" + getCpf() + ", Telefone: " + getTelefone() + ", endereço: " + getEndereco() + ", Curso: " + getCurso() + "\n";
        for (int i = 0; i < notas.length; i++) {
            s += "Nota " + (i + 1) + ": " + notas[i] + " | ";
        }
        return s;
    }

//    @Override
//    public String toString() {
//        return "Aluno " +
//                "curso='" + curso + '\'' +
//                ", notas=" + Arrays.toString(notas);
//    }
}
