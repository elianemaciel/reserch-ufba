import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    public void testValidarSenha_SenhaValida() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Senha@123");
        assertEquals("Valida", resultado);
    }

    @Test
    public void testValidarSenha_SenhaCurta() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Se@1");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    public void testValidarSenha_SenhaSemMaiusculo() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("senha@123");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }

    @Test
    public void testValidarSenha_SenhaSemEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Senha1234");
        assertEquals("Deve conter um caracter especial", resultado);
    }
}