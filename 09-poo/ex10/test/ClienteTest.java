package ex10.test;

import ex10.dominio.Cliente;
import ex10.dominio.TipoCliente;
import ex10.dominio.TipoPagamento;

import java.nio.charset.StandardCharsets;

public class ClienteTest {
    static void main(String[] args) {
        // cenário em que consigo controlar a forma em que cada membro da minha equipe adiciona o tipo do cliente de um jeito especíofico
        // evitando a inconsistência de dados
        Cliente cliente1 = new Cliente("Bidu", TipoCliente.PESSOA_JURIDICA, TipoPagamento.CREDITO);
        Cliente cliente2 = new Cliente("Matty", TipoCliente.PESSOA_FISICA, TipoPagamento.DEBITO);
        System.out.println(cliente1);
        System.out.println(TipoPagamento.CREDITO.calcularDesconto(200));
        System.out.println(cliente2);
        System.out.println(TipoPagamento.DEBITO.calcularDesconto(200));
        System.out.println(TipoCliente.tipoClientePorValor(1));
    }
}

