package br.com.gerenciadorestudos.model;

public class Prova extends Atividade {

    public static final double NOTA_MAXIMA = 7.0;

    public Prova(String titulo) {
        super(titulo, NOTA_MAXIMA);
    }

    @Override
    public String getDescricao() {
        return "Prova individual escrita";
    }
}
