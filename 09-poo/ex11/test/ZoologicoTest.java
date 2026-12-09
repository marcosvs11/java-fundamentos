package ex11.test;

import ex11.dominio.Ave;
import ex11.dominio.Mamifero;
import ex11.dominio.Peixe;
import ex11.dominio.Reptil;

import java.nio.channels.ReadPendingException;

public class ZoologicoTest {
    static void main(String[] args) {
        Mamifero cachorro = new Mamifero(8.6, 3, "Patas, rabo e fucinho", "Loiro");
        cachorro.alimentar();
        cachorro.emitirSom();
        cachorro.locomover();
        System.out.println(cachorro);
        System.out.println("===============");
        Reptil cobra = new Reptil(10.5, 5, "Cabeça, tronco e cauda", "Marrom");
        cobra.alimentar();
        cobra.emitirSom();
        cobra.locomover();
        System.out.println(cobra);
        System.out.println("===============");
        Peixe piranha = new Peixe(3.58, 2, "Cabeça, escama, pedúnculo caudal e nadadeira", "Azul Marinho");
        piranha.alimentar();
        piranha.emitirSom();
        piranha.locomover();
        piranha.soltarBolha();
        System.out.println(piranha);
        System.out.println("===============");
        Ave araraAzul = new Ave(12.2, 6, "Asas, pernas, pés, bico, cauda", "Azul");
        araraAzul.alimentar();
        araraAzul.emitirSom();
        araraAzul.locomover();
        araraAzul.fazerNinho();
        System.out.println(araraAzul);
    }
}
