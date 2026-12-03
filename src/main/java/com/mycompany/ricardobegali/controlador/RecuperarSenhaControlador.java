package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.RecuperacaoSenhaDAO;
import com.mycompany.ricardobegali.modelo.dao.UsuarioDAO;
import com.mycompany.ricardobegali.modelo.entidade.Usuario;
import com.mycompany.ricardobegali.servico.EmailService;
import com.mycompany.ricardobegali.servico.SegurancaUtil;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.mindrot.jbcrypt.BCrypt;


@WebServlet(WebConstante.BASE_PATH + "/RecuperarSenhaControlador")
public class RecuperarSenhaControlador extends HttpServlet {

 
  private static final int MINUTOS_VALIDADE = 30;

  private static final String MSG_LINK_INVALIDO =
      "Link inválido, expirado ou já utilizado. Solicite um novo.";

  private UsuarioDAO usuarioDAO;
  private RecuperacaoSenhaDAO recuperacaoDAO;

  @Override
  public void init() throws ServletException {
    usuarioDAO = new UsuarioDAO();
    recuperacaoDAO = new RecuperacaoSenhaDAO();
  }

 
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String token = request.getParameter("token");

    if (token == null || token.trim().isEmpty()) {
      encaminhar(request, response, "/EsqueciSenha.jsp");
      return;
    }

    if (recuperacaoDAO.tokenValido(SegurancaUtil.hashToken(token.trim()))) {
      request.setAttribute("token", token.trim());
      encaminhar(request, response, "/RedefinirSenha.jsp");
    } else {
      request.setAttribute("mensagem", MSG_LINK_INVALIDO);
      encaminhar(request, response, "/EsqueciSenha.jsp");
    }
  }

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    String opcao = request.getParameter("opcao");

    if ("solicitar".equals(opcao)) {
      solicitar(request, response);
    } else if ("redefinir".equals(opcao)) {
      redefinir(request, response);
    } else {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Opção inválida: " + opcao);
    }
  }

  
  private void solicitar(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String email = request.getParameter("email") == null ? "" : request.getParameter("email").trim();

    if (!SegurancaUtil.emailValido(email)) {
      request.setAttribute("mensagem", "Informe um e-mail válido.");
      encaminhar(request, response, "/EsqueciSenha.jsp");
      return;
    }

    Usuario usuario = usuarioDAO.buscarUsuarioPorEmail(email);

    if (usuario != null) {
      String token = SegurancaUtil.gerarToken();
      Timestamp expiraEm = Timestamp.valueOf(LocalDateTime.now().plusMinutes(MINUTOS_VALIDADE));

    
      boolean salvo =
          recuperacaoDAO.criarToken(usuario.getId(), SegurancaUtil.hashToken(token), expiraEm);

      if (salvo) {
        String link = montarLink(request, token);
        EmailService.enviarRecuperacaoSenha(
            usuario.getEmail(), usuario.getNomeUsuario(), link, MINUTOS_VALIDADE);
      }
    }

  
    request.setAttribute(
        "mensagem",
        "Se o e-mail informado estiver cadastrado, enviamos um link para redefinir a senha."
            + " Ele vale por " + MINUTOS_VALIDADE + " minutos.");
    encaminhar(request, response, "/EsqueciSenha.jsp");
  }

  
  private void redefinir(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String token = request.getParameter("token") == null ? "" : request.getParameter("token").trim();
    String novaSenha = request.getParameter("novaSenha");
    String confirmar = request.getParameter("confirmarSenha");
    String tokenHash = SegurancaUtil.hashToken(token);

   
    if (token.isEmpty() || !recuperacaoDAO.tokenValido(tokenHash)) {
      request.setAttribute("mensagem", MSG_LINK_INVALIDO);
      encaminhar(request, response, "/EsqueciSenha.jsp");
      return;
    }

    String erro = SegurancaUtil.validarSenha(novaSenha);
    if (erro == null && !novaSenha.equals(confirmar)) {
      erro = "As senhas não conferem.";
    }
    if (erro != null) {
      request.setAttribute("token", token);
      request.setAttribute("mensagem", erro);
      encaminhar(request, response, "/RedefinirSenha.jsp");
      return;
    }

    String novoHash = BCrypt.hashpw(novaSenha, BCrypt.gensalt());

    if (recuperacaoDAO.redefinirSenha(tokenHash, novoHash)) {
      request.setAttribute("mensagem", "Senha alterada com sucesso! Faça o login.");
      encaminhar(request, response, "/login.jsp");
    } else {
      request.setAttribute("mensagem", MSG_LINK_INVALIDO);
      encaminhar(request, response, "/EsqueciSenha.jsp");
    }
  }

 
  private String montarLink(HttpServletRequest request, String token) {
    String base = EmailService.getUrlBase();
    if (base.isEmpty()) {
      int porta = request.getServerPort();
      boolean portaPadrao =
          ("http".equals(request.getScheme()) && porta == 80)
              || ("https".equals(request.getScheme()) && porta == 443);
      base =
          request.getScheme()
              + "://"
              + request.getServerName()
              + (portaPadrao ? "" : ":" + porta)
              + request.getContextPath();
    }
    return base
        + WebConstante.BASE_PATH
        + "/RecuperarSenhaControlador?token="
        + URLEncoder.encode(token, StandardCharsets.UTF_8);
  }

  private void encaminhar(HttpServletRequest request, HttpServletResponse response, String pagina)
      throws ServletException, IOException {
    request.getRequestDispatcher(pagina).forward(request, response);
  }
}
