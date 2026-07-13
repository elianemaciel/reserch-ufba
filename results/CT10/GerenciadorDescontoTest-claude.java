import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class GerenciadorDescontoTest {

    @Test
    public void testAplicarCodigoDesconto_codigoValidoPedidoValido() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto("DESCONTO10", 250.0);
        assertTrue(resultado);
    }

    @Test
    public void testAplicarCodigoDesconto_codigoVazio() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto("", 250.0);
        assertFalse(resultado);
    }

    @Test
    public void testAplicarCodigoDesconto_codigoNulo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto(null, 250.0);
        assertFalse(resultado);
    }

    @Test
    public void testAplicarCodigoDesconto_valorPedidoZero() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto("DESCONTO10", 0.0);
        assertFalse(resultado);
    }

    @Test
    public void testAplicarCodigoDesconto_valorPedidoNegativo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto("DESCONTO10", -250.0);
        assertFalse(resultado);
    }

    @Test
    public void testAplicarCodigoDesconto_valorPedidoLimiteMinimo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.aplicarCodigoDesconto("DESCONTO10", 0.01);
        assertTrue(resultado);
    }

    @Test
    public void testValidarCodigoDesconto_codigoExistenteValido() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.validarCodigoDesconto("PROMO2024");
        assertTrue(resultado);
    }

    @Test
    public void testValidarCodigoDesconto_codigoInexistente() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.validarCodigoDesconto("INVALIDO999");
        assertFalse(resultado);
    }

    @Test
    public void testValidarCodigoDesconto_codigoVazio() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.validarCodigoDesconto("");
        assertFalse(resultado);
    }

    @Test
    public void testValidarCodigoDesconto_codigoComEspacos() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.validarCodigoDesconto(" ");
        assertFalse(resultado);
    }

    @Test
    public void testCalcularDescontoAplicado_descontoValidoPedidoValido() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(100.0, 10.0f);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    public void testCalcularDescontoAplicado_descontoZero() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(100.0, 0.0f);
        assertEquals(100.0, resultado, 0.001);
    }

    @Test
    public void testCalcularDescontoAplicado_descontoCemPorcento() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(100.0, 100.0f);
        assertEquals(0.0, resultado, 0.001);
    }

    @Test
    public void testCalcularDescontoAplicado_descontoAcimaCemPorcento() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(100.0, 101.0f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularDescontoAplicado_descontoNegativo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(100.0, -50.0f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testCalcularDescontoAplicado_valorPedidoNegativo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        double resultado = gerenciador.calcularDescontoAplicado(-100.0, 10.0f);
        assertEquals(-1.0, resultado, 0.001);
    }

    @Test
    public void testVerificarRestricaoCodigoDesconto_pedidoAcimaMinimo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.verificarRestricaoCodigoDesconto("PROMO50", 50.0, 275.0);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarRestricaoCodigoDesconto_pedidoIgualMinimo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.verificarRestricaoCodigoDesconto("PROMO50", 50.0, 50.0);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarRestricaoCodigoDesconto_pedidoAbaixoMinimo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.verificarRestricaoCodigoDesconto("PROMO50", 50.0, 25.0);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarRestricaoCodigoDesconto_codigoInvalidoComRestricao() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        boolean resultado = gerenciador.verificarRestricaoCodigoDesconto("", 50.0, 300.0);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarValidadeCodigoDesconto_codigoDentroValidade() throws Exception {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dataExpiracao = sdf.parse("2025-12-31");
        Date dataAtual = sdf.parse("2024-01-01");
        boolean resultado = gerenciador.verificarValidadeCodigoDesconto("PROMO2024", dataExpiracao, dataAtual);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarValidadeCodigoDesconto_codigoExpirado() throws Exception {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dataExpiracao = sdf.parse("2023-06-30");
        Date dataAtual = sdf.parse("2024-01-01");
        boolean resultado = gerenciador.verificarValidadeCodigoDesconto("PROMO2024", dataExpiracao, dataAtual);
        assertFalse(resultado);
    }

    @Test
    public void testVerificarValidadeCodigoDesconto_codigoExpiraHoje() throws Exception {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dataExpiracao = sdf.parse("2024-01-01");
        Date dataAtual = sdf.parse("2024-01-01");
        boolean resultado = gerenciador.verificarValidadeCodigoDesconto("PROMO2024", dataExpiracao, dataAtual);
        assertTrue(resultado);
    }

    @Test
    public void testVerificarValidadeCodigoDesconto_codigoVazioComDataValida() throws Exception {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date dataExpiracao = sdf.parse("2025-12-31");
        Date dataAtual = sdf.parse("2024-01-01");
        boolean resultado = gerenciador.verificarValidadeCodigoDesconto("", dataExpiracao, dataAtual);
        assertFalse(resultado);
    }

    @Test
    public void testObterPercentualDesconto_codigoComDescontoValido() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        float resultado = gerenciador.obterPercentualDesconto("DESCONTO10");
        assertEquals(10.0f, resultado, 0.001f);
    }

    @Test
    public void testObterPercentualDesconto_codigoInexistente() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        float resultado = gerenciador.obterPercentualDesconto("INVALIDO999");
        assertEquals(0.0f, resultado, 0.001f);
    }

    @Test
    public void testObterPercentualDesconto_codigoVazio() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        float resultado = gerenciador.obterPercentualDesconto("");
        assertEquals(0.0f, resultado, 0.001f);
    }

    @Test
    public void testObterPercentualDesconto_codigoDescontoMaximo() {
        GerenciadorDesconto gerenciador = new GerenciadorDesconto();
        float resultado = gerenciador.obterPercentualDesconto("DESCONTO100");
        assertEquals(100.0f, resultado, 0.001f);
    }
}