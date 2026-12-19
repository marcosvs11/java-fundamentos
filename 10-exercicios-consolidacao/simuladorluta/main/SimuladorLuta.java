package simuladorluta.main;

import simuladorluta.dominio.CategoriaLutador;
import simuladorluta.dominio.Lutador;
import simuladorluta.servico.Luta;

public class SimuladorLuta {
    static void main(String[] args) {
        Lutador marcos = new Lutador("Marcos", "Brasil", 19, 1.72, 51, 10, 0, 2);
        Luta luta = new Luta();
        System.out.println(marcos);
        luta.marcarLuta(marcos, marcos);
    }
}
