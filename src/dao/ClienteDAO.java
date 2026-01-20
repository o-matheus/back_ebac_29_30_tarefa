package dao;

import dao.jdbc.ConnectionFactory;
import domain.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements IClienteDAO {
    @Override
    public Integer cadastrar(Cliente cliente) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "INSERT INTO tb_clientes (nome, codigo) values(?, ?)";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, cliente.getNome());
            stm.setString(2, cliente.getCodigo());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public Cliente consultar(String codigo) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        Cliente cliente = null;

        String sql = "SELECT * FROM tb_clientes where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, codigo);
            rs = stm.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCodigo(rs.getString("codigo"));
            }
            return cliente;
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }

    }

    @Override
    public Integer atualizar(Cliente cliente) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "UPDATE tb_clientes set nome = ? where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, cliente.getNome());
            stm.setString(2, cliente.getCodigo());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    @Override
    public Integer excluir(Cliente cliente) throws Exception  {
        Connection connection = null;
        PreparedStatement stm = null;
        String sql = "DELETE FROM tb_clientes where codigo = ?";
        try {
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            stm.setString(1, cliente.getCodigo());
            return stm.executeUpdate();
        }catch (Exception e) {
            throw e;
        }finally {
            fecharConexao(stm, connection);
        }
    }

    public List<Cliente> buscarTodos(String tabela) throws Exception {
        Connection connection = null;
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Cliente> listaClientes = new ArrayList<>();


        String sql = String.format("SELECT * FROM %s", tabela);

        try{
            connection = ConnectionFactory.getConnection();
            stm = connection.prepareStatement(sql);
            rs = stm.executeQuery();
            while (rs.next()) {
                Cliente cliente;
                cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setCodigo(rs.getString("codigo"));
                listaClientes.add(cliente);
            }
            return listaClientes;
        }catch (Exception e) {
            throw  e;
        } finally {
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
