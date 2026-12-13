package br.com.gerenciadorestudos.ui.console;

import java.time.Duration;
import java.util.Locale;

/** Formatação de valores para exibição. */
public final class Formatador {

    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    private Formatador() {
    }

    public static String nota(double valor) {
        return String.format(PT_BR, "%.2f", valor);
    }

    public static String duracao(Duration duracao) {
        return duracao.toHours() + "h " + duracao.toMinutesPart() + "min "
                + duracao.toSecondsPart() + "s";
    }
}
