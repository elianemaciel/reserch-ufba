package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorProdutosTest {

    @Test
    public void testConsultarPrecoCodigoProdutoValido() {
        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();
        double result = gerenciadorProdutos.consultarPreco("PRD00000001");
        assertEquals(49.90, result, 0.001);
    }

    @Test
    public void testConsultarPrecoCodigoProdutoInexistente() {
        GerenciadorProdutos gerenciadorProdutos = new GerenciadorProdutos();
        double result = gerenciadorProdutos.consultarPreco("     ");
        assertEquals(-1.0, result, 0.001);
    }
}