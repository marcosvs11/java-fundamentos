package ex08.dominio;

public class Bolsista extends Aluno {
    private double bolsa;

    public Bolsista(String nome, int idade, char sexo, int matricula, String curso, double bolsa) {
        super(nome, idade, sexo, matricula, curso);
        this.bolsa = bolsa;
    }

    public void renovarBolsa() {
        System.out.println("Bolsa renovada por 6 meses");
    }

    @Override
    public void pagarMensalidade() {
        System.out.println("Mensalidade gratuita");
        emitirComprovante();
    }

    @Override
    public void imprime() {
        super.imprime();
        System.out.printf("Bolsa: R$%.2f \n", getBolsa());
    }

    public double getBolsa() {
        return bolsa;
    }

    public void setBolsa(double bolsa) {
        this.bolsa = bolsa;
    }
}
