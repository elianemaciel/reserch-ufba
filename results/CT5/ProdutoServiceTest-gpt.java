import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProdutoServiceTest {

    @Test
    void consultarValorProduto_codigo_valido_produto_existente() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProduto(1);
        assertEquals(99.90, resultado, 0.0001);
    }

    @Test
    void consultarValorProduto_codigo_invalido_igual_zero() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProduto(0);
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void consultarValorProduto_codigo_invalido_negativo() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProduto(-1);
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void consultarValorProduto_codigo_limite_superior() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProduto(100);
        assertEquals(149.90, resultado, 0.0001);
    }

    @Test
    void consultarValorProdutoPorNome_nome_valido_produto_existente() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProdutoPorNome("Arroz");
        assertEquals(59.90, resultado, 0.0001);
    }

    @Test
    void consultarValorProdutoPorNome_nome_invalido_vazio() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProdutoPorNome("");
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void consultarValorProdutoPorNome_nome_invalido_nao_encontrado() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProdutoPorNome("ProdutoX");
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void consultarValorProdutoPorNome_nome_limite_minimo_um_caractere() {
        ProdutoService produtoService = new ProdutoService();
        double resultado = produtoService.consultarValorProdutoPorNome("A");
        assertEquals(0.0, resultado, 0.0001);
    }

    @Test
    void produtoDisponivelParaVenda_produto_disponivel() {
        EstoqueService estoqueService = new EstoqueService();
        boolean resultado = estoqueService.produtoDisponivelParaVenda(1, 1);
        assertTrue(resultado);
    }

    @Test
    void produtoDisponivelParaVenda_quantidade_zero_invalida() {
        EstoqueService estoqueService = new EstoqueService();
        boolean resultado = estoqueService.produtoDisponivelParaVenda(1, 0);
        assertFalse(resultado);
    }

    @Test
    void produtoDisponivelParaVenda_quantidade_negativa_invalida() {
        EstoqueService estoqueService = new EstoqueService();
        boolean resultado = estoqueService.produtoDisponivelParaVenda(1, -1);
        assertFalse(resultado);
    }

    @Test
    void produtoDisponivelParaVenda_quantidade_limite_maximo() {
        EstoqueService estoqueService = new EstoqueService();
        boolean resultado = estoqueService.produtoDisponivelParaVenda(1, 20);
        assertTrue(resultado);
    }
}