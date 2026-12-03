<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Esqueci minha senha</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
            <h1>Esqueci minha senha</h1>
            <h2>Informe o e-mail cadastrado. Enviaremos um link para você criar uma nova senha.</h2>

            <form name="esqueciSenha" method="post" action="${pageContext.request.contextPath}${URL_BASE}/RecuperarSenhaControlador">
                <input type="hidden" name="opcao" value="solicitar">

                <p><label>E-mail:</label> <input type="email" name="email" required autofocus></p>
                <input type="submit" value="Enviar link">
            </form>

            <p class="link-auxiliar">
                <a href="${pageContext.request.contextPath}/login.jsp">Voltar para o login</a>
            </p>

            <c:if test="${not empty mensagem}">
                <h2><c:out value="${mensagem}"/></h2>
            </c:if>
        </div>
    </body>
</html>
