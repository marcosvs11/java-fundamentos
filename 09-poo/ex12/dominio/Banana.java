package ex12.dominio;

public class Banana extends Produto {
    public final static double IMPOSTO_PORCENTAGEM = 0.08;
    private String dataValidade;

    public Banana(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando imposto da banana...");
        return this.valor * IMPOSTO_PORCENTAGEM;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }
}
