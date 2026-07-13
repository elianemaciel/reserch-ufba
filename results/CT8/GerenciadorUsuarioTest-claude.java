import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GerenciadorUsuarioTest {

    @Test
    public void excluirUsuario_idExistenteValido_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(500);
        assertTrue(resultado);
    }

    @Test
    public void excluirUsuario_idInexistenteInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(5000);
        assertFalse(resultado);
    }

    @Test
    public void excluirUsuario_idZeroInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(0);
        assertFalse(resultado);
    }

    @Test
    public void excluirUsuario_idNegativoInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(-500);
        assertFalse(resultado);
    }

    @Test
    public void excluirUsuario_idLimiteInferiorValido_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(1);
        assertTrue(resultado);
    }

    @Test
    public void excluirUsuario_idLimiteSuperiorValido_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.excluirUsuario(1000);
        assertTrue(resultado);
    }

    @Test
    public void usuarioExiste_idExistenteValido_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioExiste(500);
        assertTrue(resultado);
    }

    @Test
    public void usuarioExiste_idInexistenteInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioExiste(5000);
        assertFalse(resultado);
    }

    @Test
    public void usuarioExiste_idZeroInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioExiste(0);
        assertFalse(resultado);
    }

    @Test
    public void usuarioExiste_idNegativoInvalido_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioExiste(-500);
        assertFalse(resultado);
    }

    @Test
    public void usuarioExiste_idLimiteInferiorValido_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioExiste(1);
        assertTrue(resultado);
    }

    @Test
    public void usuarioNaListagem_usuarioPresenteNaListagem_deveRetornarTrue() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioNaListagem(500, "[listagem com usuario]");
        assertTrue(resultado);
    }

    @Test
    public void usuarioNaListagem_usuarioAusenteNaListagem_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioNaListagem(5000, "[listagem sem usuario]");
        assertFalse(resultado);
    }

    @Test
    public void usuarioNaListagem_listagemVazia_deveRetornarFalse() {
        GerenciadorUsuario gerenciador = new GerenciadorUsuario();
        boolean resultado = gerenciador.usuarioNaListagem(500, "[vazio]");
        assertFalse(resultado);
    }
}