import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorSegurancaTest {

    @Test
    public void testAutenticarAcesso_AcessoAutorizadoValido_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testAutenticarAcesso_AcessoAutorizadoValido_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testAutenticarAcesso_AcessoAutorizadoValido_Caso3() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "Senha@123");
        assertTrue(resultado);
    }

    @Test
    public void testAutenticarAcesso_EmailNaoCadastrado_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("desconhecido@email.com", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testAutenticarAcesso_EmailNaoCadastrado_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("desconhecido@email.com", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testAutenticarAcesso_SenhaIncorreta_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "senhaerrada");
        assertFalse(resultado);
    }

    @Test
    public void testAutenticarAcesso_SenhaIncorreta_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "senhaerrada");
        assertFalse(resultado);
    }

    @Test
    public void testAutenticarAcesso_EmailVazio_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("", "Senha@123");
        assertFalse(resultado);
    }

    @Test
    public void testAutenticarAcesso_SenhaVazia_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.autenticarAcesso("joao@email.com", "");
        assertFalse(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoPermitidoValido_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1, 1);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoPermitidoValido_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(500, 250);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoPermitidoValido_Caso3() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1000, 500);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoNegadoUsuarioInvalido_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(0, 1);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoNegadoUsuarioInvalido_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(0, 500);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoNegadoRecursoInvalido_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1, 0);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_AcessoNegadoRecursoInvalido_Caso2() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1000, 0);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_LimiteInferiorUsuario_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1, 1);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarPermissaoAcesso_LimiteSuperiorUsuario_Caso1() {
        GerenciadorSeguranca gerenciadorSeguranca = new GerenciadorSeguranca();
        boolean resultado = gerenciadorSeguranca.verificarPermissaoAcesso(1000, 1);
        assertTrue(resultado);
    }
}