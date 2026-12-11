package ex12.test;

import ex12.dominio.Banana;
import ex12.dominio.Computador;
import ex12.dominio.Produto;
import ex12.servico.CalculadoraImpsoto;

public class ProdutoTest2 {
    static void main(String[] args) {
        Produto produto = new Computador("Asus Vivobook", 4500);
        System.out.println(produto.getNome());
        System.out.println(produto.getValor());
        System.out.println(produto.calcularImposto());
        System.out.println("=================================");
        Produto produto2 = new Banana("Maça", 33);
        System.out.println(produto2.getNome());
        System.out.println(produto2.getValor());
        System.out.println(produto2.calcularImposto());
    }
}
