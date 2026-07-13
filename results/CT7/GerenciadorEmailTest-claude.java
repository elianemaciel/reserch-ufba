package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorEmailTest {

    @Test
    public void testAtualizarEmail_emailValidoNaoVinculado_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("usuario@dominio.com", false);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarEmail_emailValidoNaoVinculado_caso2() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("teste@email.com", false);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarEmail_emailValidoNaoVinculado_caso3() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("admin@sistema.org", false);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarEmail_emailJaVinculadoRejeitado_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("usuario@dominio.com", true);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailJaVinculadoRejeitado_caso2() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("outro@email.com", true);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailSemArrobaInvalido_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("usuariodominio.com", false);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailSemArrobaInvalido_caso2() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("emailsemarroba", false);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailSemArrobaInvalido_caso3() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("teste.com", false);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailVazioInvalido_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("", false);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailApenasArrobaLimite_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("@", false);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarEmail_emailValidoVinculadoRejeitadoLimite_caso1() {
        GerenciadorEmail gerenciadorEmail = new GerenciadorEmail();
        boolean resultado = gerenciadorEmail.atualizarEmail("a@b.com", true);
        assertFalse(resultado);
    }
}