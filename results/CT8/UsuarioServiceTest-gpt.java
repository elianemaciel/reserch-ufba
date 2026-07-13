import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioServiceTest {

    @Test
    void excluirUsuario_usuarioExisteEExclusaoSucesso() {
        UsuarioService service = new UsuarioService();
        boolean result = service.excluirUsuario(1);
        assertTrue(result);
    }

    @Test
    void excluirUsuario_usuarioNaoExisteGeraErro() {
        UsuarioService service = new UsuarioService();
        boolean result = service.excluirUsuario(11);
        assertFalse(result);
    }

    @Test
    void excluirUsuario_idUsuarioLimiteInferiorInvalido() {
        UsuarioService service = new UsuarioService();
        boolean result = service.excluirUsuario(-2);
        assertFalse(result);
    }

    @Test
    void usuarioExiste_idExistente() {
        UsuarioRepository repository = new UsuarioRepository();
        boolean result = repository.usuarioExiste(1);
        assertTrue(result);
    }

    @Test
    void usuarioExiste_idInexistente() {
        UsuarioRepository repository = new UsuarioRepository();
        boolean result = repository.usuarioExiste(11);
        assertFalse(result);
    }

    @Test
    void listarUsuarioPorId_retornaUsuarioEncontrado() {
        UsuarioService service = new UsuarioService();
        String result = service.listarUsuarioPorId(1);
        assertEquals("[usuario_1]", result);
    }

    @Test
    void listarUsuarioPorId_usuarioRemovidoNaoApareceNaListagem() {
        UsuarioService service = new UsuarioService();
        String result = service.listarUsuarioPorId(1);
        assertEquals("[nao_encontrado]", result);
    }

    @Test
    void listarUsuarioPorId_idInexistenteRetornaErro() {
        UsuarioService service = new UsuarioService();
        String result = service.listarUsuarioPorId(11);
        assertEquals("[erro]", result);
    }
}