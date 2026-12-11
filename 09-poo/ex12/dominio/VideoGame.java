package ex12.dominio;

public class VideoGame extends Produto {
    public final static double IMPOSTO_PORCENTAGEM = 0.15;

    public VideoGame(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        return this.valor * IMPOSTO_PORCENTAGEM;
    }
}
