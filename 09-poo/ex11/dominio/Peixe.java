package ex11.dominio;

import javax.crypto.spec.PSource;

public class Peixe extends Animal {
    private String corEscama;

    public Peixe(double peso, int idade, String membros, String corEscama) {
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
        System.out.println("Locomoção por meio das nadadeiras");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentam engolindo inteiro ou rasgam com dentes simples");
    }

    @Override
    public void emitirSom() {
        System.out.println("Emitem sons por meio estalos, beciga natatória ou fricção");
    }

    public void soltarBolha() {
        System.out.println("blub-blub");
    }

    public String getCorEscama() {
        return corEscama;
    }

    public void setCorEscama(String corEscama) {
        this.corEscama = corEscama;
    }
}

