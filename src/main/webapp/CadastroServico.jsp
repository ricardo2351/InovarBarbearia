<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Serviços</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        em desenvolvimento
        <div class="container">
        <h1>Serviço</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codigoServico" value="${codigoServico}">

            <p><label>Nome<span class="obrigatorio">*</span>:</label> <input type="text" name="nomeServico" value="${nomeServico}"></p>
            <p><label>Preço<span class="obrigatorio">*</span>:</label> <input type="text" name="precoServico" value="${precoServico}"></p>
            <p><label>Duração (min)<span class="obrigatorio">*</span>:</label> <input type="text" name="duracaoMinutosServico" value="${duracaoMinutosServico}"></p>
            <p><label>Gênero<span class="obrigatorio">*</span>:</label> <input type="text" name="genero" value="${genero}"></p>
            <p><label>Descrição:</label> <textarea name="descricao" rows="3" cols="40">${descricao}</textarea></p>

            <input type="submit" value="Salvar" name="Salvar">
        </form>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaServico}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>PREÇO</th>
                    <th>DURAÇÃO (min)</th>
                    <th>GÊNERO</th>
                    <th>DESCRIÇÃO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
            <c:forEach var="servico" items="${listaServico}">
                <tr>
                    <td>${servico.codigoServico}</td>
                    <td>${servico.nomeServico}</td>
                    <td>${servico.precoServico}</td>
                    <td>${servico.duracaoMinutosServico}</td>
                    <td>${servico.genero}</td>
                    <td>${servico.descricao}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoServico" value="${servico.codigoServico}"/>
                            <input type="hidden" name="nomeServico" value="${servico.nomeServico}"/>
                            <input type="hidden" name="precoServico" value="${servico.precoServico}"/>
                            <input type="hidden" name="duracaoMinutosServico" value="${servico.duracaoMinutosServico}"/>
                            <input type="hidden" name="genero" value="${servico.genero}"/>
                            <input type="hidden" name="descricao" value="${servico.descricao}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoServico" value="${servico.codigoServico}"/>
                            <input type="hidden" name="nomeServico" value="${servico.nomeServico}"/>
                            <input type="hidden" name="precoServico" value="${servico.precoServico}"/>
                            <input type="hidden" name="duracaoMinutosServico" value="${servico.duracaoMinutosServico}"/>
                            <input type="hidden" name="genero" value="${servico.genero}"/>
                            <input type="hidden" name="descricao" value="${servico.descricao}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>