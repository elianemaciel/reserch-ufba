import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    public void testValidarConfirmacaoSenha_SenhasIguaisValidas() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "Senha@123";
        String confirmacaoSenha = "Senha@123";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_SenhasDiferentesInvalidas() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "Senha@123";
        String confirmacaoSenha = "Senha@456";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("Senhas inválidas", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_SenhaVaziaInvalida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "";
        String confirmacaoSenha = "Senha@123";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("Senhas inválidas", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_ConfirmacaoVaziaInvalida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "Senha@123";
        String confirmacaoSenha = "";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("Senhas inválidas", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_AmbasVaziasLimite() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "";
        String confirmacaoSenha = "";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("", resultado);
    }

    @Test
    public void testValidarConfirmacaoSenha_SenhasComEspacosDiferentesInvalidas() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String senha = "Senha@123";
        String confirmacaoSenha = "Senha@123 ";
        String resultado = validadorSenha.validarConfirmacaoSenha(senha, confirmacaoSenha);
        assertEquals("Senhas inválidas", resultado);
    }
}