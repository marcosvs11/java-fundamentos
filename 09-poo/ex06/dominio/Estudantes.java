package ex06.dominio;

public class Estudantes {
    private String nome;
    private int idade;
    private Seminarios seminario;

    public Estudantes(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Estudantes(String nome, int idade, Seminarios seminario) {
        this.nome = nome;
        this.idade = idade;
        this.seminario = seminario;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
    public int getIdade() {
        return idade;
    }

    public void setSeminario(Seminarios seminario) {
        this.seminario = seminario;
    }

    public Seminarios getSeminario() {
        return seminario;
    }
}
