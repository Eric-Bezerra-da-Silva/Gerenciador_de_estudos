package br.com.gerenciadorestudos.model;

import br.com.gerenciadorestudos.exception.NotaInvalidaException;

public abstract class Atividade {

    private final String titulo;
    private final double notaMaxima;
    private double notaObtida;
    private boolean lancada;

    protected Atividade(String titulo, double notaMaxima) {
        this.titulo = titulo;
        this.notaMaxima = notaMaxima;
        this.notaObtida = 0;
        this.lancada = false;
    }

    public void setNotaObtida(double nota) throws NotaInvalidaException {
        if (Double.isNaN(nota) || nota < 0 || nota > notaMaxima) {
            throw new NotaInvalidaException(
                    "Nota inválida! Informe um valor entre 0 e " + notaMaxima + ".");
        }
        this.notaObtida = nota;
        this.lancada = true;
    }

    public double getNotaObtida() {
        return notaObtida;
    }

    /** Diferencia "nota 0 lançada" de "nota ainda não lançada". */
    public boolean isLancada() {
        return lancada;
    }

    public String getTitulo() {
        return titulo;
    }

    /** Cada tipo de atividade explica a si mesmo (método abstrato = polimorfismo). */
    public abstract String getDescricao();

    public double getNotaMaxima() {
        return notaMaxima;
    }
}
