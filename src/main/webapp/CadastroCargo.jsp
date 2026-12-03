<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
          <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Cargos</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
        <h1>Cargo</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codigoCargo" value="${codigoCargo}">

            <p><label>Cargo<span class="obrigatorio">*</span>:</label> <input type="text" name="nomeCargo" value="${nomeCargo}">   </p>
            <p><label>SalarioBase<span class="obrigatorio">*</span>:</label> <input type="text" name="salarioBase" value="${salarioBase}">   </p>
            <input type="submit" value="Salvar" name="Salvar">

        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>
            
        <h2>${mensagem}</h2>
        <table border="1">
            <c:if test="${not empty listaCargo}">
            <tr><th>CODIGO</th><th>CLIENTE</th><th>SALARIO BASE</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
</c:if>
            <c:forEach var="Cargo" items="${listaCargo}">
                <tr>
                    <td>${Cargo.codigoCargo}</td>
                    <td>${Cargo.nomeCargo}</td>
                    <td>${Cargo.salarioBase}</td>
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoCargo" value="${Cargo.codigoCargo}"/>
                            <input type="hidden" name="nomeCargo" value="${Cargo.nomeCargo}"/>
                            <input type="hidden" name="salarioBase" value="${Cargo.salarioBase}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td> 
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoCargo" value="${Cargo.codigoCargo}"/>
                            <input type="hidden" name="nomeCargo" value="${Cargo.nomeCargo}"/>
                            <input type="hidden" name="salarioBase" value="${Cargo.salarioBase}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>