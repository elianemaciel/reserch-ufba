import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    public void testValidarTamanhoSenha_SenhaTamanhoValido() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarTamanhoSenha("SenhaComDezSeis!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarTamanhoSenha_SenhaTamanhoInvalido() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarTamanhoSenha("abc123");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    public void testValidarTamanhoSenha_SenhaVazia() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarTamanhoSenha("");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    public void testValidarTamanhoSenha_SenhaLimiteInferiorInvalido() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarTamanhoSenha("abc1234");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    public void testValidarTamanhoSenha_SenhaLimiteInferiorValido() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarTamanhoSenha("abc12345");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarLetraMaiuscula_SenhaComMaiusculaValida() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarLetraMaiuscula("SenhaComMaiusculaValida1!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarLetraMaiuscula_SenhaSemMaiusculaInvalida() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarLetraMaiuscula("senhasemmaiuscula123!");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }

    @Test
    public void testValidarLetraMaiuscula_SenhaLimiteUmaMaiuscula() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarLetraMaiuscula("senhacomUmamaiuscula1!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarCaracterEspecial_SenhaComEspecialValida() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarCaracterEspecial("SenhaComEspecial1!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarCaracterEspecial_SenhaSemEspecialInvalida() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarCaracterEspecial("SenhaSemEspecial123");
        assertEquals("Deve conter um caracter especial", resultado);
    }

    @Test
    public void testValidarCaracterEspecial_SenhaLimiteUmEspecial() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarCaracterEspecial("SenhaComExatamenteUmEspecial1!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarSenha_SenhaTotalmenteValida() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarSenha("SenhaValida1!");
        assertEquals("", resultado);
    }

    @Test
    public void testValidarSenha_SenhaCurtaSemMaiusculaSemEspecial() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarSenha("abc12");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    public void testValidarSenha_SenhaTamanhoOkSemMaiusculaSemEspecial() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarSenha("senhasemmaiuscula");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }

    @Test
    public void testValidarSenha_SenhaTamanhoOkComMaiusculaSemEspecial() {
        ValidadorSenha validador = new ValidadorSenha();
        String resultado = validador.validarSenha("SenhaComMaiuscula1");
        assertEquals("Deve conter um caracter especial", resultado);
    }
}