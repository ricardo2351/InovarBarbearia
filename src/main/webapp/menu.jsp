<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"/>
<nav>
    <ul>
        <li><a href="${pageContext.request.contextPath}/Home.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CargoControlador?opcao=cancelar">CARGO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONARIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador?opcao=cancelar">SERVIÇO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador?opcao=cancelar">AGENDAMENTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoControlador?opcao=cancelar">PRODUTO</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/VendaControlador?opcao=cancelar">CAIXA</a></li>
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador?opcao=listar">PAGAMENTOS</a></li>
        <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
        <li><a href="${pageContext.request.contextPath}/index.jsp">LOGOUT</a></li>
        
    </ul>
</nav>
        