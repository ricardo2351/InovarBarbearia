/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.ClienteDao;
import com.mycompany.ricardobegali.modelo.entidade.Cliente;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    String codigoCliente = "", nomeCliente = "", telefoneCliente = "",
            emailCliente = "", generoCliente = "", cpfCliente = "", dataNascimentoCliente = "", opcao = "";
    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codigoCliente = request.getParameter("codigoCliente");
            nomeCliente = request.getParameter("nomeCliente");
            telefoneCliente = request.getParameter("telefoneCliente");
            emailCliente = request.getParameter("emailCliente");
            generoCliente = request.getParameter("generoCliente");
            cpfCliente = request.getParameter("cpfCliente");
            dataNascimentoCliente = request.getParameter("dataNascimentoCliente");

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
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setGeneroCliente(generoCliente);
        objCliente.setCpfCliente(cpfCliente);
        if (dataNascimentoCliente != null && !dataNascimentoCliente.isEmpty()) {
            objCliente.setDataNascimentoCliente(LocalDate.parse(dataNascimentoCliente));
        } else {
            objCliente.setDataNascimentoCliente(null);
        }
        objClienteDao.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso ");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Cliente> listaCliente = objClienteDao.buscarTodosClientes();
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCliente", codigoCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("emailCliente", emailCliente);
        request.setAttribute("generoCliente", generoCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("dataNascimentoCliente", dataNascimentoCliente);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);

    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodigoCliente(Integer.valueOf(codigoCliente));
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setGeneroCliente(generoCliente);
        objCliente.setCpfCliente(cpfCliente);
        if (dataNascimentoCliente != null && !dataNascimentoCliente.isEmpty()) {
            objCliente.setDataNascimentoCliente(LocalDate.parse(dataNascimentoCliente));
        } else {
            objCliente.setDataNascimentoCliente(null);
        }
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCliente", codigoCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("emailCliente", emailCliente);
        request.setAttribute("generoCliente", generoCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("dataNascimentoCliente", dataNascimentoCliente);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);

    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objCliente.setCodigoCliente(Integer.valueOf(codigoCliente));
        objClienteDao.excluir(objCliente);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCliente", 0);
        request.setAttribute("nomeCliente", "");
        request.setAttribute("telefoneCliente", "");
        request.setAttribute("emailCliente", "");
        request.setAttribute("generoCliente", "");
        request.setAttribute("cpfCliente", "");
        request.setAttribute("dataNascimentoCliente", "");
        request.setAttribute("opcao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}