/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 17891291683
 */
public class ClienteDao extends GenericoDAO<Cliente> {

    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO cliente(nomeCliente, telefoneCliente, emailCliente, generoCliente, cpfCliente, dataNascimentoCliente) VALUES(?,?,?,?,?,?)";
        save(sql,
                objCliente.getNomeCliente(),
                objCliente.getTelefoneCliente(),
                objCliente.getEmailCliente(),
                objCliente.getGeneroCliente(),
                objCliente.getCpfCliente(),
                objCliente.getDataNascimentoCliente() != null ? java.sql.Date.valueOf(objCliente.getDataNascimentoCliente()) : null
        );
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE cliente SET nomeCliente=?, telefoneCliente=?, emailCliente=?, generoCliente=?, cpfCliente=?, dataNascimentoCliente=? WHERE codigoCliente=?";
        save(sql,
                objCliente.getNomeCliente(),
                objCliente.getTelefoneCliente(),
                objCliente.getEmailCliente(),
                objCliente.getGeneroCliente(),
                objCliente.getCpfCliente(),
                objCliente.getDataNascimentoCliente() != null ? java.sql.Date.valueOf(objCliente.getDataNascimentoCliente()) : null,
                objCliente.getCodigoCliente()
        );
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM cliente WHERE codigoCliente=?";
        save(sql, objCliente.getCodigoCliente());
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "SELECT * FROM cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT * FROM cliente WHERE codigoCliente=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    public static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();

            objCliente.setCodigoCliente(rs.getInt("codigoCliente"));
            objCliente.setNomeCliente(rs.getString("nomeCliente"));
            objCliente.setTelefoneCliente(rs.getString("telefoneCliente"));
            objCliente.setEmailCliente(rs.getString("emailCliente"));
            objCliente.setGeneroCliente(rs.getString("generoCliente"));
            objCliente.setCpfCliente(rs.getString("cpfCliente"));

            java.sql.Date dataNascimento = rs.getDate("dataNascimentoCliente");
            if (dataNascimento != null) {
                objCliente.setDataNascimentoCliente(dataNascimento.toLocalDate());
            }

            System.out.println("Mapeando o objeto: " + objCliente.toString());

            return objCliente;
        }
    }
}
