package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Pagamento;
import com.mycompany.ricardobegali.modelo.entidade.Venda;
import com.mycompany.ricardobegali.modelo.entidade.Cliente;
import com.mycompany.ricardobegali.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PagamentoDao extends GenericoDAO<Pagamento> {

    public void salvar(Pagamento objPagamento) {
        String sql = "INSERT INTO pagamento(tipoPagamento, venda_codVenda, funcionario_codFuncionario) VALUES(?,?,?)";
        save(sql,
                objPagamento.getTipoPagamento(),
                objPagamento.getVenda().getCodVenda(),
                objPagamento.getFuncionario().getCodFuncionario()
        );
    }

    public void alterar(Pagamento objPagamento) {
        String sql = "UPDATE pagamento SET tipoPagamento=?, venda_codVenda=?, funcionario_codFuncionario=? WHERE codPagamento=?";
        save(sql,
                objPagamento.getTipoPagamento(),
                objPagamento.getVenda().getCodVenda(),
                objPagamento.getFuncionario().getCodFuncionario(),
                objPagamento.getCodPagamento()
        );
    }

    public void excluir(Pagamento objPagamento) {
        String sql = "DELETE FROM pagamento WHERE codPagamento=?";
        save(sql, objPagamento.getCodPagamento());
    }

    public List<Pagamento> buscarTodosPagamentos() {
        String sql = "SELECT * FROM pagamento";
        return buscarTodos(sql, new PagamentoRowMapper());
    }

    public Pagamento buscarPagamentoPorId(int id) {
        String sql = "SELECT * FROM pagamento WHERE codPagamento=?";
        return buscarPorId(sql, new PagamentoRowMapper(), id);
    }

    public static class PagamentoRowMapper implements RowMapper<Pagamento> {

        @Override
        public Pagamento mapRow(ResultSet rs) throws SQLException {
            Pagamento objPagamento = new Pagamento();
            objPagamento.setCodPagamento(rs.getInt("codPagamento"));
            objPagamento.setTipoPagamento(rs.getString("tipoPagamento"));

            // Buscar Venda
            VendaDao vendaDao = new VendaDao();
            Venda venda = vendaDao.buscarVendaPorId(rs.getInt("venda_codVenda"));
            objPagamento.setVenda(venda);
            
            // Buscar Funcionario
            FuncionarioDao funcionarioDao = new FuncionarioDao();
            Funcionario funcionario = funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_codFuncionario"));
            objPagamento.setFuncionario(funcionario);
            
            // Cliente vem da venda
            objPagamento.setCliente(venda.getCliente());

            return objPagamento;
        }
    }
}