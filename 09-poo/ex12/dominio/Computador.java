package ex12.dominio;

public class Computador extends Produto {
    public final static double IMPOSTO_PORCENTAGEM = 0.21;

    public Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando o imposto do computador...");
        return this.valor * IMPOSTO_PORCENTAGEM;
    }
}
