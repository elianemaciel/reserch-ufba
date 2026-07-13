import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorPagamentoTest {

    @Test
    public void testSalvarInformacaoPagamento_PagamentoSalvoComSucesso_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 100);
        assertTrue(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_PagamentoSalvoComSucesso_Caso2() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 500);
        assertTrue(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_PagamentoSalvoComSucesso_Caso3() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 999);
        assertTrue(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_NumeroCartaoInvalido_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("1234", "João Silva", 100);
        assertFalse(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_NumeroCartaoInvalido_Caso2() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("1234", "João Silva", 999);
        assertFalse(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_CvvLimiteInferior_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 100);
        assertTrue(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_CvvLimiteSuperior_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 999);
        assertTrue(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_CvvAbaixoLimite_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "João Silva", 99);
        assertFalse(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_NomeTitularVazio_Caso1() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "", 100);
        assertFalse(resultado);
    }

    @Test
    public void testSalvarInformacaoPagamento_NomeTitularVazio_Caso2() {
        GerenciadorPagamento gerenciadorPagamento = new GerenciadorPagamento();
        boolean resultado = gerenciadorPagamento.salvarInformacaoPagamento("4111111111111111", "", 999);
        assertFalse(resultado);
    }
}