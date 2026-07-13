import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceTest {

    @Test
    void cadastrarUsuario_email_valido() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.cadastrarUsuario("usuario@dominio.com");
        assertTrue(result);
    }

    @Test
    void cadastrarUsuario_email_sem_arroba_invalido() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.cadastrarUsuario("usuariodominio.com");
        assertFalse(result);
    }

    @Test
    void cadastrarUsuario_email_com_caracteres_especiais_invalido() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.cadastrarUsuario("user!@dominio.com");
        assertFalse(result);
    }

    @Test
    void cadastrarUsuario_email_no_limite_valido() {
        UsuarioService usuarioService = new UsuarioService();
        boolean result = usuarioService.cadastrarUsuario("a@b.co");
        assertTrue(result);
    }
}