<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Caixa</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">

            <c:choose>
                <%-- ===================== CAIXA FECHADO: abrir uma nova venda ===================== --%>
                <c:when test="${codigoCaixa == 0}">
                    <h1>CAIXA Nº VENDA: 0 - 0</h1>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                        <input type="hidden" name="opcao" value="cadastrar">

                        <p><label>Cliente<span class="obrigatorio">*</span>:</label>
                            <select name="codigoCliente" required>
                                <option value="" disabled selected>Selecione um cliente</option>
                                <c:forEach var="cli" items="${listaCliente}">
                                    <option value="${cli.codigoCliente}">${cli.nomeCliente}</option>
                                </c:forEach>
                            </select>
                        </p>

                        <p><label>Funcionário<span class="obrigatorio">*</span>:</label>
                            <select name="codigoFuncionario" required>
                                <option value="" disabled selected>Selecione um funcionário</option>
                                <c:forEach var="func" items="${listaFuncionario}">
                                    <option value="${func.codFuncionario}">${func.nomeFuncionario}</option>
                                </c:forEach>
                            </select>
                            <c:if test="${empty listaFuncionario}">
                                <br><span class="obrigatorio">Nenhum funcionário cadastrado. Cadastre um funcionário antes de abrir o caixa.</span>
                            </c:if>
                        </p>

                        <p><label>Data:</label> <input type="date" name="dataVenda" value="${dataVenda}"></p>

                        <input type="submit" value="Cadastrar" name="Cadastrar">
                    </form>

                    <textarea readonly rows="2" cols="60">${mensagem}</textarea>
                </c:when>

                <%-- ===================== CAIXA ABERTO: lançar produtos na venda ===================== --%>
                <c:otherwise>
                    <h1>CAIXA Nº VENDA: ${codigoCaixa} - ${codigoCliente}</h1>

                    <p><label>Cliente:</label>
                        <select disabled>
                            <c:forEach var="cli" items="${listaCliente}">
                                <c:if test="${cli.codigoCliente == codigoCliente}">
                                    <option selected>${cli.nomeCliente}</option>
                                </c:if>
                            </c:forEach>
                        </select>
                    </p>

                    <p><label>Data:</label> <input type="date" value="${dataVenda}" disabled></p>

                    <table border="0">
                        <tr>
                            <td valign="top">
                                <p><strong>Lista de Produtos:</strong></p>
                                <form name="vender" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                                    <input type="hidden" name="opcao" value="vender">
                                    <input type="hidden" name="codigoCaixa" value="${codigoCaixa}">
                                    <input type="hidden" name="codigoCliente" value="${codigoCliente}">
                                    <input type="hidden" name="dataVenda" value="${dataVenda}">

                                    <select name="codigoProduto" size="6" style="width:260px" required>
                                        <c:forEach var="prod" items="${listaProduto}">
                                            <option value="${prod.codigoProduto}">${prod.nomeProduto} R$: ${prod.valorVenda}</option>
                                        </c:forEach>
                                    </select>
                                    <br>
                                    <label>Quant.</label>
                                    <input type="number" name="quantidade" value="1" min="1" style="width:60px" required>
                                    <br>
                                    <input type="submit" value="Vender">
                                </form>
                            </td>
                            <td valign="top">
                                <p><strong>Produtos Vendidos:</strong></p>
                                <form name="remover" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador">
                                    <input type="hidden" name="opcao" value="remover">
                                    <input type="hidden" name="codigoCaixa" value="${codigoCaixa}">
                                    <input type="hidden" name="codigoCliente" value="${codigoCliente}">
                                    <input type="hidden" name="dataVenda" value="${dataVenda}">

                                    <select name="codItemVenda" size="6" style="width:260px">
                                        <c:forEach var="item" items="${listaItemVenda}">
                                            <option value="${item.codItemVenda}">${item.produto.nomeProduto} Qde: ${item.quantidade} R$: ${item.precoUnitario}</option>
                                        </c:forEach>
                                    </select>
                                    <br>
                                    <input type="submit" value="Remover">
                                </form>
                            </td>
                        </tr>
                    </table>

                    <p><strong>Total até o momento: R$ ${valorTotalAtual}</strong></p>

                    <form name="finalizar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador" style="display:inline">
                        <p><label>Tipo de Pagamento:</label>
                            <select name="tipoPagamento" required>
                                <option value="" disabled selected>Selecione o tipo</option>
                                <option value="Dinheiro">Dinheiro</option>
                                <option value="Cartao Credito">Cartão de Crédito</option>
                                <option value="Cartao Debito">Cartão de Débito</option>
                                <option value="Pix">Pix</option>
                            </select>
                        </p>
                        <input type="hidden" name="opcao" value="finalizar">
                        <input type="hidden" name="codigoCaixa" value="${codigoCaixa}">
                        <input type="submit" value="Finalizar">
                    </form>

                    <form name="cancelarVenda" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VendaControlador" style="display:inline">
                        <input type="hidden" name="opcao" value="cancelarVenda">
                        <input type="hidden" name="codigoCaixa" value="${codigoCaixa}">
                        <input type="submit" value="Cancelar">
                    </form>

                    <br><br>
                    <textarea readonly rows="2" cols="60">${mensagem}</textarea>
                </c:otherwise>
            </c:choose>

        </div>
    </body>
</html>
