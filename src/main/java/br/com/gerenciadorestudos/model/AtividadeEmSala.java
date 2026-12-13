package br.com.gerenciadorestudos.model;

public class AtividadeEmSala extends Atividade {

    public static final double NOTA_MAXIMA = 1.0;

    public AtividadeEmSala(String titulo) {
        super(titulo, NOTA_MAXIMA);
    }

    @Override
    public String getDescricao() {
        return "Exercício feito durante a aula";
    }
}
