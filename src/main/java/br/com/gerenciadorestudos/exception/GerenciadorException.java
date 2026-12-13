package br.com.gerenciadorestudos.exception;

/** Raiz de todas as exceções de regra de negócio do sistema. */
public class GerenciadorException extends Exception {

    public GerenciadorException(String mensagem) {
        super(mensagem);
    }
}
