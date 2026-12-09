
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>

<%
    Object usuario = session.getAttribute("usuarioLogado");

    Date inicio = (Date) application.getAttribute("inicioAplicacao");

    Object sessoes = application.getAttribute("sessoesAtivas");

    String dataInicio = "Não disponível";

    if (inicio != null) {
        dataInicio = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss")
            .format(inicio);
    }

    String totalSessoes = sessoes == null ? "0" : sessoes.toString();
%>

<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loja Web</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

<header class="topo">
    <div class="container topo-conteudo">

        <h1>Loja Web</h1>

        <nav class="menu">
            <a href="${pageContext.request.contextPath}/">Início</a>
            <a href="${pageContext.request.contextPath}/produtos">Produtos</a>

            <% if (usuario != null) { %>
                <a href="${pageContext.request.contextPath}/carrinho">Carrinho</a>
            <% } else { %>
                <a href="${pageContext.request.contextPath}/login">Entrar</a>
            <% } %>
        </nav>

    </div>
</header>

<main class="container secao">

    <h2>Bem-vindo à Loja Web!</h2>

    <% if (usuario != null) { %>

        <h3>Olá, ${sessionScope.usuarioLogado.nome}!</h3>

        <p>Que bom ter você de volta à nossa loja.</p>

        <a href="${pageContext.request.contextPath}/produtos"
           class="btn btn-primario">
            Ver produtos
        </a>

    <% } else { %>

        <p>Faça seu login para acessar nossos produtos e realizar suas compras.</p>

        <a href="${pageContext.request.contextPath}/login"
           class="btn btn-primario">
            Fazer login
        </a>

    <% } %>

</main>

<footer>
    <div class="container">
        <p>Programação para Web I</p>

        <p>Aplicação iniciada em: <%= dataInicio %></p>

        <p>Sessões ativas: <%= totalSessoes %></p>
    </div>
</footer>

</body>
</html>
