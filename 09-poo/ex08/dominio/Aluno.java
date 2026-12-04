package ex08.dominio;

public class Aluno extends Pessoa {
    private int matricula;
    private String curso;

    public Aluno(String nome, int idade, char sexo, int matricula, String curso) {
        super(nome, idade, sexo);
        this.matricula = matricula;
        this.curso = curso;
    }

    public void pagarMensalidade() {
        System.out.println("Pagamento realizado da mensalidade");
        emitirComprovante();
    }

    public void emitirComprovante() {
        System.out.println("Comprovante emitido");
    }

    public void imprimeAluno() {
        System.out.println("====ALUNO(A)====");
        imprimePessoa();
        System.out.println("N° matrícula: " + getMatricula());
        System.out.println("Curso: " + getCurso());
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
