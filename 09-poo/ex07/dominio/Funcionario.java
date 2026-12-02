package ex07.dominio;

public class Funcionario extends Pessoa {
    private String setor;
    private boolean trabalhando;

    public Funcionario(String nome, int idade, char sexo, String setor, boolean trabalhando) {
        super(nome, idade, sexo);
        this.setor = setor;
        this.trabalhando = trabalhando;
    }
    public void mudarTrabalho() {
        if (trabalhando) {
            this.trabalhando = false;
            System.out.println("Está trabalhando");
        } else {
            System.out.println("Não está trabalhando");
        }
    }

    public void imprime() {
        System.out.println("====FUNCIONÁRIO(A)====");
        imprimePessoa();
        System.out.println("Setor: " + getSetor());
        System.out.println("Trabalhando: " + getTrabalhando());
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public boolean getTrabalhando() {
        return trabalhando;
    }

    public void setTrabalhando(boolean trabalhando) {
        this.trabalhando = trabalhando;
    }
}
