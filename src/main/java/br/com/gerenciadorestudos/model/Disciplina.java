package br.com.gerenciadorestudos.model;

import br.com.gerenciadorestudos.exception.DisciplinaInvalidaException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Disciplina {

    public static final double MEDIA_APROVACAO = 5.0;

    private Long id;
    private final String nome;
    private final String professor;
    private final List<Avaliacao> avaliacoes;

    public Disciplina(String nome, String professor) throws DisciplinaInvalidaException {
        if (nome == null || nome.isBlank()) {
            throw new DisciplinaInvalidaException("O nome da disciplina não pode ficar vazio!");
        }
        this.nome = nome.trim();
        this.professor = professor == null ? "" : professor.trim();
        this.avaliacoes = new ArrayList<>();

        for (TipoAvaliacao tipo : TipoAvaliacao.values()) {
            this.avaliacoes.add(new Avaliacao(tipo));
        }
    }

    public double calcularMedia() {
        double soma = 0;
        for (Avaliacao avaliacao : avaliacoes) {
            soma += avaliacao.calcularNota();
        }
        return soma / avaliacoes.size();
    }

    /**
     * Situação calculada na hora (nunca armazenada), para que consultar
     * o boletim não altere o estado da disciplina.
     */
    public StatusDisciplina getStatus() {
        boolean todasLancadas = avaliacoes.stream().allMatch(Avaliacao::isCompleta);
        if (!todasLancadas) {
            return StatusDisciplina.EM_ANDAMENTO;
        }
        return calcularMedia() >= MEDIA_APROVACAO
                ? StatusDisciplina.APROVADO
                : StatusDisciplina.REPROVADO;
    }

    /** Duas disciplinas são a mesma se tiverem o mesmo nome (ignora maiúsculas/minúsculas). */
    @Override
    public boolean equals(Object outro) {
        if (this == outro) {
            return true;
        }
        if (!(outro instanceof Disciplina d)) {
            return false;
        }
        return nome.equalsIgnoreCase(d.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(Locale.ROOT));
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public String getProfessor() { return professor; }
    public List<Avaliacao> getAvaliacoes() { return List.copyOf(avaliacoes); }
}
