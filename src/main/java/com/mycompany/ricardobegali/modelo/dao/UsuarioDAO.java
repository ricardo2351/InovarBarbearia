package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;


public class UsuarioDAO extends GenericoDAO<Usuario> {

  private static final String COLUNAS = "id, nomeusuario, senhahash, email";

  private static class UsuarioRowMapper implements RowMapper<Usuario> {
    @Override
    public Usuario mapRow(ResultSet rs) throws SQLException {
      return new Usuario(
          rs.getInt("id"),
          rs.getString("nomeusuario"),
          rs.getString("senhahash"),
          rs.getString("email"));
    }
  }

  
  public Usuario buscarUsuarioPorNomeUsuario(String nomeUsuario) {
    String sql = "SELECT " + COLUNAS + " FROM usuario WHERE nomeusuario = ?";
    return buscarPorId(sql, new UsuarioRowMapper(), nomeUsuario);
  }


  public Usuario buscarUsuarioPorEmail(String email) {
    String sql = "SELECT " + COLUNAS + " FROM usuario WHERE email = ? LIMIT 1";
    return buscarPorId(sql, new UsuarioRowMapper(), email);
  }

  
  public boolean registrarUsuario(String nomeUsuario, String senhaSimples, String email) {
    String hashDeSenha = BCrypt.hashpw(senhaSimples, BCrypt.gensalt());

    String sql = "INSERT INTO usuario (nomeusuario, senhahash, email) VALUES (?, ?, ?)";
    try (Connection con = ConnectionFactory.getInstance().getConnection();
        PreparedStatement stmt = con.prepareStatement(sql)) {

      stmt.setString(1, nomeUsuario);
      stmt.setString(2, hashDeSenha);
      stmt.setString(3, email);
      return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

 
  public boolean atualizarSenha(int idUsuario, String novaSenhaSimples) {
    try (Connection con = ConnectionFactory.getInstance().getConnection()) {
      return atualizarSenha(con, idUsuario, BCrypt.hashpw(novaSenhaSimples, BCrypt.gensalt()));
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

  
  boolean atualizarSenha(Connection con, int idUsuario, String novoHash) throws SQLException {
    String sql = "UPDATE usuario SET senhahash = ? WHERE id = ?";
    try (PreparedStatement stmt = con.prepareStatement(sql)) {
      stmt.setString(1, novoHash);
      stmt.setInt(2, idUsuario);
      return stmt.executeUpdate() > 0;
    }
  }
}
