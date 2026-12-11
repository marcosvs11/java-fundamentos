package ex11.test;

import ex11.dominio.AraraAzul;
import ex11.dominio.Cachorro;
import ex11.dominio.Goldfish;
import ex11.dominio.Tartaruga;

public class ZoologicoTest {
    static void main(String[] args) {
        Cachorro shitzu = new Cachorro(8, 3, "quatro patas, cabeça, corpo e rabo", "Loiro");
        System.out.println(shitzu);
        shitzu.abanarRabo();
        shitzu.abanarRabo(true);
        shitzu.abanarRabo(false);
        shitzu.abanarRabo("bonito");
        shitzu.abanarRabo("feio");
        shitzu.abanarRabo("amigável");
        shitzu.abanarRabo(17, 30);
        shitzu.abanarRabo(25, 30);
        shitzu.abanarRabo(17, 60);
        shitzu.abanarRabo(6, 15);
        shitzu.abanarRabo(0, 27);
        shitzu.imprime();
        Tartaruga tartaruga = new Tartaruga(20, 5, "Patas, casco, cabeça e corpo", "Verde musgo");
        System.out.println(tartaruga);
        tartaruga.imprime();
        Goldfish goldfish = new Goldfish(5, 1, "Cauda, nadadeiras, cabeça e corpo", "Branco com laranja");
        System.out.println(goldfish);
        goldfish.imprime();
        AraraAzul araraAzul = new AraraAzul(15, 9, "Asas, bico, patas, cabeça e corpo", "Azul");
        System.out.println(araraAzul);
        araraAzul.imprime();
    }
}
