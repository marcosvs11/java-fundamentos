package ex09.test;

import ex09.dominio.Carro;
import ex09.dominio.Comprador;

public class ReferenciaTest {
    static void main(String[] args) {
        Carro carro1 = new Carro();
        // Comprador comprador1 = new Comprador();
        // não posso trocar a referência --> carro.COMPRADOR = new Comprador()
        System.out.println(Carro.VELOCIDADE_LIMITE);
        System.out.println(carro1.COMPRADOR);
        carro1.COMPRADOR.setNome("Marcos");
        System.out.println(carro1.COMPRADOR);
    }
}
