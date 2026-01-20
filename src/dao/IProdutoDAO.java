package dao;

import domain.Produto;

import java.util.List;

public interface IProdutoDAO {

    public Integer cadastrar (Produto p) throws Exception;

    public Produto consultar(String codigo) throws Exception;

    public Integer atualizar(Produto p) throws Exception;

    public List<Produto> buscarTodos(String tabela) throws Exception;

    public Integer excluir(Produto p) throws Exception;
}
