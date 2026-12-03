<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastrar Usuário</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
            <h1>Cadastrar Usuário</h1>

            <form name="cadastroUsuario" method="post" action="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">
                <input type="hidden" name="opcao" value="cadastrar">

                <p><label>Usuário<span class="obrigatorio">*</span>:</label>
                    <input type="text" name="username" value="<c:out value='${usernameValor}'/>" required minlength="3" maxlength="50"></p>
                <p><label>Senha<span class="obrigatorio">*</span>:</label>
                    <input type="password" name="password" required minlength="6" maxlength="72"></p>
                <p><label>E-mail<span class="obrigatorio">*</span>:</label>
                    <input type="email" name="email" value="<c:out value='${emailValor}'/>" required maxlength="255"></p>
                <input type="submit" value="Cadastrar">
            </form>

            <p class="link-auxiliar">
                Já tem conta? <a href="${pageContext.request.contextPath}/login.jsp">Fazer login</a>
            </p>

            <c:if test="${not empty mensagem}">
                <h2><c:out value="${mensagem}"/></h2>
            </c:if>
        </div>
    </body>
</html>
