<%-- 
    Document   : Home
    Created on : 26 de fev de 2026, 14:31:03
    Author     : 17891291683
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Barbearia Ricardo Richarlisson</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css"/>
    </head>
    <%@include file="menu.jsp" %>
    <body>

        <section class="hero">
            <div class="hero-conteudo">
                <img src="${pageContext.request.contextPath}/img/logoBarbearia.jpg" alt="Logo Barbearia" class="hero-logo"/>
                <h1>Inovar Barbearia</h1>
                <p class="hero-subtitulo">Estilo, tradição e cuidado em cada corte.</p>
                <a href="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador?opcao=cancelar" class="botao-hero">Ver Serviços</a>
            </div>
        </section>

        <section class="container secao-destaques">
            <div class="card-destaque">
                <h3>Cortes &amp; Barba</h3>
                <p>Profissionais experientes prontos para deixar seu visual impecável, do clássico ao moderno.</p>
            </div>
            <div class="card-destaque">
                <h3>Produtos de Qualidade</h3>
                <p>Trabalhamos com as melhores marcas para garantir cuidado e acabamento de primeira.</p>
            </div>
            <div class="card-destaque">
                <h3>Atendimento Agendado</h3>
                <p>Cadastre-se e agende seu horário.</p>
            </div>
        </section>

        <section class="container secao-info">
            <div class="info-bloco">
                <h2>Horário de Funcionamento</h2>
                <ul class="lista-horario">
                    <li><span>Segunda a Sexta</span><span>09:00 - 20:00</span></li>
                    <li><span>Sábado</span><span>09:00 - 18:00</span></li>
                    <li><span>Domingo</span><span>Fechado</span></li>
                </ul>
            </div>
            <div class="info-bloco">
                <h2>Sobre a Barbearia</h2>
                <p>Mais do que um corte de cabelo, oferecemos uma experiência completa de cuidado pessoal, unindo técnica, tradição e um ambiente acolhedor para nossos clientes.</p>
            </div>
        </section>

    </body>
</html>
