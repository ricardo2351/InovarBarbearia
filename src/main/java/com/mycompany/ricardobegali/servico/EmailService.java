package com.mycompany.ricardobegali.servico;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Envia e-mails transacionais pela API HTTPS do Brevo.
 *
 * Variaveis de ambiente:
 * BREVO_API_KEY - chave da API transacional do Brevo
 * MAIL_FROM     - endereco de remetente validado no Brevo
 * MAIL_FROM_NAME - nome exibido como remetente (opcional)
 * APP_BASE_URL  - URL publica da aplicacao, sem barra no final (opcional)
 */
public final class EmailService {

    private static final Logger LOG = Logger.getLogger(EmailService.class.getName());
    private static final String BREVO_ENDPOINT = "https://api.brevo.com/v3/smtp/email";

    private EmailService() {
    }

    public static String getUrlBase() {
        String base = AppConfig.get("APP_BASE_URL", "");
        while (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        return base;
    }

    public static boolean enviarRecuperacaoSenha(
            String destino, String nomeUsuario, String link, int minutosValidade) {

        String chave = AppConfig.get("BREVO_API_KEY", "");
        String remetente = AppConfig.get("MAIL_FROM", "");
        String nomeRemetente = AppConfig.get("MAIL_FROM_NAME", "Inovar Barbearia");

        if (chave.isBlank() || remetente.isBlank()) {
            LOG.warning("Brevo nao configurado. Defina BREVO_API_KEY e MAIL_FROM.");
            LOG.info("[MODO DESENVOLVIMENTO] Link de recuperacao para " + destino + ": " + link);
            return false;
        }

        String corpoHtml = montarHtml(nomeUsuario, link, minutosValidade);
        String json = "{"
                + "\"sender\":{\"name\":\"" + jsonEscape(nomeRemetente) + "\",\"email\":\"" + jsonEscape(remetente) + "\"},"
                + "\"to\":[{\"email\":\"" + jsonEscape(destino) + "\"}],"
                + "\"subject\":\"Recuperacao de senha - Inovar Barbearia\","
                + "\"htmlContent\":\"" + jsonEscape(corpoHtml) + "\""
                + "}";

        try {
            HttpClient cliente = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(10))
                    .build();

            HttpRequest requisicao = HttpRequest.newBuilder(URI.create(BREVO_ENDPOINT))
                    .timeout(Duration.ofSeconds(20))
                    .header("accept", "application/json")
                    .header("content-type", "application/json; charset=utf-8")
                    .header("api-key", chave)
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> resposta = cliente.send(
                    requisicao, HttpResponse.BodyHandlers.ofString());

            if (resposta.statusCode() >= 200 && resposta.statusCode() < 300) {
                LOG.info("E-mail de recuperacao aceito pelo Brevo para " + destino);
                return true;
            }

            LOG.severe("Brevo retornou HTTP " + resposta.statusCode() + ": " + resposta.body());
            return false;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOG.log(Level.SEVERE, "Envio pelo Brevo foi interrompido.", e);
            return false;
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Falha ao enviar e-mail pelo Brevo.", e);
            return false;
        }
    }

    private static String montarHtml(String nomeUsuario, String link, int minutos) {
        String nome = escaparHtml(nomeUsuario);
        String url = escaparHtml(link);

        return "<div style=\"font-family:Arial,sans-serif;color:#333\">"
                + "<h2>Recuperacao de senha</h2>"
                + "<p>Ola, <b>" + nome + "</b>!</p>"
                + "<p>Recebemos um pedido para redefinir a senha da sua conta na Inovar Barbearia.</p>"
                + "<p><a href=\"" + url + "\" style=\"background:#333;color:#fff;padding:10px 20px;"
                + "border-radius:4px;text-decoration:none\">Redefinir minha senha</a></p>"
                + "<p>Se o botao nao funcionar, copie este endereco: " + url + "</p>"
                + "<p>Este link vale por <b>" + minutos + " minutos</b> e so pode ser usado uma vez.</p>"
                + "<p>Se voce nao solicitou a troca, ignore esta mensagem.</p>"
                + "</div>";
    }

    private static String escaparHtml(String valor) {
        if (valor == null) {
            return "";
        }
        return valor.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private static String jsonEscape(String valor) {
        StringBuilder resultado = new StringBuilder(valor.length() + 16);
        for (char caractere : valor.toCharArray()) {
            switch (caractere) {
                case '"': resultado.append("\\\""); break;
                case '\\': resultado.append("\\\\"); break;
                case '\n': resultado.append("\\n"); break;
                case '\r': resultado.append("\\r"); break;
                case '\t': resultado.append("\\t"); break;
                default:
                    if (caractere < 0x20) {
                        resultado.append(String.format("\\u%04x", (int) caractere));
                    } else {
                        resultado.append(caractere);
                    }
            }
        }
        return resultado.toString();
    }
}
