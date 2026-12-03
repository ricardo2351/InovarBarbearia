package com.mycompany.ricardobegali.servico;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Um Filter intercepta as requisições ANTES de chegarem ao Servlet/JSP. Aqui ele verifica se o
 * usuário está autenticado (atributo "user" na sessão). Se não estiver, redireciona para o login.
 */
@WebFilter(urlPatterns = {"/*"})
public class AuthFilter implements Filter {

  /** Páginas e controladores que podem ser acessados sem login. */
  private static final Set<String> PUBLICOS =
      new HashSet<>(
          Arrays.asList(
              "",
              "/",
              "/Home.jsp",
              "/menu.jsp",
              "/login.jsp",
              "/CadastrarUsuario.jsp",
              "/EsqueciSenha.jsp",
              "/RedefinirSenha.jsp",
              WebConstante.BASE_PATH + "/LoginControlador",
              WebConstante.BASE_PATH + "/RecuperarSenhaControlador"));

  /** Pastas de arquivos estáticos (css, imagens). */
  private static final String[] PASTAS_PUBLICAS = {"/css/", "/img/"};

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {

    HttpServletRequest httpRequest = (HttpServletRequest) request;
    HttpServletResponse httpResponse = (HttpServletResponse) response;

    // servletPath + pathInfo já vêm normalizados pelo container (sem contexto, sem ";jsessionid")
    String path = httpRequest.getServletPath();
    if (httpRequest.getPathInfo() != null) {
      path += httpRequest.getPathInfo();
    }

    if (ehPublico(path)) {
      chain.doFilter(request, response);
      return;
    }

    // getSession(false): não cria sessão nova para quem não está logado
    HttpSession session = httpRequest.getSession(false);
    boolean autenticado = session != null && session.getAttribute("user") != null;

    if (!autenticado) {
      httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
      return;
    }

    // evita que o botão "voltar" mostre páginas protegidas do cache depois do logout
    httpResponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
    httpResponse.setHeader("Pragma", "no-cache");
    httpResponse.setDateHeader("Expires", 0);

    chain.doFilter(request, response);
  }

  private boolean ehPublico(String path) {
    if (PUBLICOS.contains(path)) {
      return true;
    }
    for (String pasta : PASTAS_PUBLICAS) {
      if (path.startsWith(pasta)) {
        return true;
      }
    }
    return false;
  }
}
