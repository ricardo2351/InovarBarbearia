<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
          <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Clientes</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
        <h1>Cliente</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codigoCliente" value="${codigoCliente}">

            <p><label>Cliente<span class="obrigatorio">*</span>:</label> <input type="text" name="nomeCliente" value="${nomeCliente}">   </p>
            <p><label>Telefone<span class="obrigatorio">*</span>:</label> <input type="text" name="telefoneCliente" value="${telefoneCliente}">   </p>
            <p><label>Email<span class="obrigatorio">*</span>:</label> <input type="text" name="emailCliente" value="${emailCliente}">   </p>
            <p><label>Gênero<span class="obrigatorio">*</span>:</label> <input type="text" name="generoCliente" value="${generoCliente}">   </p>
            <p><label>CPF<span class="obrigatorio">*</span>:</label> <input type="text" name="cpfCliente" value="${cpfCliente}">   </p>
            <p><label>Data de Nascimento<span class="obrigatorio">*</span>:</label> <input type="date" name="dataNascimentoCliente" value="${dataNascimentoCliente}">   </p>
            
            <input type="submit" value="Salvar" name="Salvar">
        </form>
        
        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">
        </form>
        
        <h2>${mensagem}</h2>
        
        <table border="1">
            <c:if test="${not empty listaCliente}">
                <tr>
                    <th>CODIGO</th>
                    <th>CLIENTE</th>
                    <th>TELEFONE</th>
                    <th>EMAIL</th>
                    <th>GÊNERO</th>
                    <th>CPF</th>
                    <th>DATA NASC.</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
            <c:forEach var="Cliente" items="${listaCliente}">
                <tr>
                    <td>${Cliente.codigoCliente}</td>
                    <td>${Cliente.nomeCliente}</td>
                    <td>${Cliente.telefoneCliente}</td>
                    <td>${Cliente.emailCliente}</td>
                    <td>${Cliente.generoCliente}</td>
                    <td>${Cliente.cpfCliente}</td>
                    <td>${Cliente.dataNascimentoCliente}</td>
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoCliente" value="${Cliente.codigoCliente}"/>
                            <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}"/>
                            <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}"/>
                            <input type="hidden" name="emailCliente" value="${Cliente.emailCliente}"/>
                            <input type="hidden" name="generoCliente" value="${Cliente.generoCliente}"/>
                            <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}"/>
                            <input type="hidden" name="dataNascimentoCliente" value="${Cliente.dataNascimentoCliente}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td> 
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoCliente" value="${Cliente.codigoCliente}"/>
                            <input type="hidden" name="nomeCliente" value="${Cliente.nomeCliente}"/>
                            <input type="hidden" name="telefoneCliente" value="${Cliente.telefoneCliente}"/>
                            <input type="hidden" name="emailCliente" value="${Cliente.emailCliente}"/>
                            <input type="hidden" name="generoCliente" value="${Cliente.generoCliente}"/>
                            <input type="hidden" name="cpfCliente" value="${Cliente.cpfCliente}"/>
                            <input type="hidden" name="dataNascimentoCliente" value="${Cliente.dataNascimentoCliente}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>