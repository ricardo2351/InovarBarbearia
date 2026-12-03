/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.AgendamentoServico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AgendamentoServicoDao extends GenericoDAO<AgendamentoServico> {

    private ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    public void salvar(AgendamentoServico objAgendamentoServico) {
        String sql = "INSERT INTO agendamentoservico(codAgendamento_servico, agendamento_codAgendamento, servico_codServico, preco, descricaoPersonalizada) VALUES(?,?,?,?,?)";
        save(sql,
                objAgendamentoServico.getCodAgendamentoServico(),
                objAgendamentoServico.getCodAgendamento(),
                objAgendamentoServico.getServico().getCodigoServico(),
                objAgendamentoServico.getPreco(),
                objAgendamentoServico.getDescricaoPersonalizada()
        );
    }

    public void excluir(Integer codAgendamento, Integer codAgendamentoServico) {
        String sql = "DELETE FROM agendamentoservico WHERE agendamento_codAgendamento=? AND codAgendamento_servico=?";
        save(sql, codAgendamento, codAgendamentoServico);
    }

    public void excluirTodosDoAgendamento(Integer codAgendamento) {
        String sql = "DELETE FROM agendamentoservico WHERE agendamento_codAgendamento=?";
        save(sql, codAgendamento);
    }

    public List<AgendamentoServico> buscarServicosPorAgendamento(int codAgendamento) {
        // GenericoDAO.buscarTodos nao aceita parametros; como codAgendamento e um int
        // (nao texto livre vindo do usuario), montar o SQL diretamente aqui nao apresenta risco de SQL injection.
        String sql = "SELECT * FROM agendamentoservico WHERE agendamento_codAgendamento=" + codAgendamento + " ORDER BY codAgendamento_servico";
        return buscarTodos(sql, new AgendamentoServicoRowMapper());
    }

    /**
     * Calcula o proximo codAgendamento_servico dentro do agendamento
     * informado (a tabela agendamentoservico nao possui AUTO_INCREMENT para
     * essa coluna).
     */
    public int proximoCodServico(int codAgendamento) {
        String sql = "SELECT COALESCE(MAX(codAgendamento_servico), 0) + 1 AS proximo FROM agendamentoservico WHERE agendamento_codAgendamento=?";
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int proximo = 1;
        try {
            con = connectionFactory.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, codAgendamento);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                proximo = rs.getInt("proximo");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return proximo;
    }

    private static class AgendamentoServicoRowMapper implements RowMapper<AgendamentoServico> {

        ServicoDao servicoDao = new ServicoDao();

        @Override
        public AgendamentoServico mapRow(ResultSet rs) throws SQLException {
            AgendamentoServico objAgendamentoServico = new AgendamentoServico();

            objAgendamentoServico.setCodAgendamentoServico(rs.getInt("codAgendamento_servico"));
            objAgendamentoServico.setCodAgendamento(rs.getInt("agendamento_codAgendamento"));
            objAgendamentoServico.setServico(servicoDao.buscarServicoPorId(rs.getInt("servico_codServico")));
            objAgendamentoServico.setPreco(rs.getDouble("preco"));
            objAgendamentoServico.setDescricaoPersonalizada(rs.getString("descricaoPersonalizada"));

            System.out.println("Mapeando o objeto AgendamentoServico: " + objAgendamentoServico.toString());

            return objAgendamentoServico;
        }
    }
}
