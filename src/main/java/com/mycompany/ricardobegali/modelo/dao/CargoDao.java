/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.modelo.dao;

import com.mycompany.ricardobegali.modelo.entidade.Cargo;
import com.mycompany.ricardobegali.modelo.dao.GenericoDAO;
import java.sql.ResultSet;
import java.sql.SQLException;


import java.util.List;
/**
 *
 * @author 17891291683
 */
public class CargoDao extends GenericoDAO<Cargo> {
   
         public void salvar (Cargo objCargo){
        String sql = "INSERT INTO cargo(nomeCargo, SalarioBase) VALUES(?,?)";
        save (sql, objCargo.getNomeCargo(),objCargo.getSalarioBase());
    }
    public void alterar (Cargo objCargo){
        String sql = "UPDATE cargo SET nomeCargo=?, salarioBase=? WHERE codigoCargo=?";   
        save(sql, objCargo.getNomeCargo(), objCargo.getSalarioBase(), objCargo.getCodigoCargo());
        
    }
    public void excluir (Cargo objCargo){
        String sql = "DELETE FROM cargo WHERE codigoCargo=?";   
        save(sql, objCargo.getCodigoCargo());
        
    }
    public List<Cargo> buscarTodosCargos(){
        String sql = "SELECT * FROM cargo";
        return buscarTodos(sql, new CargoRowMapper());
    }
    
    public Cargo buscarCargoPorId(int id){
        String sql = "SELECT * FROM cargo WHERE codigoCargo=?";
       return buscarPorId(sql, new CargoRowMapper(), id);
    }
    public static class CargoRowMapper implements RowMapper<Cargo>{

        @Override
        public Cargo mapRow(ResultSet rs) throws SQLException {
        Cargo objCargo = new Cargo();
        
        objCargo.setCodigoCargo(rs.getInt("codigoCargo"));
        objCargo.setNomeCargo(rs.getString("nomeCargo"));
        objCargo.setSalarioBase(rs.getString("SalarioBase"));
        
            System.out.println("Mapeando o objeto: "+objCargo.toString());
            
            return objCargo;
    }
}
}
