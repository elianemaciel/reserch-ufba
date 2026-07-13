package com.exemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControleEstoqueTest {

    @Test
    public void testAtualizarEstoqueQuantidadePositivaValida() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean result = controleEstoque.atualizarEstoque("PROD01", 10);
        assertTrue(result);
    }

    @Test
    public void testAtualizarEstoqueQuantidadeZeroLimiteValido() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean result = controleEstoque.atualizarEstoque("PROD01", 0);
        assertTrue(result);
    }

    @Test
    public void testAtualizarEstoqueQuantidadeNegativaInvalida() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean result = controleEstoque.atualizarEstoque("PROD01", -5);
        assertFalse(result);
    }

    @Test
    public void testAtualizarEstoqueIdProdutoVazioInvalido() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean result = controleEstoque.atualizarEstoque("", 10);
        assertFalse(result);
    }

    @Test
    public void testCalcularNovoEstoqueAjustePositivoValido() {
        ControleEstoque controleEstoque = new ControleEstoque();
        int result = controleEstoque.calcularNovoEstoque(10, 5);
        assertEquals(15, result);
    }

    @Test
    public void testCalcularNovoEstoqueAjusteSubtracaoValido() {
        ControleEstoque controleEstoque = new ControleEstoque();
        int result = controleEstoque.calcularNovoEstoque(10, -7);
        assertEquals(3, result);
    }

    @Test
    public void testCalcularNovoEstoqueAjusteSubtracaoLimiteZero() {
        ControleEstoque controleEstoque = new ControleEstoque();
        int result = controleEstoque.calcularNovoEstoque(10, -10);
        assertEquals(0, result);
    }

    @Test
    public void testCalcularNovoEstoqueAjusteNegativoExcedenteInvalido() {
        ControleEstoque controleEstoque = new ControleEstoque();
        int result = controleEstoque.calcularNovoEstoque(10, -15);
        assertEquals(-1, result);
    }
}