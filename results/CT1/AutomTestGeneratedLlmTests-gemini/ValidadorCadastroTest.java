import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorCadastroTest {

    @Test
    public void testIsEmailValido_EmailValido() {
        ValidadorCadastro validadorCadastro = new ValidadorCadastro();
        boolean result = validadorCadastro.isEmailValido("usuario@teste.com");
        assertTrue(result);
    }

    @Test
    public void testIsEmailValido_EmailSemArroba() {
        ValidadorCadastro validadorCadastro = new ValidadorCadastro();
        boolean result = validadorCadastro.isEmailValido("usuarioteste.com");
        assertFalse(result);
    }

    @Test
    public void testIsEmailValido_EmailComCaracteresEspeciaisInvalidos() {
        ValidadorCadastro validadorCadastro = new ValidadorCadastro();
        boolean result = validadorCadastro.isEmailValido("usuario!#@teste.com");
        assertFalse(result);
    }
}