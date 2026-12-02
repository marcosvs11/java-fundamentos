package ex07.dominio;

public class Professor extends Pessoa {
    private String especialidade;
    private double salario;

    public Professor(String nome, int idade, char sexo, String especialidade, double salario) {
        super(nome, idade, sexo);
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void receberAumento(double valorAumento) {
        this.salario += valorAumento;
    }
    public void imprime() {
        System.out.println("====PROFESSOR(A)====");
        imprimePessoa();
        System.out.println("Especialidade: " + getEspecialidade());
        System.out.printf("Salário: R$%.2f \n", getSalario());
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
