package ex12.test;

import ex12.dominio.Banana;
import ex12.dominio.Computador;
import ex12.dominio.Produto;
import ex12.servico.CalculadoraImpsoto;

public class ProdutoTest3 {
    static void main(String[] args) {
        Produto produto = new Computador("Asus Vivobook", 4500);
        Banana banana = new Banana("Banana Maça", 33);
        banana.setDataValidade("25/12/2026");

        CalculadoraImpsoto.CalcularImposto(banana);
        CalculadoraImpsoto.CalcularImposto(produto);


    }
}
