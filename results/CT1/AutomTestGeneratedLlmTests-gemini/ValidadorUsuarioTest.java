import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorUsuarioTest {

    @Test
    public void testValidarEmail_EmailValido() {
        ValidadorUsuario validadorUsuario = new ValidadorUsuario();
        boolean result = validadorUsuario.validarEmail("usuario@dominio.com");
        assertTrue(result);
    }

    @Test
    public void testValidarEmail_EmailSemArroba() {
        ValidadorUsuario validadorUsuario = new ValidadorUsuario();
        boolean result = validadorUsuario.validarEmail("usuariodominio.com");
        assertFalse(result);
    }

    @Test
    public void testValidarEmail_EmailComCaracteresEspeciais() {
        ValidadorUsuario validadorUsuario = new ValidadorUsuario();
        boolean result = validadorUsuario.validarEmail("usuario#teste@dominio.com");
        assertFalse(result);
    }
}