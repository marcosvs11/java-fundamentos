package ex11.dominio;

public class Reptil extends Animal {
    private String corEscama;

    public Reptil(double peso, int idade, String membros, String corEscama) {
        super(peso, idade, membros);
        this.corEscama = corEscama;
    }

    @Override
    public String toString() {
        return super.toString() +
            "; corEscama='" + corEscama + '\'' +
            '}';
    }

    @Override
    public void locomover() {
        System.out.println("Locomoção por meio de rastejamento");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentação por meio dos dentes para prender ou engolir");
    }

    @Override
    public void emitirSom() {
        System.out.println("A Maioria não emite som, mas os que emitem são por meio de sibilos, estalos ou ruídos graves");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}
