package br.com.gerenciadorestudos.model;

import java.time.Duration;
import java.time.LocalDateTime;

/** Registro de uma sessão de estudo. Não imprime nada: só guarda dados e regras. */
public class SessaoEstudo {

    private Long id;
    private final Aluno aluno;
    private final Disciplina disciplina;
    private final String assunto;
    private final LocalDateTime inicio;
    private LocalDateTime fim;

    public SessaoEstudo(Aluno aluno, Disciplina disciplina, String assunto) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.assunto = assunto.trim();
        this.inicio = LocalDateTime.now();
    }

    public void finalizar() {
        if (fim == null) {
            this.fim = LocalDateTime.now();
        }
    }

    public boolean isAtiva() {
        return fim == null;
    }

    /** Usa LocalDateTime, então sessões que viram a meia-noite são calculadas corretamente. */
    public Duration getDuracao() {
        return Duration.between(inicio, fim != null ? fim : LocalDateTime.now());
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public String getAssunto() { return assunto; }
    public LocalDateTime getInicio() { return inicio; }
    public LocalDateTime getFim() { return fim; }
}
