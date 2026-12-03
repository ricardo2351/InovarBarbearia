/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.CargoDao;
import com.mycompany.ricardobegali.modelo.dao.FuncionarioDao;
import com.mycompany.ricardobegali.modelo.entidade.Cargo;
import com.mycompany.ricardobegali.modelo.entidade.Funcionario;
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

@WebServlet(WebConstante.BASE_PATH + "/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet {

    String codFuncionario = "", nomeFuncionario = "", cpfFuncionario = "", telefoneFuncionario = "",
            dataAdmissao = "", dataDemissao = "", dataNascimentoFuncionario = "", salarioFuncionario = "",
            enderecoFuncionario = "", emailFuncionario = "", carteiraTrabalho = "", codigoCargo = "", opcao = "";
    Funcionario objFuncionario = new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    Cargo objCargo = new Cargo();
    CargoDao objCargoDao = new CargoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codFuncionario = request.getParameter("codFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            cpfFuncionario = request.getParameter("cpfFuncionario");
            telefoneFuncionario = request.getParameter("telefoneFuncionario");
            dataAdmissao = request.getParameter("dataAdmissao");
            dataDemissao = request.getParameter("dataDemissao");
            dataNascimentoFuncionario = request.getParameter("dataNascimentoFuncionario");
            salarioFuncionario = request.getParameter("salarioFuncionario");
            enderecoFuncionario = request.getParameter("enderecoFuncionario");
            emailFuncionario = request.getParameter("emailFuncionario");
            carteiraTrabalho = request.getParameter("carteiraTrabalho");
            codigoCargo = request.getParameter("codigoCargo");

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
                    throw new IllegalArgumentException("opção inválida: " + opcao);
            }

        } catch (NumberFormatException ex) { //lida com os erros de conversão numérica
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) { //lida com os erros de parâmetros ausentes
            response.getWriter().println("Erro: um ou mais parâmetros ausentes. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setTelefoneFuncionario(telefoneFuncionario);
        objFuncionario.setDataAdmissao(dataAdmissao != null && !dataAdmissao.isEmpty() ? LocalDate.parse(dataAdmissao) : null);
        objFuncionario.setDataDemissao(dataDemissao != null && !dataDemissao.isEmpty() ? LocalDate.parse(dataDemissao) : null);
        objFuncionario.setDataNascimentoFuncionario(dataNascimentoFuncionario != null && !dataNascimentoFuncionario.isEmpty() ? LocalDate.parse(dataNascimentoFuncionario) : null);
        objFuncionario.setSalarioFuncionario(Double.valueOf(salarioFuncionario));
        objFuncionario.setEnderecoFuncionario(enderecoFuncionario);
        objFuncionario.setEmailFuncionario(emailFuncionario);
        objFuncionario.setCarteiraTrabalho(carteiraTrabalho);
        objFuncionario.getCargo().setCodigoCargo(Integer.valueOf(codigoCargo));

        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<Cargo> listaCargo = objCargoDao.buscarTodosCargos();
        request.setAttribute("listaCargo", listaCargo);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("telefoneFuncionario", telefoneFuncionario);
        request.setAttribute("dataAdmissao", dataAdmissao);
        request.setAttribute("dataDemissao", dataDemissao);
        request.setAttribute("dataNascimentoFuncionario", dataNascimentoFuncionario);
        request.setAttribute("salarioFuncionario", salarioFuncionario);
        request.setAttribute("enderecoFuncionario", enderecoFuncionario);
        request.setAttribute("emailFuncionario", emailFuncionario);
        request.setAttribute("carteiraTrabalho", carteiraTrabalho);
        request.setAttribute("codigoCargo", codigoCargo);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setTelefoneFuncionario(telefoneFuncionario);
        objFuncionario.setDataAdmissao(dataAdmissao != null && !dataAdmissao.isEmpty() ? LocalDate.parse(dataAdmissao) : null);
        objFuncionario.setDataDemissao(dataDemissao != null && !dataDemissao.isEmpty() ? LocalDate.parse(dataDemissao) : null);
        objFuncionario.setDataNascimentoFuncionario(dataNascimentoFuncionario != null && !dataNascimentoFuncionario.isEmpty() ? LocalDate.parse(dataNascimentoFuncionario) : null);
        objFuncionario.setSalarioFuncionario(Double.valueOf(salarioFuncionario));
        objFuncionario.setEnderecoFuncionario(enderecoFuncionario);
        objFuncionario.setEmailFuncionario(emailFuncionario);
        objFuncionario.setCarteiraTrabalho(carteiraTrabalho);
        objFuncionario.getCargo().setCodigoCargo(Integer.valueOf(codigoCargo));

        objFuncionarioDao.alterar(objFuncionario);
        request.setAttribute("mensagem", "Funcionário alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("telefoneFuncionario", telefoneFuncionario);
        request.setAttribute("dataAdmissao", dataAdmissao);
        request.setAttribute("dataDemissao", dataDemissao);
        request.setAttribute("dataNascimentoFuncionario", dataNascimentoFuncionario);
        request.setAttribute("salarioFuncionario", salarioFuncionario);
        request.setAttribute("enderecoFuncionario", enderecoFuncionario);
        request.setAttribute("emailFuncionario", emailFuncionario);
        request.setAttribute("carteiraTrabalho", carteiraTrabalho);
        request.setAttribute("codigoCargo", codigoCargo);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", 0);
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("cpfFuncionario", "");
        request.setAttribute("telefoneFuncionario", "");
        request.setAttribute("dataAdmissao", "");
        request.setAttribute("dataDemissao", "");
        request.setAttribute("dataNascimentoFuncionario", "");
        request.setAttribute("salarioFuncionario", "");
        request.setAttribute("enderecoFuncionario", "");
        request.setAttribute("emailFuncionario", "");
        request.setAttribute("carteiraTrabalho", "");
        request.setAttribute("codigoCargo", 0);
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
