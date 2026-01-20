package domain;

import dao.IProdutoDAO;
import dao.ProdutoDAO;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class ProdutoTest {
    @Test
    public void cadastrarTest() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto p1 = new Produto("01", "Xbox Series S", 15);

        Integer qtd = dao.cadastrar(p1);
        assertEquals(1, (int) qtd);

        Produto produtoBD = dao.consultar(p1.getCodigo());

        assertNotNull(produtoBD);
        assertNotNull(produtoBD.getId());

        assertEquals(p1.getCodigo(), produtoBD.getCodigo());
        assertEquals(p1.getNome(), produtoBD.getNome());

        Integer qtdDel = dao.excluir(produtoBD);
        assertNotNull(qtdDel);
    }

    @Test
    public void buscarTodos() throws Exception {
        List<Produto> listaProdutos = new ArrayList<>();

        IProdutoDAO dao = new ProdutoDAO();

        Produto p1 = new Produto("01", "Xbox Series S", 12);
        Produto p2 = new Produto("02", "Xbox Series X", 5);
        Produto p3 = new Produto("03", "Xbox 360", 2);

        listaProdutos.add(p1);
        listaProdutos.add(p2);
        listaProdutos.add(p3);

        for (Produto prod : listaProdutos) {
            dao.cadastrar(prod);
        }

        List<Produto> listaProdutosBD = new ArrayList<Produto>(dao.buscarTodos("tb_produtos"));
        assertEquals(listaProdutos.size(), listaProdutosBD.size());

        int qtdDel = 0;
        for (Produto prod2 : listaProdutosBD) {
            dao.excluir(prod2);
            qtdDel++;
        }

        assertEquals(listaProdutos.size(), qtdDel);
    }

    @Test
    public void atualizarCliente() throws Exception {
        IProdutoDAO dao = new ProdutoDAO();

        Produto produto = new Produto("01", "Xbox Series S", 15);
        dao.cadastrar(produto);

        Produto produtoBD = dao.consultar(produto.getCodigo());
        assertEquals("Xbox Series S", produtoBD.getNome());

        produto.setNome("Xbox SX");
        dao.atualizar(produto);

        produtoBD = dao.consultar(produto.getCodigo());
        assertEquals("Xbox SX", produtoBD.getNome());

        Integer qtdDel = dao.excluir(produto);
        assertNotNull(qtdDel);
    }
}
