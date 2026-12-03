package com.mycompany.ricardobegali.controlador;

import com.mycompany.ricardobegali.modelo.dao.UsuarioDAO;
import com.mycompany.ricardobegali.modelo.entidade.Usuario;
import com.mycompany.ricardobegali.servico.SegurancaUtil;
import com.mycompany.ricardobegali.servico.WebConstante;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;


@WebServlet(WebConstante.BASE_PATH + "/LoginControlador")
public class LoginControlador extends HttpServlet {

  private UsuarioDAO usuarioDAO;

  @Override
  public void init() throws ServletException {
    usuarioDAO = new UsuarioDAO();
  }

  @Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    request.setCharacterEncoding("UTF-8");
    String opcao = request.getParameter("opcao");

    if ("cadastrar".equals(opcao)) {
      cadastrar(request, response);
    } else if ("login".equals(opcao)) {
      login(request, response);
    } else {
      response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Opção inválida: " + opcao);
    }
  }

  
  protected void login(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String username = valor(request, "username");
    String password = request.getParameter("password"); 

    Usuario usuario = usuarioDAO.buscarUsuarioPorNomeUsuario(username);

    if (usuario != null && password != null && senhaConfere(password, usuario.getSenhaHash())) {
    
      HttpSession session = request.getSession(true);
      request.changeSessionId();
      session.setAttribute("user", usuario.getNomeUsuario());
      session.setAttribute("usuarioId", usuario.getId());
      response.sendRedirect(request.getContextPath() + "/Home.jsp");
    } else {
  
      request.setAttribute("mensagem", "Usuário ou senha inválidos");
      request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
  }

 
  private boolean senhaConfere(String senhaDigitada, String hashDoBanco) {
    try {
      return BCrypt.checkpw(senhaDigitada, hashDoBanco);
    } catch (IllegalArgumentException e) {
      return false; 
    }
  }

 
  private void cadastrar(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String username = valor(request, "username");
    String password = request.getParameter("password");
    String email = valor(request, "email");

    String erro = SegurancaUtil.validarNomeUsuario(username);
    if (erro == null) {
      erro = SegurancaUtil.validarSenha(password);
    }
    if (erro == null && !SegurancaUtil.emailValido(email)) {
      erro = "Informe um e-mail válido.";
    }
    if (erro == null && usuarioDAO.buscarUsuarioPorNomeUsuario(username) != null) {
      erro = "Este nome de usuário já está em uso.";
    }
   
    if (erro == null && usuarioDAO.buscarUsuarioPorEmail(email) != null) {
      erro = "Este e-mail já está cadastrado.";
    }
    if (erro == null && !usuarioDAO.registrarUsuario(username, password, email)) {
      erro = "Não foi possível cadastrar o usuário. Tente novamente.";
    }

    if (erro != null) {
      request.setAttribute("mensagem", erro);
      request.setAttribute("usernameValor", username);
      request.setAttribute("emailValor", email);
      request.getRequestDispatcher("/CadastrarUsuario.jsp").forward(request, response);
      return;
    }

    request.setAttribute("mensagem", "Usuário cadastrado com sucesso! Faça o login.");
    request.getRequestDispatcher("/login.jsp").forward(request, response);
  }

 
  @Override
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    HttpSession session = request.getSession(false); // não cria sessão nova
    if (session != null) {
      session.invalidate();
      request.setAttribute("mensagem", "Sessão encerrada");
    }
    request.getRequestDispatcher("/login.jsp").forward(request, response);
  }

  private String valor(HttpServletRequest request, String nome) {
    String v = request.getParameter(nome);
    return v == null ? "" : v.trim();
  }
}
