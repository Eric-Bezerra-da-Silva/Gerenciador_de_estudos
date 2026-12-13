package br.com.gerenciadorestudos.model;

import br.com.gerenciadorestudos.exception.AlunoInvalidoException;
import br.com.gerenciadorestudos.exception.DisciplinaInvalidaException;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Raiz do agregado: o aluno é dono das suas disciplinas. */
public class Aluno {

    private Long id;
    private String nome;
    private String matricula;
    private String curso;
    private int semestre;
    // Set = não aceita repetidos; LinkedHashSet mantém a ordem de cadastro.
    private final Set<Disciplina> disciplinas = new LinkedHashSet<>();

    public Aluno(String nome, String matricula, String curso, int semestre)
            throws AlunoInvalidoException {
        this.nome = exigirTexto(nome, "O nome");
        this.matricula = exigirTexto(matricula, "A matrícula");
        this.curso = exigirTexto(curso, "O curso");
        this.semestre = exigirSemestre(semestre);
    }

    public void adicionarDisciplina(Disciplina disciplina) throws DisciplinaInvalidaException {
        if (!disciplinas.add(disciplina)) {
            throw new DisciplinaInvalidaException(
                    "Você já possui a disciplina \"" + disciplina.getNome() + "\"!");
        }
    }

    public void removerDisciplina(Disciplina disciplina) {
        disciplinas.remove(disciplina);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public String getCurso() { return curso; }
    public int getSemestre() { return semestre; }

    public List<Disciplina> getDisciplinas() {
        return List.copyOf(disciplinas);
    }

    public void setNome(String nome) throws AlunoInvalidoException {
        this.nome = exigirTexto(nome, "O nome");
    }

    public void setMatricula(String matricula) throws AlunoInvalidoException {
        this.matricula = exigirTexto(matricula, "A matrícula");
    }

    public void setCurso(String curso) throws AlunoInvalidoException {
        this.curso = exigirTexto(curso, "O curso");
    }

    public void setSemestre(int semestre) throws AlunoInvalidoException {
        this.semestre = exigirSemestre(semestre);
    }

    private static int exigirSemestre(int semestre) throws AlunoInvalidoException {
        if (semestre < 1) {
            throw new AlunoInvalidoException("O semestre deve ser maior que zero!");
        }
        return semestre;
    }

    private static String exigirTexto(String valor, String campo) throws AlunoInvalidoException {
        if (valor == null || valor.isBlank()) {
            throw new AlunoInvalidoException(campo + " não pode ficar vazio!");
        }
        return valor.trim();
    }
}
