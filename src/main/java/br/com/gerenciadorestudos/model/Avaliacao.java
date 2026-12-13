package br.com.gerenciadorestudos.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Uma avaliação (AV1, AV2 ou AV3) vale 10 pontos:
 * prova (7) + trabalho (2) + atividade em sala (1).
 */
public class Avaliacao implements Calculavel {

    private final TipoAvaliacao tipo;
    private final List<Atividade> atividades;

    public Avaliacao(TipoAvaliacao tipo) {
        this.tipo = tipo;
        this.atividades = new ArrayList<>();
        atividades.add(new Prova("Prova"));
        atividades.add(new Trabalho("Trabalho"));
        atividades.add(new AtividadeEmSala("Atividade em sala"));
    }

    @Override
    public double calcularNota() {
        double soma = 0;
        for (Atividade atividade : atividades) {
            soma += atividade.getNotaObtida();
        }
        return soma;
    }

    /** true quando todas as atividades já tiveram nota lançada. */
    public boolean isCompleta() {
        return atividades.stream().allMatch(Atividade::isLancada);
    }

    public TipoAvaliacao getTipo() {
        return tipo;
    }

    public List<Atividade> getAtividades() {
        return List.copyOf(atividades);
    }
}
