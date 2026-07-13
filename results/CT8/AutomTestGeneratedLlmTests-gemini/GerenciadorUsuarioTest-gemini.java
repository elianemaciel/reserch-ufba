package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorUsuarioTest {

    @Test
    public void testExcluirUsuarioUsuarioExistenteSucesso() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.excluirUsuario(500);
        assertTrue(result);
    }

    @Test
    public void testExcluirUsuarioUsuarioInexistenteErro() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.excluirUsuario(3000);
        assertFalse(result);
    }

    @Test
    public void testExcluirUsuarioIdUsuarioInvalidoLimite() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.excluirUsuario(-50);
        assertFalse(result);
    }

    @Test
    public void testConsultarUsuarioNaListagemUsuarioPresenteNaLista() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.consultarUsuarioNaListagem(500);
        assertTrue(result);
    }

    @Test
    public void testConsultarUsuarioNaListagemUsuarioAusenteNaLista() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.consultarUsuarioNaListagem(3000);
        assertFalse(result);
    }
}