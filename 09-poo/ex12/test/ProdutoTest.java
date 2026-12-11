package ex12.test;

import ex12.dominio.Banana;
import ex12.dominio.Computador;
import ex12.dominio.VideoGame;
import ex12.servico.CalculadoraImpsoto;

public class ProdutoTest {
    static void main(String[] args) {
        Computador computador = new Computador("Mac M2", 12000);
        Banana banana = new Banana("Banana Nanica", 15.49);
        VideoGame videoGame = new VideoGame("PS5", 3500);

        CalculadoraImpsoto.CalcularImposto(computador);
        CalculadoraImpsoto.CalcularImposto(banana);
        CalculadoraImpsoto.CalcularImposto(videoGame);
    }
}
