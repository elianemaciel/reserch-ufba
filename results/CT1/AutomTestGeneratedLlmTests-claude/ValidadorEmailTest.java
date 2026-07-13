import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ValidadorEmailTest {

    @Test
    public void testIsEmailValido_emailValidoComArroba_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("usuario@dominio.com");
        assertTrue(resultado);
    }

    @Test
    public void testIsEmailValido_emailValidoComArroba_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("joao@email.org");
        assertTrue(resultado);
    }

    @Test
    public void testIsEmailValido_emailValidoComArroba_caso3() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("maria@empresa.net");
        assertTrue(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoSemArroba_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("usuariodominio.com");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoSemArroba_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("joaoemail.org");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoSemArroba_caso3() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("mariaempresa.net");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoComCaracteresEspeciais_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("usuario#@dominio.com");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoComCaracteresEspeciais_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("joao!@email.org");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoComCaracteresEspeciais_caso3() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("maria$@empresa.net");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailInvalidoVazio_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailLimiteApenasArroba_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("@");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailLimiteArrobaNoInicio_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("@dominio.com");
        assertFalse(resultado);
    }

    @Test
    public void testIsEmailValido_emailLimiteArrobaNoFim_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.isEmailValido("usuario@");
        assertFalse(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailSemCaracteresEspeciais_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("usuario@dominio.com");
        assertFalse(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailSemCaracteresEspeciais_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("joao@email.org");
        assertFalse(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailSemCaracteresEspeciais_caso3() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("maria@empresa.net");
        assertFalse(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialHash_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("usuario#@dominio.com");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialHash_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("jo#ao@email.org");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialExclamacao_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("usuario!@dominio.com");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialExclamacao_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("joao!123@email.org");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialCifrao_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("usuario$@dominio.com");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialCifrao_caso2() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("maria$@empresa.net");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailComCaractereEspecialAsterisco_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("usuario*@dominio.com");
        assertTrue(resultado);
    }

    @Test
    public void testContemCaracteresEspeciais_emailLimiteVazio_caso1() {
        ValidadorEmail validador = new ValidadorEmail();
        boolean resultado = validador.contemCaracteresEspeciais("");
        assertFalse(resultado);
    }
}