/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Venda;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VendaDao extends GenericoDAO<Venda> {

    public void salvar(Venda objVenda) {
        String sql = "INSERT INTO venda(dataHora, valorTotal, cliente_codCliente, funcionario_codFuncionario, funcionario_cargo_codCargo) VALUES(?,?,?,?,?)";
        save(sql,
                objVenda.getDataHora() != null ? Date.valueOf(objVenda.getDataHora()) : null,
                objVenda.getValorTotal(),
                objVenda.getCliente().getCodigoCliente(),
                objVenda.getFuncionario().getCodFuncionario(),
                objVenda.getFuncionario().getCargo().getCodigoCargo()
        );
    }

    public void atualizarValorTotal(Integer codVenda, Double valorTotal) {
        String sql = "UPDATE venda SET valorTotal=? WHERE codVenda=?";
        save(sql, valorTotal, codVenda);
    }

    public void excluir(Integer codVenda) {
        String sql = "DELETE FROM venda WHERE codVenda=?";
        save(sql, codVenda);
    }

    public List<Venda> buscarTodasVendas() {
        String sql = "SELECT * FROM venda ORDER BY codVenda DESC";
        return buscarTodos(sql, new VendaRowMapper());
    }

    public Venda buscarVendaPorId(int id) {
        String sql = "SELECT * FROM venda WHERE codVenda=?";
        return buscarPorId(sql, new VendaRowMapper(), id);
    }

    private static class VendaRowMapper implements RowMapper<Venda> {

        ClienteDao clienteDao = new ClienteDao();
        FuncionarioDao funcionarioDao = new FuncionarioDao();

        @Override
        public Venda mapRow(ResultSet rs) throws SQLException {
            Venda objVenda = new Venda();

            objVenda.setCodVenda(rs.getInt("codVenda"));

            Date dataHora = rs.getDate("dataHora");
            objVenda.setDataHora(dataHora != null ? dataHora.toLocalDate() : null);

            objVenda.setValorTotal(rs.getDouble("valorTotal"));
            objVenda.setCliente(clienteDao.buscarClientePorId(rs.getInt("cliente_codCliente")));
            objVenda.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_codFuncionario")));

            System.out.println("Mapeando o objeto Venda: " + objVenda.toString());

            return objVenda;
        }
    }
}
