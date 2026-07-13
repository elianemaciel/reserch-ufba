import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ServicoUsuarioTest {

    @Test
    void atualizarEmailUsuario_emailValidoNaoVinculado_deveRetornarTrue() {
        boolean resultado = servicoUsuario.atualizarEmailUsuario("", "usuario@dominio.com", false);
        assertTrue(resultado);
    }

    @Test
    void atualizarEmailUsuario_emailValidoJaVinculado_deveRetornarFalse() {
        boolean resultado = servicoUsuario.atualizarEmailUsuario("", "outro@dominio.com", true);
        assertFalse(resultado);
    }

    @Test
    void atualizarEmailUsuario_emailInvalidoSemArroba_deveRetornarFalse() {
        boolean resultado = servicoUsuario.atualizarEmailUsuario("", "usuario.dominio.com", true);
        assertFalse(resultado);
    }

    @Test
    void atualizarEmailUsuario_emailLimiteComArroba_deveRetornarTrue() {
        boolean resultado = servicoUsuario.atualizarEmailUsuario("", "a@b", false);
        assertTrue(resultado);
    }
}