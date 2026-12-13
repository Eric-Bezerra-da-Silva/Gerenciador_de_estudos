package br.com.gerenciadorestudos.model;

public class Trabalho extends Atividade {

    public static final double NOTA_MAXIMA = 2.0;

    public Trabalho(String titulo) {
        super(titulo, NOTA_MAXIMA);
    }

    @Override
    public String getDescricao() {
        return "Trabalho entregue ao professor";
    }
}
