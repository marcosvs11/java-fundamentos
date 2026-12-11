package ex12.servico;

import ex12.dominio.Banana;
import ex12.dominio.Computador;
import ex12.dominio.Produto;

public class CalculadoraImpsoto {
    public static void CalcularImposto(Produto produto) {
        System.out.println("====================================");
        System.out.println("        Relatório de Imposto");
        System.out.println("====================================");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: " + produto.getNome());
        System.out.printf("Valor produto: R$%.2f\n", produto.getValor());
        System.out.printf("Valor imposto: R$%.2f\n", imposto);
        if (produto instanceof Banana) {
            Banana banana = (Banana) produto;
            System.out.println("Validade: "  + banana.getDataValidade());
        }
    }
}

