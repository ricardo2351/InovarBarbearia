<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
          <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cadastro de Produtos</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <div class="container">
        <h1>Produto</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="hidden" name="opcao" value="${opcao}">
            <input type="hidden" name="codigoProduto" value="${codigoProduto}">

            <p><label>Produto<span class="obrigatorio">*</span>:</label> <input type="text" name="nomeProduto" value="${nomeProduto}">   </p>
            <p><label>Valor de Compra<span class="obrigatorio">*</span>:</label> <input type="text" name="valorCompra" value="${valorCompra}">   </p>
            <p><label>Valor de Venda<span class="obrigatorio">*</span>:</label> <input type="text" name="valorVenda" value="${valorVenda}">   </p>
            <p><label>Estoque<span class="obrigatorio">*</span>:</label> <input type="text" name="quantidadeEstoque" value="${quantidadeEstoque}">   </p>
            <input type="submit" value="Salvar" name="Salvar">

        </form>
            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>
        <h2>${mensagem}</h2>
        <table border="1">
            <c:if test="${not empty listaProduto}">
            <tr><th>CODIGO</th><th>NOME</th><th>VALOR DE COMPRA</th><th>VALOR DE VENDA</th><th>ESTOQUE</th><th>ALTERAR</th><th>EXCLUIR</th></tr>
</c:if>
            <c:forEach var="Produto" items="${listaProduto}">
                <tr>
                    <td>${Produto.codigoProduto}</td>
                    <td>${Produto.nomeProduto}</td>
                    <td>${Produto.valorCompra}</td>
                    <td>${Produto.valorVenda}</td>
                    <td>${Produto.quantidadeEstoque}</td>
                    <td>  
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codigoProduto" value="${Produto.codigoProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${Produto.nomeProduto}"/>
                            <input type="hidden" name="valorCompra" value="${Produto.valorCompra}"/>
                            <input type="hidden" name="valorVenda" value="${Produto.valorVenda}"/>
                            <input type="hidden" name="quantidadeEstoque" value="${Produto.quantidadeEstoque}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td> 
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codigoProduto" value="${Produto.codigoProduto}"/>
                            <input type="hidden" name="nomeProduto" value="${Produto.nomeProduto}"/>
                            <input type="hidden" name="valorCompra" value="${Produto.valorCompra}"/>
                            <input type="hidden" name="valorVenda" value="${Produto.valorVenda}"/>
                            <input type="hidden" name="quantidadeEstoque" value="${Produto.quantidadeEstoque}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </div>
    </body>
</html>