import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorContaTest {

    @Test
    public void testCriarConta_ContaCriadaComSucesso_Caso1() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testCriarConta_ContaCriadaComSucesso_Caso2() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testCriarConta_ContaCriadaComSucesso_Caso3() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testCriarConta_NomeVazioInvalido_Caso1() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("", "joao@email.com", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testCriarConta_NomeVazioInvalido_Caso2() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("", "joao@email.com", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testCriarConta_EmailInvalido_Caso1() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "emailsemarroba", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testCriarConta_EmailInvalido_Caso2() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "emailsemarroba", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testCriarConta_SenhaVaziaInvalida_Caso1() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "joao@email.com", "");
        assertFalse(resultado);
    }

    @Test
    public void testCriarConta_SenhaVaziaInvalida_Caso2() {
        GerenciadorConta gerenciadorConta = new GerenciadorConta();
        boolean resultado = gerenciadorConta.criarConta("João Silva", "joao@email.com", "");
        assertFalse(resultado);
    }
}