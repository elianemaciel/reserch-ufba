import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorUsuarioTest {

    @Test
    public void testAtualizarEmail_AtualizacaoComSucesso() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.atualizarEmail("usuario@email.com", false);
        assertTrue(result);
    }

    @Test
    public void testAtualizarEmail_ErroEmailJaVinculado() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.atualizarEmail("usuario@email.com", true);
        assertFalse(result);
    }

    @Test
    public void testAtualizarEmail_ErroEmailSemArroba() {
        GerenciadorUsuario gerenciadorUsuario = new GerenciadorUsuario();
        boolean result = gerenciadorUsuario.atualizarEmail("usuarioemail.com", false);
        assertFalse(result);
    }
}