package com.mycompany.ricardobegali.servico;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.regex.Pattern;

/** Funções de segurança usadas pelo login, cadastro e recuperação de senha. */
public final class SegurancaUtil {

  private static final SecureRandom RANDOM = new SecureRandom();
  private static final Pattern NOME_USUARIO = Pattern.compile("^[A-Za-z0-9_.-]{3,50}$");

  private SegurancaUtil() {}

  /** Gera um token aleatório de 256 bits, seguro para ir em uma URL. */
  public static String gerarToken() {
    byte[] bytes = new byte[32];
    RANDOM.nextBytes(bytes);
    return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
  }

  /** SHA-256 do token em hexadecimal (64 caracteres). É isso que vai para o banco. */
  public static String hashToken(String token) {
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      byte[] digest = md.digest(token.getBytes(StandardCharsets.UTF_8));
      StringBuilder sb = new StringBuilder();
      for (byte b : digest) {
        sb.append(String.format("%02x", b));
      }
      return sb.toString();
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("SHA-256 indisponível", e);
    }
  }

  /** @return mensagem de erro, ou null se o nome de usuário é válido */
  public static String validarNomeUsuario(String nome) {
    if (nome == null || !NOME_USUARIO.matcher(nome).matches()) {
      return "O nome de usuário deve ter de 3 a 50 caracteres (letras, números, ponto, hífen ou"
          + " sublinhado).";
    }
    return null;
  }

  /** @return mensagem de erro, ou null se a senha é aceitável */
  public static String validarSenha(String senha) {
    if (senha == null || senha.length() < 6) {
      return "A senha deve ter pelo menos 6 caracteres.";
    }
    // o BCrypt só considera os 72 primeiros bytes da senha
    if (senha.getBytes(StandardCharsets.UTF_8).length > 72) {
      return "A senha deve ter no máximo 72 bytes.";
    }
    return null;
  }

  public static boolean emailValido(String email) {
    return email != null
        && email.length() <= 255
        && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
  }
}
