package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.PagamentoDao;
import com.mycompany.ricardobegali.modelo.dao.VendaDao;
import com.mycompany.ricardobegali.modelo.dao.FuncionarioDao;
import com.mycompany.ricardobegali.modelo.entidade.Pagamento;
import com.mycompany.ricardobegali.modelo.entidade.Venda;
import com.mycompany.ricardobegali.modelo.entidade.Funcionario;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/PagamentoControlador")
public class PagamentoControlador extends HttpServlet {

    String codPagamento = "", tipoPagamento = "", codVenda = "", codFuncionario = "", opcao = "";

    PagamentoDao objPagamentoDao = new PagamentoDao();
    VendaDao objVendaDao = new VendaDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar"; // Default option
            }

            codPagamento = request.getParameter("codPagamento");
            tipoPagamento = request.getParameter("tipoPagamento");
            codVenda = request.getParameter("codVenda");
            codFuncionario = request.getParameter("codFuncionario");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "listar":
                    listar(request, response);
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
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (NumberFormatException ex) {
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos. " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pagamento objPagamento = new Pagamento();
        objPagamento.setTipoPagamento(tipoPagamento);
        
        // Buscar a venda
        Venda objVenda = objVendaDao.buscarVendaPorId(Integer.valueOf(codVenda));
        objPagamento.setVenda(objVenda);
        
        // O cliente é obtido através da venda
        objPagamento.setCliente(objVenda.getCliente());
        
        // Buscar o funcionário
        objPagamento.setFuncionario(objFuncionarioDao.buscarFuncionarioPorId(Integer.valueOf(codFuncionario)));

        objPagamentoDao.salvar(objPagamento);

        request.setAttribute("mensagem", "Pagamento cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Pagamento> listaPagamento = objPagamentoDao.buscarTodosPagamentos();
        request.setAttribute("listaPagamento", listaPagamento);

        List<Venda> listaVenda = objVendaDao.buscarTodasVendas();
        request.setAttribute("listaVenda", listaVenda);

        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroPagamento.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pagamento objPagamento = objPagamentoDao.buscarPagamentoPorId(Integer.valueOf(codPagamento));
        request.setAttribute("codPagamento", objPagamento.getCodPagamento());
        request.setAttribute("tipoPagamento", objPagamento.getTipoPagamento());
        request.setAttribute("codVenda", objPagamento.getVenda().getCodVenda());
        request.setAttribute("codFuncionario", objPagamento.getFuncionario().getCodFuncionario());
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar!");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pagamento objPagamento = new Pagamento();
        objPagamento.setCodPagamento(Integer.valueOf(codPagamento));
        objPagamento.setTipoPagamento(tipoPagamento);
        
        // Buscar a venda
        Venda objVenda = objVendaDao.buscarVendaPorId(Integer.valueOf(codVenda));
        objPagamento.setVenda(objVenda);
        
        // O cliente é obtido através da venda
        objPagamento.setCliente(objVenda.getCliente());
        
        // Buscar o funcionário
        objPagamento.setFuncionario(objFuncionarioDao.buscarFuncionarioPorId(Integer.valueOf(codFuncionario)));

        objPagamentoDao.alterar(objPagamento);
        request.setAttribute("mensagem", "Pagamento alterado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pagamento objPagamento = objPagamentoDao.buscarPagamentoPorId(Integer.valueOf(codPagamento));
        request.setAttribute("codPagamento", objPagamento.getCodPagamento());
        request.setAttribute("tipoPagamento", objPagamento.getTipoPagamento());
        request.setAttribute("codVenda", objPagamento.getVenda().getCodVenda());
        request.setAttribute("codFuncionario", objPagamento.getFuncionario().getCodFuncionario());
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir!");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Pagamento objPagamento = new Pagamento();
        objPagamento.setCodPagamento(Integer.valueOf(codPagamento));
        objPagamentoDao.excluir(objPagamento);
        request.setAttribute("mensagem", "Pagamento excluído com sucesso!");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codPagamento", 0);
        request.setAttribute("tipoPagamento", "");
        request.setAttribute("codVenda", "");
        request.setAttribute("codFuncionario", "");
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("mensagem", "");
        encaminharPagina(request, response);
    }
}