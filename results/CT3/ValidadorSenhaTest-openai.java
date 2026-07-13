import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    void validarConfirmacaoSenha_senhasIguaisValida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarConfirmacaoSenha("abc123", "abc123");
        assertEquals("Confirmacao valida", resultado);
    }

    @Test
    void validarConfirmacaoSenha_senhasDiferentesInvalida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarConfirmacaoSenha("abc123", "abc124");
        assertEquals("Senhas inválidas", resultado);
    }

    @Test
    void validarConfirmacaoSenha_senhaVaziaLimiteInvalida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarConfirmacaoSenha("", "abc123");
        assertEquals("Senhas inválidas", resultado);
    }
}