/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Funcionario;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario> {

    public void salvar(Funcionario objFuncionario) {
        String sql = "INSERT INTO funcionario(nomeFuncionario, cpfFuncionario, telefoneFuncionario, dataAdmissao, dataDemissao, dataNascimentoFuncionario, salarioFuncionario, enderecoFuncionario, emailFuncionario, carteiraTrabalho, cargo_codCargo) VALUES(?,?,?,?,?,?,?,?,?,?,?)";
        save(sql,
                objFuncionario.getNomeFuncionario(),
                objFuncionario.getCpfFuncionario(),
                objFuncionario.getTelefoneFuncionario(),
                objFuncionario.getDataAdmissao() != null ? Date.valueOf(objFuncionario.getDataAdmissao()) : null,
                objFuncionario.getDataDemissao() != null ? Date.valueOf(objFuncionario.getDataDemissao()) : null,
                objFuncionario.getDataNascimentoFuncionario() != null ? Date.valueOf(objFuncionario.getDataNascimentoFuncionario()) : null,
                objFuncionario.getSalarioFuncionario(),
                objFuncionario.getEnderecoFuncionario(),
                objFuncionario.getEmailFuncionario(),
                objFuncionario.getCarteiraTrabalho(),
                objFuncionario.getCargo().getCodigoCargo()
        );
    }

    public void alterar(Funcionario objFuncionario) {
        String sql = "UPDATE funcionario SET nomeFuncionario=?, cpfFuncionario=?, telefoneFuncionario=?, dataAdmissao=?, dataDemissao=?, dataNascimentoFuncionario=?, salarioFuncionario=?, enderecoFuncionario=?, emailFuncionario=?, carteiraTrabalho=?, cargo_codCargo=? WHERE codFuncionario=?";
        save(sql,
                objFuncionario.getNomeFuncionario(),
                objFuncionario.getCpfFuncionario(),
                objFuncionario.getTelefoneFuncionario(),
                objFuncionario.getDataAdmissao() != null ? Date.valueOf(objFuncionario.getDataAdmissao()) : null,
                objFuncionario.getDataDemissao() != null ? Date.valueOf(objFuncionario.getDataDemissao()) : null,
                objFuncionario.getDataNascimentoFuncionario() != null ? Date.valueOf(objFuncionario.getDataNascimentoFuncionario()) : null,
                objFuncionario.getSalarioFuncionario(),
                objFuncionario.getEnderecoFuncionario(),
                objFuncionario.getEmailFuncionario(),
                objFuncionario.getCarteiraTrabalho(),
                objFuncionario.getCargo().getCodigoCargo(),
                objFuncionario.getCodFuncionario()
        );
    }

    public void excluir(Funcionario objFuncionario) {
        String sql = "DELETE FROM funcionario WHERE codFuncionario=?";
        save(sql, objFuncionario.getCodFuncionario());
    }

    public List<Funcionario> buscarTodosFuncionarios() {
        String sql = "SELECT * FROM funcionario";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        String sql = "SELECT * FROM funcionario WHERE codFuncionario=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }

    private static class FuncionarioRowMapper implements RowMapper<Funcionario> {

        CargoDao cargoDao = new CargoDao();

        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setCodFuncionario(rs.getInt("codFuncionario"));
            objFuncionario.setNomeFuncionario(rs.getString("nomeFuncionario"));
            objFuncionario.setCpfFuncionario(rs.getString("cpfFuncionario"));
            objFuncionario.setTelefoneFuncionario(rs.getString("telefoneFuncionario"));

            Date dataAdmissao = rs.getDate("dataAdmissao");
            objFuncionario.setDataAdmissao(dataAdmissao != null ? dataAdmissao.toLocalDate() : null);

            Date dataDemissao = rs.getDate("dataDemissao");
            objFuncionario.setDataDemissao(dataDemissao != null ? dataDemissao.toLocalDate() : null);

            Date dataNascimento = rs.getDate("dataNascimentoFuncionario");
            objFuncionario.setDataNascimentoFuncionario(dataNascimento != null ? dataNascimento.toLocalDate() : null);

            objFuncionario.setSalarioFuncionario(rs.getDouble("salarioFuncionario"));
            objFuncionario.setEnderecoFuncionario(rs.getString("enderecoFuncionario"));
            objFuncionario.setEmailFuncionario(rs.getString("emailFuncionario"));
            objFuncionario.setCarteiraTrabalho(rs.getString("carteiraTrabalho"));

            objFuncionario.setCargo(cargoDao.buscarCargoPorId(rs.getInt("cargo_codCargo"))); //relação entre objeto Funcionario e Cargo

            System.out.println("Mapeando o objeto: " + objFuncionario.toString());
            return objFuncionario;
        }
    }
}
