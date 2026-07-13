import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ConsultaProdutoTest {

    @Test
    public void testBuscarPrecoProduto_codigoProdutoValido_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(500);
        assertEquals(29.99, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoValido_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(1000);
        assertEquals(29.99, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoValido_caso3() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(5000);
        assertEquals(29.99, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoLimiteInferior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(1);
        assertEquals(10.00, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoLimiteSuperior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(9999);
        assertEquals(99.99, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(0);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoNegativo_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(-1);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testBuscarPrecoProduto_codigoProdutoNegativo_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.buscarPrecoProduto(-9999);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoValido_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(500);
        assertTrue(resultado != null && !resultado.isEmpty());
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoValido_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(1000);
        assertTrue(resultado != null && !resultado.isEmpty());
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoValido_caso3() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(5000);
        assertTrue(resultado != null && !resultado.isEmpty());
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoLimiteInferior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(1);
        assertEquals("Produto B", resultado);
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoLimiteSuperior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(9999);
        assertEquals("Produto Z", resultado);
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoInvalidoZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(0);
        assertNull(resultado);
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoInvalidoNegativo_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(-1);
        assertNull(resultado);
    }

    @Test
    public void testBuscarNomeProduto_codigoProdutoInvalidoNegativo_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        String resultado = consultaProduto.buscarNomeProduto(-9999);
        assertNull(resultado);
    }

    @Test
    public void testCalcularTotalVenda_precoEQuantidadeValidos_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(29.99, 2);
        assertEquals(59.98, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_precoEQuantidadeValidos_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(10.00, 5);
        assertTrue(resultado > 0);
    }

    @Test
    public void testCalcularTotalVenda_precoEQuantidadeValidos_caso3() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(100.00, 3);
        assertTrue(resultado > 0);
    }

    @Test
    public void testCalcularTotalVenda_quantidadeLimiteInferior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(29.99, 1);
        assertEquals(29.99, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_quantidadeLimiteSuperior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(30.02, 999);
        assertEquals(29990.00, resultado, 0.01);
    }

    @Test
    public void testCalcularTotalVenda_precoInvalidoZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(0.0, 5);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_precoInvalidoNegativo_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(-0.01, 5);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_precoInvalidoNegativo_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(-9999.99, 5);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_quantidadeInvalidaZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(29.99, 0);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_quantidadeInvalidaNegativa_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(29.99, -1);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularTotalVenda_quantidadeInvalidaNegativa_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.calcularTotalVenda(29.99, -999);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testIsProdutoDisponivel_produtoDisponivel_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(500);
        assertTrue(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_produtoDisponivel_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(1000);
        assertTrue(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_produtoDisponivel_caso3() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(5000);
        assertTrue(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_produtoIndisponivel_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(200);
        assertFalse(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_produtoIndisponivel_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(800);
        assertFalse(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_codigoProdutoInvalidoZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(0);
        assertFalse(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_codigoProdutoInvalidoNegativo_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(-1);
        assertFalse(resultado);
    }

    @Test
    public void testIsProdutoDisponivel_codigoProdutoInvalidoNegativo_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        boolean resultado = consultaProduto.isProdutoDisponivel(-9999);
        assertFalse(resultado);
    }

    @Test
    public void testAplicarDesconto_precoEDescontoValidos_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 10f);
        assertEquals(26.99, resultado, 0.01);
    }

    @Test
    public void testAplicarDesconto_precoEDescontoValidos_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(50.00, 20f);
        assertTrue(resultado > 0);
    }

    @Test
    public void testAplicarDesconto_precoEDescontoValidos_caso3() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(100.00, 50f);
        assertTrue(resultado > 0);
    }

    @Test
    public void testAplicarDesconto_descontoLimiteInferior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 1f);
        assertEquals(29.69, resultado, 0.01);
    }

    @Test
    public void testAplicarDesconto_descontoLimiteSuperior() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 99f);
        assertEquals(0.30, resultado, 0.01);
    }

    @Test
    public void testAplicarDesconto_descontoInvalidoZero() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 0f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testAplicarDesconto_descontoInvalidoAcima100_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 100f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testAplicarDesconto_descontoInvalidoAcima100_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(29.99, 999f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testAplicarDesconto_precoInvalidoNegativo_caso1() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(-0.01, 10f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testAplicarDesconto_precoInvalidoNegativo_caso2() {
        ConsultaProduto consultaProduto = new ConsultaProduto();
        double resultado = consultaProduto.aplicarDesconto(-9999.99, 10f);
        assertEquals(-1.0, resultado, 0.001);
    }
}