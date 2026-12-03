/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.CargoDao;
import com.mycompany.ricardobegali.modelo.entidade.Cargo;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/CargoControlador")
public class CargoControlador extends HttpServlet {
    
    String codigoCargo = "", nomeCargo = "", salarioBase = "", opcao = "";
    Cargo objCargo = new Cargo();
    CargoDao objCargoDao = new CargoDao();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        try {
            opcao = request.getParameter("opcao");
            
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            
            codigoCargo = request.getParameter("codigoCargo");
            nomeCargo = request.getParameter("nomeCargo");
            salarioBase = request.getParameter("salarioBase");
            
            switch (opcao) {
                
                case "cadastrar":                    
                    cadastrar(request, response);                    
                    break;
                case "enviarAlterar":                    
                    enviarAlterar(request, response);                    
                    break;
                case "executarAlterar":                    
                    executarAlterar(request, response);                    
                    break;
                case "enviarExcluir":                    
                    enviarExcluir(request, response);                    
                    break;
                case "executarExcluir":                    
                    executarExcluir(request, response);                    
                    break;
                      case "cancelar":                    
                    cancelar(request, response);                    
                    break;
                default:
                    throw new IllegalArgumentException("opçao invalida: " + opcao);
            }
            
        } catch (NumberFormatException ex) { //lida com os erros de conversão numerica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) { //lida com os erros de conversão numerica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        }
    }
    
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalarioBase(salarioBase);
        objCargoDao.salvar(objCargo);
        request.setAttribute("mensagem", "Cargo cadrastada com sucesso ");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cargo> listaCargo = objCargoDao.buscarTodosCargos();
        request.setAttribute("listaCargo", listaCargo);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCargo.jsp");
        dispacher.forward(request, response);
    }
    
    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCargo", codigoCargo);
        request.setAttribute("nomeCargo", nomeCargo);
        request.setAttribute("salarioBase", salarioBase);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
        
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCargo.setCodigoCargo(Integer.valueOf(codigoCargo));
        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalarioBase(salarioBase);
        objCargoDao.alterar(objCargo);
        encaminharPagina(request, response);
    }
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCargo", codigoCargo);
        request.setAttribute("nomeCargo", nomeCargo);
        request.setAttribute("salarioBase", salarioBase);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
        
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCargo.setCodigoCargo(Integer.valueOf(codigoCargo));  
        objCargoDao.excluir(objCargo);
        encaminharPagina(request, response);
    }
    
     protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCargo", 0);
        request.setAttribute("nomeCargo", "");
        request.setAttribute("salarioBase", "");
        request.setAttribute("opcao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
         
     }
}
