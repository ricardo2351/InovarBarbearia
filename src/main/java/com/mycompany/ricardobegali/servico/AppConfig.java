package com.mycompany.ricardobegali.servico;

/**
 * Centraliza a leitura das configuracoes da aplicacao.
 * Variaveis de ambiente tem prioridade sobre propriedades da JVM.
 */
public final class AppConfig {

    private AppConfig() {
    }

    public static String get(String chave, String padrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.isBlank()) {
            valor = System.getProperty(chave);
        }
        return (valor == null || valor.isBlank()) ? padrao : valor.trim();
    }
}
