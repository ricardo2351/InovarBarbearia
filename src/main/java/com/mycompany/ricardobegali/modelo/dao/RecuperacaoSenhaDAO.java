package com.mycompany.ricardobegali.modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;


public class RecuperacaoSenhaDAO {

  private final UsuarioDAO usuarioDAO = new UsuarioDAO();

  
  public boolean criarToken(int usuarioId, String tokenHash, Timestamp expiraEm) {
    String invalidaAnteriores =
        "UPDATE recuperacao_senha SET usado = 1 WHERE usuario_id = ? AND usado = 0";
    String insere =
        "INSERT INTO recuperacao_senha (usuario_id, token_hash, expira_em, usado) VALUES (?, ?, ?,"
            + " 0)";
    try (Connection con = ConnectionFactory.getInstance().getConnection()) {
      con.setAutoCommit(false);
      try (PreparedStatement p1 = con.prepareStatement(invalidaAnteriores);
          PreparedStatement p2 = con.prepareStatement(insere)) {
        p1.setInt(1, usuarioId);
        p1.executeUpdate();

        p2.setInt(1, usuarioId);
        p2.setString(2, tokenHash);
        p2.setTimestamp(3, expiraEm);
        p2.executeUpdate();
        con.commit();
        return true;
      } catch (SQLException e) {
        con.rollback();
        throw e;
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

 
  public boolean tokenValido(String tokenHash) {
    String sql =
        "SELECT 1 FROM recuperacao_senha WHERE token_hash = ? AND usado = 0 AND expira_em > ?";
    try (Connection con = ConnectionFactory.getInstance().getConnection();
        PreparedStatement stmt = con.prepareStatement(sql)) {
      stmt.setString(1, tokenHash);
      stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
      try (ResultSet rs = stmt.executeQuery()) {
        return rs.next();
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

  
  public boolean redefinirSenha(String tokenHash, String novaSenhaHash) {
    String busca =
        "SELECT usuario_id FROM recuperacao_senha WHERE token_hash = ? AND usado = 0 AND expira_em"
            + " > ? FOR UPDATE";
    String invalida = "UPDATE recuperacao_senha SET usado = 1 WHERE usuario_id = ? AND usado = 0";

    try (Connection con = ConnectionFactory.getInstance().getConnection()) {
      con.setAutoCommit(false);
      try {
        int usuarioId;
        try (PreparedStatement stmt = con.prepareStatement(busca)) {
          stmt.setString(1, tokenHash);
          stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
          try (ResultSet rs = stmt.executeQuery()) {
            if (!rs.next()) {
              con.rollback();
              return false;
            }
            usuarioId = rs.getInt("usuario_id");
          }
        }

        usuarioDAO.atualizarSenha(con, usuarioId, novaSenhaHash);

      
        try (PreparedStatement stmt = con.prepareStatement(invalida)) {
          stmt.setInt(1, usuarioId);
          stmt.executeUpdate();
        }

        con.commit();
        return true;
      } catch (SQLException e) {
        con.rollback();
        throw e;
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }
}
