import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorProdutoTest {

    @Test
    public void testValidarNome_NomeValido() {
        ValidadorProduto validador = new ValidadorProduto();
        boolean result = validador.validarNome("Notebook");
        assertTrue(result);
    }

    @Test
    public void testValidarNome_NomeInvalidoVazio() {
        ValidadorProduto validador = new ValidadorProduto();
        boolean result = validador.validarNome("");
        assertFalse(result);
    }

    @Test
    public void testValidarPreco_PrecoValido() {
        ValidadorProduto validador = new ValidadorProduto();
        boolean result = validador.validarPreco(100.0);
        assertTrue(result);
    }

    @Test
    public void testValidarPreco_PrecoLimiteZero() {
        ValidadorProduto validador = new ValidadorProduto();
        boolean result = validador.validarPreco(0.0);
        assertFalse(result);
    }

    @Test
    public void testValidarPreco_PrecoInvalidoNegativo() {
        ValidadorProduto validador = new ValidadorProduto();
        boolean result = validador.validarPreco(-10.0);
        assertFalse(result);
    }
}