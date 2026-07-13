import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CadastroProdutoTest {

    @Test
    public void testValidarNomeProduto_nomeValido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarNomeProduto("Produto A");
        assertTrue(resultado);
    }

    @Test
    public void testValidarNomeProduto_nomeVazioInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarNomeProduto("");
        assertFalse(resultado);
    }

    @Test
    public void testValidarNomeProduto_nomeNuloInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarNomeProduto(null);
        assertFalse(resultado);
    }

    @Test
    public void testValidarPrecoProduto_precoValido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarPrecoProduto(0.01);
        assertTrue(resultado);
    }

    @Test
    public void testValidarPrecoProduto_precoZeroInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarPrecoProduto(0);
        assertFalse(resultado);
    }

    @Test
    public void testValidarPrecoProduto_precoNegativoInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarPrecoProduto(-0.01);
        assertFalse(resultado);
    }

    @Test
    public void testValidarPrecoProduto_precoLimiteMinimoValido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.validarPrecoProduto(0.01);
        assertTrue(resultado);
    }

    @Test
    public void testCadastrarProduto_cadastroValido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.cadastrarProduto("Produto B", 0.01);
        assertTrue(resultado);
    }

    @Test
    public void testCadastrarProduto_cadastroNomeVazioInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.cadastrarProduto("", 0.01);
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarProduto_cadastroPrecoZeroInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.cadastrarProduto("Produto C", 0);
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarProduto_cadastroPrecoNegativoInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.cadastrarProduto("Produto D", -0.01);
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarProduto_cadastroNomeVazioEPrecoInvalido() {
        CadastroProduto cadastroProduto = new CadastroProduto();
        boolean resultado = cadastroProduto.cadastrarProduto("", -0.01);
        assertFalse(resultado);
    }
}