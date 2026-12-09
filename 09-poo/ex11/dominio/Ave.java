package ex11.dominio;

public class Ave extends Animal {
    private String corPena;

    public Ave(double peso, int idade, String membros, String corPena) {
        super(peso, idade, membros);
        this.corPena = corPena;
    }

    @Override
    public String toString() {
        return super.toString() +
            "; corPena='" + corPena + '\'' +
            '}';
    }

    @Override
    public void locomover() {
        System.out.println("Locomoção por meio das asas e patas bípedes");
    }

    @Override
    public void alimentar() {
        System.out.println("Alimentação engolindo e triturando na moela");
    }

    @Override
    public void emitirSom() {
        System.out.println("Emitem sons por meio da siringe na base da traqueia");
    }

    public void fazerNinho() {
        System.out.println("Ninho feito com sucesso!");
    }

    public String getCorPena() {
        return corPena;
    }

    public void setCorPena(String corPena) {
        this.corPena = corPena;
    }
}
