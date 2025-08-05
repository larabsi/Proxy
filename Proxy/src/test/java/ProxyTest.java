import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class ProxyTest {
    @BeforeEach
    void setUp() {
        BD.addCliente(new Cliente(1234, "Lara", "Juiz de Fora", 1000, 300));
        BD.addCliente(new Cliente(1233, "Julia", "Juiz de Fora", 100, 50));
    }

    @Test
    void deveRetornarDadosPessoaisCliente() {
        ClienteProxy cliente = new ClienteProxy(1234);

        assertEquals(Arrays.asList("Lara", "Juiz de Fora"), cliente.obterDadosPessoais());
    }

    @Test
    void deveRetonarContaBancariaCliente() {
        Funcionario funcionario = new Funcionario("Carol", true);
        ClienteProxy cliente = new ClienteProxy(1233);

        assertEquals(Arrays.asList(100, 50), cliente.obterContaBancaria(funcionario));
    }

    @Test
    void deveRetonarExcecaoUsuarioNaoAutorizadoConsultarContaBancariaCliente() {
        try {
            Funcionario funcionario = new Funcionario("Julia", false);
            ClienteProxy cliente = new ClienteProxy(1233);

            cliente.obterContaBancaria(funcionario);
            fail();
        }
        catch (IllegalArgumentException e) {
            assertEquals("Funcionário não autorizado", e.getMessage());
        }
    }
}
