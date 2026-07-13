import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoServiceTest {

    @Test
    void cadastrarProduto_cadastro_valido() {
        ProdutoService service = new ProdutoService();
        boolean result = service.cadastrarProduto("produto", 7.0);
        assertTrue(result);
    }

    @Test
    void cadastrarProduto_nome_vazio_invalido() {
        ProdutoService service = new ProdutoService();
        boolean result = service.cadastrarProduto("", 1.0);
        assertFalse(result);
    }

    @Test
    void cadastrarProduto_preco_zero_invalido() {
        ProdutoService service = new ProdutoService();
        boolean result = service.cadastrarProduto("produto", 0.0);
        assertFalse(result);
    }

    @Test
    void cadastrarProduto_preco_negativo_invalido() {
        ProdutoService service = new ProdutoService();
        boolean result = service.cadastrarProduto("produto", -100.0);
        assertFalse(result);
    }
}