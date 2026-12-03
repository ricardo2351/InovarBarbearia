package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Servico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServicoDao extends GenericoDAO<Servico> {

    public void salvar(Servico objServico) {
        String sql = "INSERT INTO servico(nomeServico, precoServico, duracaoMinutosServico, genero, descricao) VALUES(?,?,?,?,?)";
        save(sql,
                objServico.getNomeServico(),
                objServico.getPrecoServico(),
                objServico.getDuracaoMinutosServico(),
                objServico.getGenero(),
                objServico.getDescricao()
        );
    }

    public void alterar(Servico objServico) {
        String sql = "UPDATE servico SET nomeServico=?, precoServico=?, duracaoMinutosServico=?, genero=?, descricao=? WHERE codigoServico=?";
        save(sql,
                objServico.getNomeServico(),
                objServico.getPrecoServico(),
                objServico.getDuracaoMinutosServico(),
                objServico.getGenero(),
                objServico.getDescricao(),
                objServico.getCodigoServico()
        );
    }

    public void excluir(Servico objServico) {
        String sql = "DELETE FROM servico WHERE codigoServico=?";
        save(sql, objServico.getCodigoServico());
    }

    public List<Servico> buscarTodosServicos() {
        String sql = "SELECT * FROM servico";
        return buscarTodos(sql, new ServicoRowMapper());
    }

    public Servico buscarServicoPorId(int id) {
        String sql = "SELECT * FROM servico WHERE codigoServico=?";
        return buscarPorId(sql, new ServicoRowMapper(), id);
    }

    public static class ServicoRowMapper implements RowMapper<Servico> {

        @Override
        public Servico mapRow(ResultSet rs) throws SQLException {
            Servico objServico = new Servico();

            objServico.setCodigoServico(rs.getInt("codigoServico"));
            objServico.setNomeServico(rs.getString("nomeServico"));
            objServico.setPrecoServico(rs.getDouble("precoServico"));
            objServico.setDuracaoMinutosServico(rs.getInt("duracaoMinutosServico"));
            objServico.setGenero(rs.getString("genero"));
            objServico.setDescricao(rs.getString("descricao"));

            return objServico;
        }
    }
}