import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ValidadorSenhaTest {

    @Test
    void validarSenhaMinima_senhaValidaComTamanhoMaiusculaEEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenhaMinima("Abcdef1!");
        assertEquals("Senha válida", resultado);
    }

    @Test
    void validarSenhaMinima_senhaInvalidaMenorQue8Caracteres() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenhaMinima("Ab1!x;A1!bc;Abc1!");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    void validarSenhaMinima_senhaInvalidaSemMaiuscula() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenhaMinima("abcdef1!;senha@123;1234567!");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }

    @Test
    void validarSenhaMinima_senhaInvalidaSemCaracterEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenhaMinima("Abcdef12;Senha1234;ABCdefgh");
        assertEquals("Deve conter um caracter especial", resultado);
    }

    @Test
    void validarSenhaMinima_senhaLimiteMinimo8CaracteresComMaiusculaEEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenhaMinima("Abcdef1!");
        assertEquals("Senha válida", resultado);
    }

    @Test
    void validarSenha_senhaValidaComprimentoMaiusculaEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Abcdef1!");
        assertEquals("Senha válida", resultado);
    }

    @Test
    void validarSenha_senhaInvalidaMenorQue8Caracteres() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Ab1!");
        assertEquals("Deve conter no mínimo 8 caracteres", resultado);
    }

    @Test
    void validarSenha_senhaInvalidaSemLetraMaiuscula() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("abcdef1!");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }

    @Test
    void validarSenha_senhaInvalidaSemCaracterEspecial() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Abcdef12");
        assertEquals("Deve conter um caracter especial", resultado);
    }

    @Test
    void validarSenha_senhaNoLimiteMinimoComRequisitosAtendidos() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("Abcd1!ef");
        assertEquals("Senha válida", resultado);
    }

    @Test
    void validarSenha_senhaNoLimiteMinimoSemRequisitosAtendidos() {
        ValidadorSenha validadorSenha = new ValidadorSenha();
        String resultado = validadorSenha.validarSenha("abcd1!ef");
        assertEquals("Deve conter letras em maiúsculo", resultado);
    }
}