package br.com.gerenciadorestudos.ui.console;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;

/**
 * Único ponto do sistema que toca em Scanner/System.out.
 * Lê sempre linha inteira, o que elimina os bugs de nextInt()/nextLine().
 */
public class ConsoleIO implements AutoCloseable {

    private final Scanner scanner;
    private final PrintStream saida;

    public ConsoleIO(InputStream entrada, PrintStream saida) {
        this.scanner = new Scanner(entrada);
        this.saida = saida;
    }

    public void escrever(String texto) {
        saida.println(texto);
    }

    public void escreverSemQuebra(String texto) {
        saida.print(texto);
        saida.flush();
    }

    public String lerTexto(String pergunta) {
        escreverSemQuebra(pergunta);
        return scanner.nextLine().trim();
    }

    public int lerInt(String pergunta) {
        while (true) {
            String linha = lerTexto(pergunta);
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                escrever("Digite um número válido!");
            }
        }
    }

    /** Aceita 6.5 e 6,5. */
    public double lerDouble(String pergunta) {
        while (true) {
            String linha = lerTexto(pergunta).replace(',', '.');
            try {
                double valor = Double.parseDouble(linha);
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem abaixo
            }
            escrever("Digite uma nota numérica válida!");
        }
    }

    public boolean confirmar(String pergunta) {
        return lerTexto(pergunta + " (S/N): ").equalsIgnoreCase("S");
    }

    /** Mostra uma lista numerada e devolve o item escolhido (vazio se a escolha for inválida). */
    public <T> Optional<T> escolher(String titulo, String pergunta, List<T> itens,
                                    Function<T, String> rotulo) {
        escrever("\n===== " + titulo + " =====");
        for (int i = 0; i < itens.size(); i++) {
            escrever((i + 1) + " - " + rotulo.apply(itens.get(i)));
        }
        int escolha = lerInt(pergunta);
        if (escolha < 1 || escolha > itens.size()) {
            return Optional.empty();
        }
        return Optional.of(itens.get(escolha - 1));
    }

    @Override
    public void close() {
        scanner.close();
    }
}
