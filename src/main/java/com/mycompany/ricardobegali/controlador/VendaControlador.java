/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.ClienteDao;
import com.mycompany.ricardobegali.modelo.dao.FuncionarioDao;
import com.mycompany.ricardobegali.modelo.dao.ItemVendaDao;
import com.mycompany.ricardobegali.modelo.dao.ProdutoDao;
import com.mycompany.ricardobegali.modelo.dao.VendaDao;
import com.mycompany.ricardobegali.modelo.entidade.ItemVenda;
import com.mycompany.ricardobegali.modelo.entidade.Produto;
import com.mycompany.ricardobegali.modelo.entidade.Venda;
import com.mycompany.ricardobegali.modelo.entidade.Pagamento;
import com.mycompany.ricardobegali.modelo.dao.PagamentoDao;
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

@WebServlet(WebConstante.BASE_PATH + "/VendaControlador")
public class VendaControlador extends HttpServlet {

    String codigoCaixa = "", codigoCliente = "", codigoFuncionario = "", dataVenda = "",
            codigoProduto = "", quantidade = "", codItemVenda = "", opcao = "";

    VendaDao objVendaDao = new VendaDao();
    PagamentoDao objPagamentoDao = new PagamentoDao();
    ItemVendaDao objItemVendaDao = new ItemVendaDao();
    ClienteDao objClienteDao = new ClienteDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    ProdutoDao objProdutoDao = new ProdutoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cancelar";
            }

            codigoCaixa = request.getParameter("codigoCaixa");
            codigoCliente = request.getParameter("codigoCliente");
            codigoFuncionario = request.getParameter("codigoFuncionario");
            dataVenda = request.getParameter("dataVenda");
            codigoProduto = request.getParameter("codigoProduto");
            quantidade = request.getParameter("quantidade");
            codItemVenda = request.getParameter("codItemVenda");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "vender":
                    vender(request, response);
                    break;
                case "remover":
                    remover(request, response);
                    break;
                case "finalizar":
                    finalizar(request, response);
                    break;
                case "cancelarVenda":
                    cancelarVenda(request, response);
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
            response.getWriter().println("Erro: " + ex.getMessage());
        }
    }

    /**
     * Abre um novo caixa: cria o cabeçalho da venda (cliente + funcionário +
     * data) e passa a exibir a tela de inclusão de produtos.
     */
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Venda objVenda = new Venda();
        objVenda.getCliente().setCodigoCliente(Integer.valueOf(codigoCliente));
        objVenda.getFuncionario().setCodFuncionario(Integer.valueOf(codigoFuncionario));
        objVenda.getFuncionario().setCargo(objFuncionarioDao.buscarFuncionarioPorId(Integer.valueOf(codigoFuncionario)).getCargo());
        objVenda.setDataHora(dataVenda != null && !dataVenda.isEmpty() ? LocalDate.parse(dataVenda) : LocalDate.now());
        objVenda.setValorTotal(0.0);

        objVendaDao.salvar(objVenda);
        int novoCodVenda = objVendaDao.getLastId();

        request.setAttribute("mensagem", "Caixa aberto com sucesso");
        encaminharPaginaCaixaAberto(request, response, novoCodVenda, codigoCliente, dataVenda);
    }

    /**
     * Adiciona um produto (com quantidade) ao carrinho da venda em aberto.
     */
    protected void vender(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codVenda = Integer.valueOf(codigoCaixa);
        Produto objProduto = objProdutoDao.buscarProdutoPorId(Integer.valueOf(codigoProduto));

        ItemVenda objItemVenda = new ItemVenda();
        objItemVenda.setCodVenda(codVenda);
        objItemVenda.setProduto(objProduto);
        objItemVenda.setPrecoUnitario(objProduto.getValorVenda());
        objItemVenda.setQuantidade(Integer.valueOf(quantidade));
        objItemVenda.setCodItemVenda(objItemVendaDao.proximoCodItem(codVenda));

        objItemVendaDao.salvar(objItemVenda);

        request.setAttribute("mensagem", "Item de venda cadastrado com sucesso");
        encaminharPaginaCaixaAberto(request, response, codVenda, codigoCliente, dataVenda);
    }

    /**
     * Remove um item já lançado no carrinho da venda em aberto.
     */
    protected void remover(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codVenda = Integer.valueOf(codigoCaixa);
        objItemVendaDao.excluir(codVenda, Integer.valueOf(codItemVenda));

        request.setAttribute("mensagem", "Item removido com sucesso");
        encaminharPaginaCaixaAberto(request, response, codVenda, codigoCliente, dataVenda);
    }

    /**
     * Fecha a venda: soma os itens lançados, grava o valorTotal e volta para
     * a tela inicial do caixa.
     */
    protected void finalizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tipoPagamento = request.getParameter("tipoPagamento");
        int codVenda = Integer.valueOf(codigoCaixa);
        List<ItemVenda> itens = objItemVendaDao.buscarItensPorVenda(codVenda);

        double total = 0.0;
        for (ItemVenda item : itens) {
            total += item.getSubtotal();
        }
        objVendaDao.atualizarValorTotal(codVenda, total);

        // Salvar informações de pagamento
        Pagamento objPagamento = new Pagamento();
        objPagamento.setTipoPagamento(tipoPagamento);
        objPagamento.getVenda().setCodVenda(codVenda);
        objPagamento.setCliente(objClienteDao.buscarClientePorId(Integer.valueOf(codigoCliente))); // codigoCliente is available from class fields
        objPagamentoDao.salvar(objPagamento);

        request.setAttribute("mensagem", "Venda Finalizada");
        encaminharPaginaCaixaFechado(request, response);
    }

    /**
     * Cancela a venda em aberto: apaga os itens lançados e a própria venda,
     * voltando para a tela inicial do caixa.
     */
    protected void cancelarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codVenda = Integer.valueOf(codigoCaixa);
        objItemVendaDao.excluirTodosDaVenda(codVenda);
        objVendaDao.excluir(codVenda);

        request.setAttribute("mensagem", "Venda cancelada");
        encaminharPaginaCaixaFechado(request, response);
    }

    /**
     * Estado inicial da tela (nenhuma venda em aberto): mostra apenas os
     * combos de cliente/funcionário/data para abrir um novo caixa.
     */
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        encaminharPaginaCaixaFechado(request, response);
    }

    private void encaminharPaginaCaixaFechado(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoCaixa", 0);
        request.setAttribute("codigoCliente", "");
        request.setAttribute("codigoFuncionario", "");
        request.setAttribute("dataVenda", LocalDate.now().toString());
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCaixa.jsp");
        dispatcher.forward(request, response);
    }

    private void encaminharPaginaCaixaAberto(HttpServletRequest request, HttpServletResponse response, int codVenda, String codCliente, String data) throws ServletException, IOException {
        request.setAttribute("codigoCaixa", codVenda);
        request.setAttribute("codigoCliente", codCliente);
        request.setAttribute("dataVenda", data != null && !data.isEmpty() ? data : LocalDate.now().toString());
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaProduto", objProdutoDao.buscarTodosProdutos());

        List<ItemVenda> listaItemVenda = objItemVendaDao.buscarItensPorVenda(codVenda);
        request.setAttribute("listaItemVenda", listaItemVenda);

        double total = 0.0;
        for (ItemVenda item : listaItemVenda) {
            total += item.getSubtotal();
        }
        request.setAttribute("valorTotalAtual", total);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCaixa.jsp");
        dispatcher.forward(request, response);
    }
}
