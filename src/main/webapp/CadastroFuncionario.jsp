<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Funcionários</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
        <h1>Funcionário</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codFuncionario" value="${codFuncionario}">

            <p><label>Nome<span class="obrigatorio">*</span>:</label> <input type="text" name="nomeFuncionario" value="${nomeFuncionario}" required></p>
            <p><label>CPF<span class="obrigatorio">*</span>:</label> <input type="text" name="cpfFuncionario" value="${cpfFuncionario}"></p>
            <p><label>Telefone<span class="obrigatorio">*</span>:</label> <input type="text" name="telefoneFuncionario" value="${telefoneFuncionario}"></p>
            <p><label>Data de Admissão<span class="obrigatorio">*</span>:</label> <input type="date" name="dataAdmissao" value="${dataAdmissao}"></p>
            <p><label>Data de Demissão:</label> <input type="date" name="dataDemissao" value="${dataDemissao}"></p>
            <p><label>Data de Nascimento<span class="obrigatorio">*</span>:</label> <input type="date" name="dataNascimentoFuncionario" value="${dataNascimentoFuncionario}"></p>
            <p><label>Salário<span class="obrigatorio">*</span>:</label> <input type="number" name="salarioFuncionario" value="${salarioFuncionario}" required></p>
            <p><label>Endereço<span class="obrigatorio">*</span>:</label> <input type="text" name="enderecoFuncionario" value="${enderecoFuncionario}"></p>
            <p><label>Email<span class="obrigatorio">*</span>:</label> <input type="text" name="emailFuncionario" value="${emailFuncionario}"></p>
            <p><label>Carteira de Trabalho<span class="obrigatorio">*</span>:</label> <input type="text" name="carteiraTrabalho" value="${carteiraTrabalho}"></p>
            <p><label>Cargo<span class="obrigatorio">*</span>:</label>
                <select name="codigoCargo" required>
                    <option value="" disabled ${empty codigoCargo ? 'selected' : ''}>Selecione um cargo</option>
                    <c:forEach var="cargo" items="${listaCargo}">
                        <c:choose>
                            <c:when test="${cargo.codigoCargo eq codigoCargo}">
                                <option selected value="${cargo.codigoCargo}">${cargo.nomeCargo}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${cargo.codigoCargo}">${cargo.nomeCargo}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" name="Salvar">
        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>

        <h2>${mensagem}</h2>
        <c:if test="${not empty listaFuncionario}">
            <table border="1">
                <tr>
                    <th>CÓDIGO</th>
                    <th>FUNCIONÁRIO</th>
                    <th>CPF</th>
                    <th>TELEFONE</th>
                    <th>ADMISSÃO</th>
                    <th>DEMISSÃO</th>
                    <th>NASCIMENTO</th>
                    <th>SALÁRIO</th>
                    <th>CARGO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
                <c:forEach var="funcionario" items="${listaFuncionario}">
                    <tr>
                        <td>${funcionario.codFuncionario}</td>
                        <td>${funcionario.nomeFuncionario}</td>
                        <td>${funcionario.cpfFuncionario}</td>
                        <td>${funcionario.telefoneFuncionario}</td>
                        <td>${funcionario.dataAdmissaoFormatada}</td>
                        <td>${funcionario.dataDemissaoFormatada}</td>
                        <td>${funcionario.dataNascimentoFuncionarioFormatada}</td>
                        <td>${funcionario.salarioFuncionario}</td>
                        <td>${funcionario.cargo.nomeCargo}</td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                <input type="hidden" name="opcao" value="enviarAlterar"/>
                                <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
                                <input type="hidden" name="nomeFuncionario" value="${funcionario.nomeFuncionario}"/>
                                <input type="hidden" name="cpfFuncionario" value="${funcionario.cpfFuncionario}"/>
                                <input type="hidden" name="telefoneFuncionario" value="${funcionario.telefoneFuncionario}"/>
                                <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
                                <input type="hidden" name="dataDemissao" value="${funcionario.dataDemissao}"/>
                                <input type="hidden" name="dataNascimentoFuncionario" value="${funcionario.dataNascimentoFuncionario}"/>
                                <input type="hidden" name="salarioFuncionario" value="${funcionario.salarioFuncionario}"/>
                                <input type="hidden" name="enderecoFuncionario" value="${funcionario.enderecoFuncionario}"/>
                                <input type="hidden" name="emailFuncionario" value="${funcionario.emailFuncionario}"/>
                                <input type="hidden" name="carteiraTrabalho" value="${funcionario.carteiraTrabalho}"/>
                                <input type="hidden" name="codigoCargo" value="${funcionario.cargo.codigoCargo}"/>
                                <button type="submit">Alterar</button>
                            </form>
                        </td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                                <input type="hidden" name="opcao" value="enviarExcluir"/>
                                <input type="hidden" name="codFuncionario" value="${funcionario.codFuncionario}"/>
                                <input type="hidden" name="nomeFuncionario" value="${funcionario.nomeFuncionario}"/>
                                <input type="hidden" name="cpfFuncionario" value="${funcionario.cpfFuncionario}"/>
                                <input type="hidden" name="telefoneFuncionario" value="${funcionario.telefoneFuncionario}"/>
                                <input type="hidden" name="dataAdmissao" value="${funcionario.dataAdmissao}"/>
                                <input type="hidden" name="dataDemissao" value="${funcionario.dataDemissao}"/>
                                <input type="hidden" name="dataNascimentoFuncionario" value="${funcionario.dataNascimentoFuncionario}"/>
                                <input type="hidden" name="salarioFuncionario" value="${funcionario.salarioFuncionario}"/>
                                <input type="hidden" name="enderecoFuncionario" value="${funcionario.enderecoFuncionario}"/>
                                <input type="hidden" name="emailFuncionario" value="${funcionario.emailFuncionario}"/>
                                <input type="hidden" name="carteiraTrabalho" value="${funcionario.carteiraTrabalho}"/>
                                <input type="hidden" name="codigoCargo" value="${funcionario.cargo.codigoCargo}"/>
                                <button type="submit">Excluir</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
        </div>
    </body>
</html>
