package ex06.dominio;

public class Seminarios {
    private String titulo;
    private Estudantes[] estudantes;
    private Locais local;

    public Seminarios(String titulo) {
        this.titulo = titulo;
    }

    public Seminarios(String titulo, Estudantes[] estudantes) {
        this.titulo = titulo;
        this.estudantes = estudantes;
    }

    public Seminarios(String titulo, Estudantes[] estudantes, Locais local) {
        this.titulo = titulo;
        this.estudantes = estudantes;
        this.local = local;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setEstudantes(Estudantes[] estudantes) {
        this.estudantes = estudantes;
    }

    public Estudantes[] getEstudantes() {
        return estudantes;
    }

    public void setLocal(Locais local) {
        this.local = local;
    }

    public Locais getLocal() {
        return local;
    }
}
