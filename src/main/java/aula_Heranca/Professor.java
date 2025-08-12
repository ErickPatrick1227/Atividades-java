package aula_Heranca;

public class Professor extends Pessoa {

    private double salario;
    private String nomeCurso;


    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    double calcularSalarioLiquido() {
        return 0;
    }

    public String obterEtiquetaEndereco() {
        String s = "Endereço do Professor: ";
        s += super.getEndereco();
        return s;
    }

    public String toString() {
        return "Aluno " + getNome() + ", endereco=" + getEndereco()
                + ", telefone=" + getTelefone() + ", cpf=" + getCpf() + " \n";
    }
}
