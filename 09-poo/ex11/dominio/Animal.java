package ex11.dominio;

public abstract class Animal {
    protected double peso;
    protected int idade;
    protected String membros;

    public Animal(double peso, int idade, String membros) {
        this.peso = peso;
        this.membros = membros;
        this.idade = idade;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {" +
            "peso=" + peso + "kg" +
            "; idade=" + idade + " anos" +
            "; membros='" + membros + '\'';
    }

    public abstract void locomover();

    public abstract void alimentar();

    public abstract void emitirSom();

    public void imprime() {
        locomover();
        alimentar();
        emitirSom();
        System.out.println("============================");
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getMembros() {
        return membros;
    }

    public void setMembros(String membros) {
        this.membros = membros;
    }
}
