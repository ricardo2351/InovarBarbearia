package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdutoDao extends GenericoDAO<Produto> {

    public void salvar(Produto objProduto) {
        String sql = "INSERT INTO produto (nomeProduto, valorCompra, valorVenda, quantidadeEstoque) VALUES (?, ?, ?, ?)";
        save(sql, 
             objProduto.getNomeProduto(), 
             objProduto.getValorCompra(), 
             objProduto.getValorVenda(), 
             objProduto.getQuantidadeEstoque());
    }

    public void alterar(Produto objProduto) {
        String sql = "UPDATE produto SET nomeProduto=?, valorCompra=?, valorVenda=?, quantidadeEstoque=? WHERE codigoProduto=?";
        save(sql, 
             objProduto.getNomeProduto(), 
             objProduto.getValorCompra(), 
             objProduto.getValorVenda(), 
             objProduto.getQuantidadeEstoque(), 
             objProduto.getCodigoProduto());
    }

    public void excluir(Produto objProduto) {
        String sql = "DELETE FROM produto WHERE codigoProduto=?";
        save(sql, objProduto.getCodigoProduto());
    }

    public List<Produto> buscarTodosProdutos() {
        String sql = "SELECT * FROM produto";
        return buscarTodos(sql, new ProdutoRowMapper());
    }

    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM produto WHERE codigoProduto=?";
        return buscarPorId(sql, new ProdutoRowMapper(), id);
    }

    public static class ProdutoRowMapper implements RowMapper<Produto> {

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
            Produto objProduto = new Produto();

            objProduto.setCodigoProduto(rs.getInt("codigoProduto"));
            objProduto.setNomeProduto(rs.getString("nomeProduto"));
            objProduto.setValorCompra(rs.getDouble("valorCompra"));
            objProduto.setValorVenda(rs.getDouble("valorVenda"));
            objProduto.setQuantidadeEstoque(rs.getInt("quantidadeEstoque"));

            System.out.println("Mapeando o objeto Produto: " + objProduto.toString());

            return objProduto;
        }
    }
}