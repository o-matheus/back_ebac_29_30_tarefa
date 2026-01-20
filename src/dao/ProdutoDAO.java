package dao;

import dao.jdbc.ConnectionFactory;
import domain.Cliente;
import domain.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO implements IProdutoDAO{
    @Override
    public Integer cadastrar(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "INSERT INTO tb_produtos (nome, codigo, quantidade) values(?, ?, ?)";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, p.getNome());
            stm.setString(2, p.getCodigo());
            stm.setInt(3, p.getQuantidade());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public Produto consultar(String codigo) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        Produto produto = null;

        String sql = "SELECT * FROM tb_produtos where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, codigo);
            rs = stm.executeQuery();
            if (rs.next()) {
                produto = new Produto();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setCodigo(rs.getString("codigo"));
                produto.setQuantidade(rs.getInt("quantidade"));
            }
            return produto;
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public Integer atualizar(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "UPDATE tb_produtos set nome = ? where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, p.getNome());
            stm.setString(2, p.getCodigo());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public List<Produto> buscarTodos(String tabela) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Produto> listaProdutos = new ArrayList<>();

        String sql = String.format("SELECT * FROM %s", tabela);

        try{
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            rs = stm.executeQuery();
            while (rs.next()) {
                Produto produto;
                produto = new Produto();
                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setCodigo(rs.getString("codigo"));
                listaProdutos.add(produto);
            }
            return listaProdutos;
        }catch (Exception e) {
            throw  e;
        } finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public Integer excluir(Produto p) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "DELETE FROM tb_produtos where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, p.getCodigo());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    public void fecharConexao(PreparedStatement prep, Connection connection) throws SQLException {
        if (prep != null && !prep.isClosed()) {
            prep.close();
        }
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
