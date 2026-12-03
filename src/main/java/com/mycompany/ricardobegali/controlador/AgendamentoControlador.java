/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.AgendamentoDao;
import com.mycompany.ricardobegali.modelo.dao.AgendamentoServicoDao;
import com.mycompany.ricardobegali.modelo.dao.ClienteDao;
import com.mycompany.ricardobegali.modelo.dao.FuncionarioDao;
import com.mycompany.ricardobegali.modelo.dao.ServicoDao;
import com.mycompany.ricardobegali.modelo.entidade.Agendamento;
import com.mycompany.ricardobegali.modelo.entidade.AgendamentoServico;
import com.mycompany.ricardobegali.modelo.entidade.Servico;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstante.BASE_PATH + "/AgendamentoControlador")
public class AgendamentoControlador extends HttpServlet {

    String codigoAgendamento = "", codigoCliente = "", codigoFuncionario = "", dataHoraInicio = "",
            codigoServico = "", codAgendamentoServico = "", descricaoPersonalizada = "", opcao = "";

    AgendamentoDao objAgendamentoDao = new AgendamentoDao();
    AgendamentoServicoDao objAgendamentoServicoDao = new AgendamentoServicoDao();
    ClienteDao objClienteDao = new ClienteDao();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    ServicoDao objServicoDao = new ServicoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cancelar";
            }

            codigoAgendamento = request.getParameter("codigoAgendamento");
            codigoCliente = request.getParameter("codigoCliente");
            codigoFuncionario = request.getParameter("codigoFuncionario");
            dataHoraInicio = request.getParameter("dataHoraInicio");
            codigoServico = request.getParameter("codigoServico");
            codAgendamentoServico = request.getParameter("codAgendamentoServico");
            descricaoPersonalizada = request.getParameter("descricaoPersonalizada");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "agendarServico":
                    agendarServico(request, response);
                    break;
                case "removerServico":
                    removerServico(request, response);
                    break;
                case "finalizar":
                    finalizar(request, response);
                    break;
                case "cancelarAgendamento":
                    cancelarAgendamento(request, response);
                    break;
                case "excluirExistente":
                    excluirExistente(request, response);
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
     * Abre um novo agendamento: cria o cabeçalho (cliente + funcionário +
     * data/hora de início) e passa a exibir a tela de inclusão de serviços.
     */
    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Agendamento objAgendamento = new Agendamento();
        objAgendamento.getCliente().setCodigoCliente(Integer.valueOf(codigoCliente));
        objAgendamento.getFuncionario().setCodFuncionario(Integer.valueOf(codigoFuncionario));

        LocalDateTime inicio = (dataHoraInicio != null && !dataHoraInicio.isEmpty())
                ? LocalDateTime.parse(dataHoraInicio) : LocalDateTime.now();
        objAgendamento.setDataHoraInicio(inicio);
        objAgendamento.setDataHoraFim(inicio);
        objAgendamento.setStatus("Agendado");

        objAgendamentoDao.salvar(objAgendamento);
        int novoCodAgendamento = objAgendamentoDao.getLastId();

        request.setAttribute("mensagem", "Agendamento aberto com sucesso");
        encaminharPaginaAgendamentoAberto(request, response, novoCodAgendamento, codigoCliente, codigoFuncionario, inicio.toString());
    }

    /**
     * Adiciona um serviço (com o preço vigente do cadastro de serviços) ao
     * agendamento em aberto e recalcula a dataHoraFim.
     */
    protected void agendarServico(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codAgendamento = Integer.valueOf(codigoAgendamento);
        Servico objServico = objServicoDao.buscarServicoPorId(Integer.valueOf(codigoServico));

        boolean cortePersonalizado = objServico.getCodigoServico() != null && objServico.getCodigoServico() == 0;
        if (cortePersonalizado && (descricaoPersonalizada == null || descricaoPersonalizada.trim().isEmpty())) {
            request.setAttribute("mensagem", "Descreva o corte desejado antes de adicionar o Corte Personalizado.");
            encaminharPaginaAgendamentoAberto(request, response, codAgendamento, codigoCliente, codigoFuncionario, dataHoraInicio);
            return;
        }

        AgendamentoServico objAgendamentoServico = new AgendamentoServico();
        objAgendamentoServico.setCodAgendamento(codAgendamento);
        objAgendamentoServico.setServico(objServico);
        objAgendamentoServico.setPreco(objServico.getPrecoServico());
        objAgendamentoServico.setDescricaoPersonalizada(cortePersonalizado ? descricaoPersonalizada.trim() : null);
        objAgendamentoServico.setCodAgendamentoServico(objAgendamentoServicoDao.proximoCodServico(codAgendamento));

        objAgendamentoServicoDao.salvar(objAgendamentoServico);
        recalcularDataHoraFim(codAgendamento);

        request.setAttribute("mensagem", "Serviço adicionado ao agendamento com sucesso");
        encaminharPaginaAgendamentoAberto(request, response, codAgendamento, codigoCliente, codigoFuncionario, dataHoraInicio);
    }

    /**
     * Remove um serviço já lançado no agendamento em aberto e recalcula a
     * dataHoraFim.
     */
    protected void removerServico(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codAgendamento = Integer.valueOf(codigoAgendamento);
        objAgendamentoServicoDao.excluir(codAgendamento, Integer.valueOf(codAgendamentoServico));
        recalcularDataHoraFim(codAgendamento);

        request.setAttribute("mensagem", "Serviço removido com sucesso");
        encaminharPaginaAgendamentoAberto(request, response, codAgendamento, codigoCliente, codigoFuncionario, dataHoraInicio);
    }

    /**
     * Confirma o agendamento em aberto (status = Agendado) e volta para a
     * tela inicial, já com a lista de todos os agendamentos.
     */
    protected void finalizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codAgendamento = Integer.valueOf(codigoAgendamento);
        objAgendamentoDao.atualizarStatus(codAgendamento, "Agendado");

        request.setAttribute("mensagem", "Agendamento confirmado com sucesso");
        encaminharPaginaFechada(request, response);
    }

    /**
     * Cancela o agendamento em aberto: apaga os serviços lançados e o
     * próprio agendamento, voltando para a tela inicial.
     */
    protected void cancelarAgendamento(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codAgendamento = Integer.valueOf(codigoAgendamento);
        objAgendamentoServicoDao.excluirTodosDoAgendamento(codAgendamento);
        objAgendamentoDao.excluir(codAgendamento);

        request.setAttribute("mensagem", "Agendamento cancelado");
        encaminharPaginaFechada(request, response);
    }

    /**
     * Exclui um agendamento já confirmado, a partir da listagem geral.
     */
    protected void excluirExistente(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int codAgendamento = Integer.valueOf(codigoAgendamento);
        objAgendamentoServicoDao.excluirTodosDoAgendamento(codAgendamento);
        objAgendamentoDao.excluir(codAgendamento);

        request.setAttribute("mensagem", "Agendamento excluído com sucesso");
        encaminharPaginaFechada(request, response);
    }

    /**
     * Estado inicial da tela (nenhum agendamento em aberto): mostra os
     * combos de cliente/funcionário/data-hora e a lista de agendamentos já
     * cadastrados.
     */
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        encaminharPaginaFechada(request, response);
    }

    private void recalcularDataHoraFim(int codAgendamento) {
        Agendamento objAgendamento = objAgendamentoDao.buscarAgendamentoPorId(codAgendamento);
        List<AgendamentoServico> servicos = objAgendamentoServicoDao.buscarServicosPorAgendamento(codAgendamento);

        int minutosTotais = 0;
        for (AgendamentoServico item : servicos) {
            minutosTotais += item.getServico().getDuracaoMinutosServico();
        }

        LocalDateTime novaDataHoraFim = objAgendamento.getDataHoraInicio().plusMinutes(minutosTotais);
        objAgendamentoDao.atualizarDataHoraFim(codAgendamento, novaDataHoraFim);
    }

    private void encaminharPaginaFechada(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codigoAgendamento", 0);
        request.setAttribute("codigoCliente", "");
        request.setAttribute("codigoFuncionario", "");
        request.setAttribute("dataHoraInicio", "");
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());
        request.setAttribute("listaAgendamento", objAgendamentoDao.buscarTodosAgendamentos());

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroAgendamento.jsp");
        dispatcher.forward(request, response);
    }

    private void encaminharPaginaAgendamentoAberto(HttpServletRequest request, HttpServletResponse response, int codAgendamento, String codCliente, String codFuncionario, String inicio) throws ServletException, IOException {
        request.setAttribute("codigoAgendamento", codAgendamento);
        request.setAttribute("codigoCliente", codCliente);
        request.setAttribute("codigoFuncionario", codFuncionario);
        request.setAttribute("dataHoraInicio", inicio);
        request.setAttribute("listaCliente", objClienteDao.buscarTodosClientes());
        request.setAttribute("listaFuncionario", objFuncionarioDao.buscarTodosFuncionarios());
        request.setAttribute("listaServico", objServicoDao.buscarTodosServicos());

        Agendamento objAgendamento = objAgendamentoDao.buscarAgendamentoPorId(codAgendamento);
        request.setAttribute("agendamentoAtual", objAgendamento);
        request.setAttribute("listaAgendamentoServico", objAgendamento.getServicos());
        request.setAttribute("valorTotalAtual", objAgendamento.getValorTotal());
        request.setAttribute("dataHoraFimAtual", objAgendamento.getDataHoraFimFormatada());

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroAgendamento.jsp");
        dispatcher.forward(request, response);
    }
}
