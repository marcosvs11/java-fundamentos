package ex11.dominio;

public class Tartaruga extends Reptil {
    public Tartaruga(double peso, int idade, String membros, String corEscama) {
        super(peso, idade, membros, corEscama);
    }

    @Override
    public void locomover() {
        System.out.println("Uma tartaruga utiliza as patas para locomover beeeem devagar");
    }
}
