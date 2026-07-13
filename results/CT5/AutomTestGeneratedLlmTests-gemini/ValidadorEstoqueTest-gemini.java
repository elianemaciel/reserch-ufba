package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorEstoqueTest {

    @Test
    public void testVerificarDisponibilidadeVendaQuantidadeSuficiente() {
        ValidadorEstoque validadorEstoque = new ValidadorEstoque();
        boolean result = validadorEstoque.verificarDisponibilidadeVenda(5, 50);
        assertTrue(result);
    }

    @Test
    public void testVerificarDisponibilidadeVendaQuantidadeInsuficiente() {
        ValidadorEstoque validadorEstoque = new ValidadorEstoque();
        boolean result = validadorEstoque.verificarDisponibilidadeVenda(20, 5);
        assertFalse(result);
    }

    @Test
    public void testVerificarDisponibilidadeVendaQuantidadeInvalida() {
        ValidadorEstoque validadorEstoque = new ValidadorEstoque();
        boolean result = validadorEstoque.verificarDisponibilidadeVenda(-5, 50);
        assertFalse(result);
    }
}