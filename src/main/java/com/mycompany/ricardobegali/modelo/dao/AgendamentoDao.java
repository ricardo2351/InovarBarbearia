/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Agendamento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

public class AgendamentoDao extends GenericoDAO<Agendamento> {

    public void salvar(Agendamento objAgendamento) {
        String sql = "INSERT INTO agendamento(dataHoraInicio, dataHoraFim, status, cliente_codCliente, funcionario_codFuncionario) VALUES(?,?,?,?,?)";
        save(sql,
                objAgendamento.getDataHoraInicio() != null ? Timestamp.valueOf(objAgendamento.getDataHoraInicio()) : null,
                objAgendamento.getDataHoraFim() != null ? Timestamp.valueOf(objAgendamento.getDataHoraFim()) : null,
                objAgendamento.getStatus(),
                objAgendamento.getCliente().getCodigoCliente(),
                objAgendamento.getFuncionario().getCodFuncionario()
        );
    }

    /**
     * Recalcula/atualiza a dataHoraFim do agendamento (usado sempre que um
     * serviço é adicionado ou removido do agendamento em aberto).
     */
    public void atualizarDataHoraFim(Integer codAgendamento, java.time.LocalDateTime dataHoraFim) {
        String sql = "UPDATE agendamento SET dataHoraFim=? WHERE codAgendamento=?";
        save(sql, dataHoraFim != null ? Timestamp.valueOf(dataHoraFim) : null, codAgendamento);
    }

    public void atualizarStatus(Integer codAgendamento, String status) {
        String sql = "UPDATE agendamento SET status=? WHERE codAgendamento=?";
        save(sql, status, codAgendamento);
    }

    public void excluir(Integer codAgendamento) {
        String sql = "DELETE FROM agendamento WHERE codAgendamento=?";
        save(sql, codAgendamento);
    }

    public List<Agendamento> buscarTodosAgendamentos() {
        String sql = "SELECT * FROM agendamento ORDER BY dataHoraInicio DESC";
        return buscarTodos(sql, new AgendamentoRowMapper());
    }

    public Agendamento buscarAgendamentoPorId(int id) {
        String sql = "SELECT * FROM agendamento WHERE codAgendamento=?";
        return buscarPorId(sql, new AgendamentoRowMapper(), id);
    }

    private static class AgendamentoRowMapper implements RowMapper<Agendamento> {

        ClienteDao clienteDao = new ClienteDao();
        FuncionarioDao funcionarioDao = new FuncionarioDao();
        AgendamentoServicoDao agendamentoServicoDao = new AgendamentoServicoDao();

        @Override
        public Agendamento mapRow(ResultSet rs) throws SQLException {
            Agendamento objAgendamento = new Agendamento();

            objAgendamento.setCodAgendamento(rs.getInt("codAgendamento"));

            Timestamp inicio = rs.getTimestamp("dataHoraInicio");
            objAgendamento.setDataHoraInicio(inicio != null ? inicio.toLocalDateTime() : null);

            Timestamp fim = rs.getTimestamp("dataHoraFim");
            objAgendamento.setDataHoraFim(fim != null ? fim.toLocalDateTime() : null);

            objAgendamento.setStatus(rs.getString("status"));
            objAgendamento.setCliente(clienteDao.buscarClientePorId(rs.getInt("cliente_codCliente")));
            objAgendamento.setFuncionario(funcionarioDao.buscarFuncionarioPorId(rs.getInt("funcionario_codFuncionario")));
            objAgendamento.setServicos(agendamentoServicoDao.buscarServicosPorAgendamento(objAgendamento.getCodAgendamento()));

            System.out.println("Mapeando o objeto Agendamento: " + objAgendamento.toString());

            return objAgendamento;
        }
    }
}
