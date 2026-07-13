import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class GestorUsuarioTest {

    @Test
    public void testCadastrarUsuario_cadastroValido_caso1() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("usuario@dominio.com", "Joao");
        assertTrue(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroValido_caso2() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("joao@email.org", "Maria");
        assertTrue(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroValido_caso3() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("maria@empresa.net", "Carlos");
        assertTrue(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroInvalidoEmailSemArroba_caso1() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("usuariodominio.com", "Joao");
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroInvalidoEmailSemArroba_caso2() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("joaoemail.org", "Maria");
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroInvalidoEmailComCaracteresEspeciais_caso1() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("usuario#@dominio.com", "Joao");
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroInvalidoEmailComCaracteresEspeciais_caso2() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("joao!@email.org", "Maria");
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroInvalidoEmailVazio_caso1() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("", "Joao");
        assertFalse(resultado);
    }

    @Test
    public void testCadastrarUsuario_cadastroLimiteEmailApenasArroba_caso1() {
        GestorUsuario gestor = new GestorUsuario();
        boolean resultado = gestor.cadastrarUsuario("@", "Joao");
        assertFalse(resultado);
    }
}