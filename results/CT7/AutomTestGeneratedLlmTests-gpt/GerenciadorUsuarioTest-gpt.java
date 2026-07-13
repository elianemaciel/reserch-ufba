import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorUsuarioTest {

    @Test
    void atualizarEmail_emailValidoNaoVinculado_deveRetornarTrue() {
        boolean resultado = gerenciadorUsuario.atualizarEmail(0, "usuario@dominio.com");
        assertTrue(resultado);
    }

    @Test
    void atualizarEmail_emailInvalidoSemArroba_deveRetornarFalse() {
        boolean resultado = gerenciadorUsuario.atualizarEmail(0, "usuariodominio.com");
        assertFalse(resultado);
    }

    @Test
    void atualizarEmail_emailInvalidoJaVinculado_deveRetornarFalse() {
        boolean resultado = gerenciadorUsuario.atualizarEmail(0, "outro@dominio.com");
        assertFalse(resultado);
    }

    @Test
    void atualizarEmail_emailLimiteComArroba_deveRetornarTrue() {
        boolean resultado = gerenciadorUsuario.atualizarEmail(0, "a@b");
        assertTrue(resultado);
    }
}