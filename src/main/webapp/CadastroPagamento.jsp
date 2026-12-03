<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Pagamentos</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
            <h1>Cadastro de Pagamentos</h1>
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                <input type="hidden" name="opcao" value="${opcao}">

                <p><label>Tipo de Pagamento:</label>
                    <select name="tipoPagamento" required>
                        <option value="" disabled ${tipoPagamento == null || tipoPagamento == '' ? 'selected' : ''}>Selecione o tipo</option>
                        <option value="Dinheiro" ${tipoPagamento == 'Dinheiro' ? 'selected' : ''}>Dinheiro</option>
                        <option value="Cartao Credito" ${tipoPagamento == 'Cartao Credito' ? 'selected' : ''}>Cartão de Crédito</option>
                        <option value="Cartao Debito" ${tipoPagamento == 'Cartao Debito' ? 'selected' : ''}>Cartão de Débito</option>
                        <option value="Pix" ${tipoPagamento == 'Pix' ? 'selected' : ''}>Pix</option>
                    </select>
                </p>

                <p><label>Venda:</label>
                    <select name="codVenda" required>
                        <option value="" disabled ${codVenda == null || codVenda == '' ? 'selected' : ''}>Selecione uma venda</option>
                        <c:forEach var="venda" items="${listaVenda}">
                            <c:choose>
                                <c:when test="${venda.codVenda eq codVenda}">
                                    <option selected value="${venda.codVenda}">Venda #${venda.codVenda} - Cliente: ${venda.cliente.nomeCliente} - Valor: R$ ${venda.valorTotal}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${venda.codVenda}">Venda #${venda.codVenda} - Cliente: ${venda.cliente.nomeCliente} - Valor: R$ ${venda.valorTotal}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

               
                    <script>
                        // Atualiza o campo de cliente quando a venda é selecionada
                        document.querySelector('select[name="codVenda"]').addEventListener('change', function() {
                            var selectedOption = this.options[this.selectedIndex];
                            var clienteInput = document.querySelector('input[name="clienteNome"]');
                            if (this.value) {
                                // Extrai o nome do cliente do texto da opção
                                var texto = selectedOption.text;
                                var match = texto.match(/Cliente:\s*([^,]+)/);
                                if (match) {
                                    clienteInput.value = match[1].trim();
                                }
                            } else {
                                clienteInput.value = '';
                            }
                        });
                        // Carrega ao abrir a página se já houver uma venda selecionada
                        window.addEventListener('load', function() {
                            var select = document.querySelector('select[name="codVenda"]');
                            if (select && select.value) {
                                var selectedOption = select.options[select.selectedIndex];
                                var clienteInput = document.querySelector('input[name="clienteNome"]');
                                var texto = selectedOption.text;
                                var match = texto.match(/Cliente:\s*([^,]+)/);
                                if (match) {
                                    clienteInput.value = match[1].trim();
                                }
                            }
                        });
                    </script>
                </p>

                <p><label>Funcionário:</label>
                    <select name="codFuncionario" required>
                        <option value="" disabled ${codFuncionario == null || codFuncionario == '' ? 'selected' : ''}>Selecione um funcionário</option>
                        <c:forEach var="funcionario" items="${listaFuncionario}">
                            <c:choose>
                                <c:when test="${funcionario.codFuncionario eq codFuncionario}">
                                    <option selected value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${funcionario.codFuncionario}">${funcionario.nomeFuncionario}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <input type="submit" value="Salvar" name="Salvar">
            </form>

            <form id="cancelarForm" name="cancelar" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                <input type="submit" value="Cancelar" name="btnCancelar">
                <input type="hidden" name="opcao" value="cancelar">
            </form>

            <h2>${mensagem}</h2>

            <c:if test="${not empty listaPagamento}">
                <table border="1">
                    <thead>
                        <tr>
                            <th>Código Pagamento</th>
                            <th>Tipo de Pagamento</th>
                            <th>Venda</th>
                            <th>Cliente</th>
                            <th>Funcionário</th>
                            <th>ALTERAR</th>
                            <th>EXCLUIR</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="pag" items="${listaPagamento}">
                            <tr>
                                <td>${pag.codPagamento}</td>
                                <td>${pag.tipoPagamento}</td>
                                <td>${pag.venda.codVenda}</td>
                                <td>${pag.cliente.nomeCliente}</td>
                                <td>${pag.funcionario.nomeFuncionario}</td>
                                <td>
                                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                                        <input type="hidden" name="opcao" value="enviarAlterar"/>
                                        <input type="hidden" name="codPagamento" value="${pag.codPagamento}"/>
                                        <input type="hidden" name="tipoPagamento" value="${pag.tipoPagamento}"/>
                                        <input type="hidden" name="codVenda" value="${pag.venda.codVenda}"/>
                                        <input type="hidden" name="codFuncionario" value="${pag.funcionario.codFuncionario}"/>
                                        <button type="submit">Alterar</button>
                                    </form>
                                </td>
                                <td>
                                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                                        <input type="hidden" name="codPagamento" value="${pag.codPagamento}"/>
                                        <input type="hidden" name="tipoPagamento" value="${pag.tipoPagamento}"/>
                                        <input type="hidden" name="codVenda" value="${pag.venda.codVenda}"/>
                                        <input type="hidden" name="codFuncionario" value="${pag.funcionario.codFuncionario}"/>
                                        <button type="submit">Excluir</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>
    </body>
</html>
