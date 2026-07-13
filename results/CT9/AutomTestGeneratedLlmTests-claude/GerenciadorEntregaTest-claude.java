import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorEntregaTest {

    @Test
    public void testSalvarEnderecoEntrega_EnderecoSalvoComSucesso_Caso1() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "São Paulo", "01310100");
        assertTrue(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_EnderecoSalvoComSucesso_Caso2() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "São Paulo", "01310100");
        assertTrue(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_EnderecoSalvoComSucesso_Caso3() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "São Paulo", "01310100");
        assertTrue(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_RuaVaziaInvalida_Caso1() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("", "São Paulo", "01310100");
        assertFalse(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_RuaVaziaInvalida_Caso2() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("", "São Paulo", "01310100");
        assertFalse(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_CidadeVaziaInvalida_Caso1() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "", "01310100");
        assertFalse(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_CidadeVaziaInvalida_Caso2() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "", "01310100");
        assertFalse(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_CepInvalido_Caso1() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "São Paulo", "123");
        assertFalse(resultado);
    }

    @Test
    public void testSalvarEnderecoEntrega_CepInvalido_Caso2() {
        GerenciadorEntrega gerenciadorEntrega = new GerenciadorEntrega();
        boolean resultado = gerenciadorEntrega.salvarEnderecoEntrega("Rua das Flores 123", "São Paulo", "123");
        assertFalse(resultado);
    }
}