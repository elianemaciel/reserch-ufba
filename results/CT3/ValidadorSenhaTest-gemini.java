import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    public void testValidarConfirmacaoSenha_ConfirmacaoValida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarConfirmacaoSenha("Senha123", "Senha123");
        assertEquals("Sucesso", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_ConfirmacaoInvalida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarConfirmacaoSenha("Senha123", "Senha456");
        assertEquals("Senhas inválidas", resultado);
    }
}