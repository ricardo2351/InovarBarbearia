/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.ItemVenda;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemVendaDao extends GenericoDAO<ItemVenda> {

    private ConnectionFactory connectionFactory = ConnectionFactory.getInstance();

    public void salvar(ItemVenda objItemVenda) {
        String sql = "INSERT INTO itemvenda(codItemVenda, venda_codVenda, produto_codProduto, precoUnitario, quantidade) VALUES(?,?,?,?,?)";
        save(sql,
                objItemVenda.getCodItemVenda(),
                objItemVenda.getCodVenda(),
                objItemVenda.getProduto().getCodigoProduto(),
                objItemVenda.getPrecoUnitario(),
                objItemVenda.getQuantidade()
        );
    }

    public void excluir(Integer codVenda, Integer codItemVenda) {
        String sql = "DELETE FROM itemvenda WHERE venda_codVenda=? AND codItemVenda=?";
        save(sql, codVenda, codItemVenda);
    }

    public void excluirTodosDaVenda(Integer codVenda) {
        String sql = "DELETE FROM itemvenda WHERE venda_codVenda=?";
        save(sql, codVenda);
    }

    public List<ItemVenda> buscarItensPorVenda(int codVenda) {
        // GenericoDAO.buscarTodos nao aceita parametros; como codVenda e um int (nao texto livre
        // vindo do usuario), montar o SQL diretamente aqui nao apresenta risco de SQL injection.
        String sql = "SELECT * FROM itemvenda WHERE venda_codVenda=" + codVenda;
        return buscarTodos(sql, new ItemVendaRowMapper());
    }

    /**
     * Calcula o proximo codItemVenda dentro da venda informada (a tabela
     * itemvenda nao possui AUTO_INCREMENT para essa coluna).
     */
    public int proximoCodItem(int codVenda) {
        String sql = "SELECT COALESCE(MAX(codItemVenda), 0) + 1 AS proximo FROM itemvenda WHERE venda_codVenda=?";
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        int proximo = 1;
        try {
            con = connectionFactory.getConnection();
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, codVenda);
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

    private static class ItemVendaRowMapper implements RowMapper<ItemVenda> {

        ProdutoDao produtoDao = new ProdutoDao();

        @Override
        public ItemVenda mapRow(ResultSet rs) throws SQLException {
            ItemVenda objItemVenda = new ItemVenda();

            objItemVenda.setCodItemVenda(rs.getInt("codItemVenda"));
            objItemVenda.setCodVenda(rs.getInt("venda_codVenda"));
            objItemVenda.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("produto_codProduto")));
            objItemVenda.setPrecoUnitario(rs.getDouble("precoUnitario"));
            objItemVenda.setQuantidade(rs.getInt("quantidade"));

            System.out.println("Mapeando o objeto ItemVenda: " + objItemVenda.toString());

            return objItemVenda;
        }
    }
}
