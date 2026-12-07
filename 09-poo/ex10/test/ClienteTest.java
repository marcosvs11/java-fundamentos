package ex10.test;

import ex10.dominio.Cliente;

public class ClienteTest {
    static void main(String[] args) {
        // cenário em que consigo controlar a forma em que cada membro da minha equipe adiciona o tipo do cliente de um jeito especíofico
        // evitando a inconsistência de dados
        Cliente cliente1 = new Cliente("Bidu", "PESSOA_JURIDICA");
        Cliente cliente2 = new Cliente("Matty", "pessoa fisica");
        Cliente cliente3 = new Cliente("Pretty", "pessoa_Juridica");
        Cliente cliente4 = new Cliente("Matheus", "PESSOA_FISICA");
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(cliente3);
        System.out.println(cliente4);
    }
}

