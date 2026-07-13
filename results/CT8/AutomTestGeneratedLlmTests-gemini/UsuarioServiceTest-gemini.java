package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceTest {

    @Test
    public void testEstaNaListagemUsuarioRemovidoAusente() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.estaNaListagem(500);
        assertFalse(result);
    }

    @Test
    public void testEstaNaListagemUsuarioAtivoPresente() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.estaNaListagem(1500);
        assertTrue(result);
    }
}