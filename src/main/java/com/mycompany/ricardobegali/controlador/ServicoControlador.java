package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.ServicoDao;
import com.mycompany.ricardobegali.modelo.entidade.Servico;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/ServicoControlador")
public class ServicoControlador extends HttpServlet {

    String codigoServico = "", nomeServico = "", precoServico = "",
            duracaoMinutosServico = "", genero = "", descricao = "", opcao = "";
    Servico objServico = new Servico();
    ServicoDao objServicoDao = new ServicoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codigoServico = request.getParameter("codigoServico");
            nomeServico = request.getParameter("nomeServico");
            precoServico = request.getParameter("precoServico");
            duracaoMinutosServico = request.getParameter("duracaoMinutosServico");
            genero = request.getParameter("genero");
            descricao = request.getParameter("descricao");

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
        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setNomeServico(nomeServico);
        objServico.setPrecoServico(Double.parseDouble(precoServico));
        objServico.setDuracaoMinutosServico(Integer.parseInt(duracaoMinutosServico));
        objServico.setGenero(genero);
        objServico.setDescricao(descricao);
        objServicoDao.salvar(objServico);
        request.setAttribute("mensagem", "Serviço cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Servico> listaServico = objServicoDao.buscarTodosServicos();
        request.setAttribute("listaServico", listaServico);
        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroServico.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoServico", codigoServico);
        request.setAttribute("nomeServico", nomeServico);
        request.setAttribute("precoServico", precoServico);
        request.setAttribute("duracaoMinutosServico", duracaoMinutosServico);
        request.setAttribute("genero", genero);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setCodigoServico(Integer.valueOf(codigoServico));
        objServico.setNomeServico(nomeServico);
        objServico.setPrecoServico(Double.parseDouble(precoServico));
        objServico.setDuracaoMinutosServico(Integer.parseInt(duracaoMinutosServico));
        objServico.setGenero(genero);
        objServico.setDescricao(descricao);
        objServicoDao.alterar(objServico);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoServico", codigoServico);
        request.setAttribute("nomeServico", nomeServico);
        request.setAttribute("precoServico", precoServico);
        request.setAttribute("duracaoMinutosServico", duracaoMinutosServico);
        request.setAttribute("genero", genero);
        request.setAttribute("descricao", descricao);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objServico.setCodigoServico(Integer.valueOf(codigoServico));
        objServicoDao.excluir(objServico);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoServico", 0);
        request.setAttribute("nomeServico", "");
        request.setAttribute("precoServico", "");
        request.setAttribute("duracaoMinutosServico", "");
        request.setAttribute("genero", "");
        request.setAttribute("descricao", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}