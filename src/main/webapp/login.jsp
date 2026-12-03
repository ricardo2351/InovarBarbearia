<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
            <h1>Login</h1>

            <form name="login" method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                <input type="hidden" name="opcao" value="login">

                <p><label>Usuário:</label> <input type="text" name="username" required autofocus></p>
                <p><label>Senha:</label> <input type="password" name="password" required></p>
                <input type="submit" value="Entrar">
            </form>

            <p class="link-auxiliar">
                <a href="${pageContext.request.contextPath}/EsqueciSenha.jsp">Esqueci minha senha</a>
            </p>
            <p class="link-auxiliar">
                Ainda não tem conta?
                <a href="${pageContext.request.contextPath}/CadastrarUsuario.jsp">Cadastrar usuário</a>
            </p>

            <c:if test="${not empty mensagem}">
                <h2><c:out value="${mensagem}"/></h2>
            </c:if>
        </div>
    </body>
</html>
