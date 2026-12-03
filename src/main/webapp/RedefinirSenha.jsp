<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Redefinir senha</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
            <h1>Redefinir senha</h1>
            <h2>Escolha uma nova senha para a sua conta.</h2>

            <form name="redefinirSenha" method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                <input type="hidden" name="opcao" value="redefinir">
                <input type="hidden" name="token" value="<c:out value='${token}'/>">

                <p><label>Nova senha:</label> <input type="password" name="novaSenha" required minlength="6" maxlength="72" autofocus></p>
                <p><label>Confirmar senha:</label> <input type="password" name="confirmarSenha" required minlength="6" maxlength="72"></p>
                <input type="submit" value="Salvar nova senha">
            </form>

            <c:if test="${not empty mensagem}">
                <h2><c:out value="${mensagem}"/></h2>
            </c:if>
        </div>
    </body>
</html>
