package ex11.dominio;

public class Mamifero extends Animal {
    private String corPelo;

    public Mamifero(double peso, int idade, String membros, String corPelo) {
        super(peso, idade, membros);
        this.corPelo = corPelo;
    }

    @Override
    public String toString() {
        return super.toString() +
            "; corPelo='" + corPelo + '\'' +
            '}';
    }

    @Override
    public void locomover() {
        System.out.println("Locomoção por meio dos membros sob o corpo");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentam por meio dos dentes para mastigar e os filhotes mamam leite");
    }

    @Override
    public void emitirSom() {
        System.out.println("Emitem sons pela laringe com pregas vocais");
    }

    public String getCorPelo() {
        return corPelo;
    }

    public void setCorPelo(String corPelo) {
        this.corPelo = corPelo;
    }
}
