import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorEstoqueTest {

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoValido_quantidadeValida_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(1, 1);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoValido_quantidadeValida_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(5000, 5000);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoValido_quantidadeValida_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(9999, 10000);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeLimiteMinimo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(1, 0);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeLimiteMaximo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(1, 10000);
        assertTrue(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoInvalidoZero() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(0, 100);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoInvalidoNegativo_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(-1, 100);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_idProdutoInvalidoNegativo_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(-9999, 5000);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeInvalidaNegativa_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(1, -1);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeInvalidaNegativa_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(9999, -9999);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeInvalidaAcimaMaximo_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(1, 10001);
        assertFalse(resultado);
    }

    @Test
    public void testAtualizarQuantidadeEstoque_quantidadeInvalidaAcimaMaximo_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.atualizarQuantidadeEstoque(9999, 99999);
        assertFalse(resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoValidoExistente_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(1);
        assertEquals(50, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoValidoExistente_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(5000);
        assertEquals(50, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoValidoExistente_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(9999);
        assertEquals(50, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProduteLimiteMinimo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(1);
        assertEquals(1, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProduteLimiteMaximo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(9999);
        assertEquals(9999, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoInvalidoZero() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(0);
        assertEquals(-1, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoInvalidoNegativo_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(-1);
        assertEquals(-1, resultado);
    }

    @Test
    public void testBuscarQuantidadeEstoque_idProdutoInvalidoNegativo_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.buscarQuantidadeEstoque(-9999);
        assertEquals(-1, resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoValido_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("Produto A");
        assertTrue(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoValido_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("Produto B");
        assertTrue(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoValido_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("Produto C");
        assertTrue(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoNaoEncontrado_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("ProdutoInexistente");
        assertFalse(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoNaoEncontrado_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("XYZ123");
        assertFalse(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoVazio() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente("");
        assertFalse(resultado);
    }

    @Test
    public void testValidarProdutoExistente_nomeProdutoNulo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.validarProdutoExistente(null);
        assertFalse(resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_somaValidaPositiva_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(50, 100);
        assertEquals(150, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_somaValidaPositiva_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(1, 149);
        assertEquals(150, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_somaValidaPositiva_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(5000, 5000);
        assertEquals(150, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAtualZeroLimite() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(0, 100);
        assertEquals(100, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAdicionadaZeroLimite() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(100, 0);
        assertEquals(100, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAtualNegativaInvalida_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(-1, 100);
        assertEquals(-1, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAtualNegativaInvalida_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(-5000, 5000);
        assertEquals(-1, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAdicionadaNegativaInvalida_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(100, -1);
        assertEquals(-1, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_quantidadeAdicionadaNegativaInvalida_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(5000, -5000);
        assertEquals(-1, resultado);
    }

    @Test
    public void testCalcularEstoqueTotal_somaExcedeLimiteMaximo() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        int resultado = gerenciador.calcularEstoqueTotal(9000, 9000);
        assertEquals(-1, resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAcimaMinimo_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(11, 1);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAcimaMinimo_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(5000, 5);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAcimaMinimo_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(10000, 10);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueIgualMinimoLimite() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(10, 10);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAbaixoMinimo_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(0, 10);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAbaixoMinimo_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(5, 50);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_estoqueAbaixoMinimo_caso3() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(9, 100);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_quantidadeMinimaInvalidaNegativa_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(1, -1);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_quantidadeMinimaInvalidaNegativa_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(10000, -100);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_quantidadeAtualInvalidaNegativa_caso1() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(-1, 1);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarEstoqueMinimo_quantidadeAtualInvalidaNegativa_caso2() {
        GerenciadorEstoque gerenciador = new GerenciadorEstoque();
        boolean resultado = gerenciador.verificarEstoqueMinimo(-100, 100);
        assertFalse(resultado);
    }
}