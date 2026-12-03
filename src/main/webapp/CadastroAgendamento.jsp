<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Agendamento</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">

            <c:choose>
                <%-- ===================== NENHUM AGENDAMENTO EM ABERTO: abrir um novo ===================== --%>
                <c:when test="${codigoAgendamento == 0}">
                    <h1>Novo Agendamento</h1>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                        <input type="hidden" name="opcao" value="cadastrar">

                        <p><label>Cliente<span class="obrigatorio">*</span>:</label>
                            <select name="codigoCliente" required>
                                <option value="" disabled selected>Selecione um cliente</option>
                                <c:forEach var="cli" items="${listaCliente}">
                                    <option value="${cli.codigoCliente}">${cli.nomeCliente}</option>
                                </c:forEach>
                            </select>
                            <c:if test="${empty listaCliente}">
                                <br><span class="obrigatorio">Nenhum cliente cadastrado. Cadastre um cliente antes de agendar.</span>
                            </c:if>
                        </p>

                        <p><label>Funcionário<span class="obrigatorio">*</span>:</label>
                            <select name="codigoFuncionario" required>
                                <option value="" disabled selected>Selecione um funcionário</option>
                                <c:forEach var="func" items="${listaFuncionario}">
                                    <option value="${func.codFuncionario}">${func.nomeFuncionario}</option>
                                </c:forEach>
                            </select>
                            <c:if test="${empty listaFuncionario}">
                                <br><span class="obrigatorio">Nenhum funcionário cadastrado. Cadastre um funcionário antes de agendar.</span>
                            </c:if>
                        </p>

                        <p><label>Data/Hora Início<span class="obrigatorio">*</span>:</label> <input type="datetime-local" name="dataHoraInicio" required></p>

                        <input type="submit" value="Abrir Agendamento" name="Cadastrar">
                    </form>

                    <textarea readonly rows="2" cols="60">${mensagem}</textarea>

                    <h2>Agendamentos Cadastrados</h2>
                    <table border="1">
                        <c:if test="${not empty listaAgendamento}">
                            <tr>
                                <th>CÓDIGO</th>
                                <th>CLIENTE</th>
                                <th>FUNCIONÁRIO</th>
                                <th>INÍCIO</th>
                                <th>FIM</th>
                                <th>STATUS</th>
                                <th>SERVIÇOS</th>
                                <th>VALOR TOTAL</th>
                                <th>EXCLUIR</th>
                            </tr>
                        </c:if>
                        <c:forEach var="agnd" items="${listaAgendamento}">
                            <tr>
                                <td>${agnd.codAgendamento}</td>
                                <td>${agnd.cliente.nomeCliente}</td>
                                <td>${agnd.funcionario.nomeFuncionario}</td>
                                <td>${agnd.dataHoraInicioFormatada}</td>
                                <td>${agnd.dataHoraFimFormatada}</td>
                                <td>${agnd.status}</td>
                                <td>
                                    <c:forEach var="item" items="${agnd.servicos}">
                                        ${item.servico.nomeServico}
                                        <c:if test="${item.cortePersonalizado}">
                                            <br><em>&raquo; ${item.descricaoPersonalizada}</em>
                                        </c:if>
                                        <br>
                                    </c:forEach>
                                </td>
                                <td>R$ ${agnd.valorTotal}</td>
                                <td>
                                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                                        <input type="hidden" name="opcao" value="excluirExistente"/>
                                        <input type="hidden" name="codigoAgendamento" value="${agnd.codAgendamento}"/>
                                        <button type="submit">Excluir</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </c:when>

                <%-- ===================== AGENDAMENTO ABERTO: lançar serviços ===================== --%>
                <c:otherwise>
                    <h1>Agendamento Nº ${codigoAgendamento}</h1>

                    <p><label>Cliente:</label>
                        <select disabled>
                            <c:forEach var="cli" items="${listaCliente}">
                                <c:if test="${cli.codigoCliente == codigoCliente}">
                                    <option selected>${cli.nomeCliente}</option>
                                </c:if>
                            </c:forEach>
                        </select>
                    </p>

                    <p><label>Funcionário:</label>
                        <select disabled>
                            <c:forEach var="func" items="${listaFuncionario}">
                                <c:if test="${func.codFuncionario == codigoFuncionario}">
                                    <option selected>${func.nomeFuncionario}</option>
                                </c:if>
                            </c:forEach>
                        </select>
                    </p>

                    <p><label>Início:</label> ${agendamentoAtual.dataHoraInicioFormatada} &nbsp;&nbsp; <label>Fim previsto:</label> ${dataHoraFimAtual}</p>

                    <table border="0">
                        <tr>
                            <td valign="top">
                                <p><strong>Lista de Serviços:</strong></p>
                                <form name="agendar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                                    <input type="hidden" name="opcao" value="agendarServico">
                                    <input type="hidden" name="codigoAgendamento" value="${codigoAgendamento}">
                                    <input type="hidden" name="codigoCliente" value="${codigoCliente}">
                                    <input type="hidden" name="codigoFuncionario" value="${codigoFuncionario}">
                                    <input type="hidden" name="dataHoraInicio" value="${dataHoraInicio}">

                                    <select name="codigoServico" id="codigoServico" size="8" style="width:300px" required onchange="verificarCortePersonalizado(this)">
                                        <c:forEach var="serv" items="${listaServico}">
                                            <option value="${serv.codigoServico}">${serv.nomeServico} (${serv.duracaoMinutosServico} min) R$: ${serv.precoServico}</option>
                                        </c:forEach>
                                    </select>
                                    <br>

                                    <div id="divDescricaoPersonalizada" style="display:none; margin-top:6px;">
                                        <label>Descreva o corte desejado<span class="obrigatorio">*</span>:</label><br>
                                        <textarea name="descricaoPersonalizada" id="descricaoPersonalizada" rows="3" cols="34" placeholder="Ex: degradê baixo, risco na lateral, barba desenhada..."></textarea>
                                    </div>

                                    <input type="submit" value="Adicionar">
                                </form>
                            </td>
                            <td valign="top">
                                <p><strong>Serviços Agendados:</strong></p>
                                <form name="removerServico" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                                    <input type="hidden" name="opcao" value="removerServico">
                                    <input type="hidden" name="codigoAgendamento" value="${codigoAgendamento}">
                                    <input type="hidden" name="codigoCliente" value="${codigoCliente}">
                                    <input type="hidden" name="codigoFuncionario" value="${codigoFuncionario}">
                                    <input type="hidden" name="dataHoraInicio" value="${dataHoraInicio}">

                                    <select name="codAgendamentoServico" size="8" style="width:300px">
                                        <c:forEach var="item" items="${listaAgendamentoServico}">
                                            <option value="${item.codAgendamentoServico}" title="${item.descricaoPersonalizada}">${item.servico.nomeServico}<c:if test="${item.cortePersonalizado}"> - ${item.descricaoPersonalizada}</c:if> R$: ${item.preco}</option>
                                        </c:forEach>
                                    </select>
                                    <br>
                                    <input type="submit" value="Remover">
                                </form>
                            </td>
                        </tr>
                    </table>

                    <p><strong>Total até o momento: R$ ${valorTotalAtual}</strong></p>

                    <form name="finalizar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador" style="display:inline">
                        <input type="hidden" name="opcao" value="finalizar">
                        <input type="hidden" name="codigoAgendamento" value="${codigoAgendamento}">
                        <input type="submit" value="Confirmar Agendamento">
                    </form>

                    <form name="cancelarAgendamento" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador" style="display:inline">
                        <input type="hidden" name="opcao" value="cancelarAgendamento">
                        <input type="hidden" name="codigoAgendamento" value="${codigoAgendamento}">
                        <input type="submit" value="Cancelar">
                    </form>

                    <br><br>
                    <textarea readonly rows="2" cols="60">${mensagem}</textarea>
                </c:otherwise>
            </c:choose>

        </div>

        <script>
            // Mostra o campo de descrição apenas quando o "Corte Personalizado" (codigoServico = 0) for selecionado.
            function verificarCortePersonalizado(select) {
                var div = document.getElementById("divDescricaoPersonalizada");
                var campo = document.getElementById("descricaoPersonalizada");
                if (!div || !campo) {
                    return;
                }
                if (select.value === "0") {
                    div.style.display = "block";
                    campo.required = true;
                } else {
                    div.style.display = "none";
                    campo.required = false;
                    campo.value = "";
                }
            }
        </script>
    </body>
</html>
