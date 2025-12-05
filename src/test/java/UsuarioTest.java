import br.com.lanche.Usuario;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UsuarioTest {

    @Test
    public void deveCadastrarUsuarioComSucesso() {
        Usuario usuario = new Usuario("David", 25, "david@teste.com");

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("Usuário cadastrado com sucesso", resultado);
    }

    @Test
    public void deveFalharQuandoNomeForNull() {
        Usuario usuario = new Usuario(null, 25, "email@teste.com");

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("Nome inválido", resultado);
    }

    @Test
    public void deveFalharQuandoNomeForVazio() {
        Usuario usuario = new Usuario("   ", 25, "email@teste.com");

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("Nome inválido", resultado);
    }

    @Test
    public void deveFalharQuandoIdadeForMenorOuIgualA18() {
        Usuario usuario = new Usuario("David", 17, "email@teste.com");

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("Idade deve ser maior que 18", resultado);
    }

    @Test
    public void deveFalharQuandoEmailForNull() {
        Usuario usuario = new Usuario("David", 25, null);

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("E-mail inválido", resultado);
    }

    @Test
    public void deveFalharQuandoEmailForInvalido() {
        Usuario usuario = new Usuario("David", 25, "email_invalido");

        String resultado = usuario.cadastrarUsuario();

        Assertions.assertEquals("E-mail inválido", resultado);
    }
}
