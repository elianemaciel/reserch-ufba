import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ControleEstoqueTest {

    @Test
    void atualizarQuantidadeEstoque_atualizacao_valida_quantidade_positiva() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean resultado = controleEstoque.atualizarQuantidadeEstoque(1, 1);
        assertTrue(resultado);
    }

    @Test
    void atualizarQuantidadeEstoque_atualizacao_valida_quantidade_zero() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean resultado = controleEstoque.atualizarQuantidadeEstoque(1, 0);
        assertTrue(resultado);
    }

    @Test
    void atualizarQuantidadeEstoque_produto_id_invalido_zero() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean resultado = controleEstoque.atualizarQuantidadeEstoque(0, 1);
        assertFalse(resultado);
    }

    @Test
    void atualizarQuantidadeEstoque_produto_id_invalido_negativo() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean resultado = controleEstoque.atualizarQuantidadeEstoque(-10, 1);
        assertFalse(resultado);
    }

    @Test
    void atualizarQuantidadeEstoque_quantidade_invalida_negativa() {
        ControleEstoque controleEstoque = new ControleEstoque();
        boolean resultado = controleEstoque.atualizarQuantidadeEstoque(1, -10);
        assertFalse(resultado);
    }
}