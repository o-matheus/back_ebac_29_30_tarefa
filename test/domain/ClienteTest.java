package domain;

import dao.ClienteDAO;
import dao.IClienteDAO;
import org.junit.Test;


import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class ClienteTest {

    @Test
    public void cadastrarTest() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente("01", "Matheus");

        Integer qtd = dao.cadastrar(cliente);
        assertEquals(1, (int) qtd);

        Cliente clienteBD = dao.consultar(cliente.getCodigo());

        assertNotNull(clienteBD);
        assertNotNull(clienteBD.getId());

        assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
        assertEquals(cliente.getNome(), clienteBD.getNome());

        Integer qtdDel = dao.excluir(clienteBD);
        assertNotNull(qtdDel);
    }

    @Test
    public void buscarTodos() throws Exception {
        List<Cliente> listaClientes = new ArrayList<>();

        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente("01", "Matheus");
        Cliente cliente2 = new Cliente("02", "Maria");
        Cliente cliente3 = new Cliente("03", "Jose");

        listaClientes.add(cliente);
        listaClientes.add(cliente2);
        listaClientes.add(cliente3);

        for (Cliente cli : listaClientes) {
            dao.cadastrar(cli);
        }

        List<Cliente> listaClientesBD = new ArrayList<>(dao.buscarTodos("tb_clientes"));
        assertEquals(listaClientes.size(), listaClientesBD.size());

        int qtdDel = 0;
        for (Cliente cli2 : listaClientesBD) {
            dao.excluir(cli2);
            qtdDel++;
        }

        assertEquals(listaClientes.size(), qtdDel);
    }

    @Test
    public void atualizarCliente() throws Exception {
        IClienteDAO dao = new ClienteDAO();

        Cliente cliente = new Cliente("01", "Matheus");
        dao.cadastrar(cliente);

        Cliente clienteBD = dao.consultar(cliente.getCodigo());
        assertEquals("Matheus", clienteBD.getNome());

        cliente.setNome("Joao");
        dao.atualizar(cliente);

        clienteBD = dao.consultar(cliente.getCodigo());
        assertEquals("Joao", clienteBD.getNome());

        Integer qtdDel = dao.excluir(cliente);
        assertNotNull(qtdDel);
    }
}
