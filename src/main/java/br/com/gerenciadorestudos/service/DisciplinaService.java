package br.com.gerenciadorestudos.service;

import br.com.gerenciadorestudos.exception.DisciplinaInvalidaException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.repository.AlunoRepository;

import java.util.List;

public class DisciplinaService {

    private final AlunoRepository alunoRepository;

    public DisciplinaService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Disciplina adicionar(Aluno aluno, String nome, String professor)
            throws DisciplinaInvalidaException {
        Disciplina disciplina = new Disciplina(nome, professor);
        aluno.adicionarDisciplina(disciplina);
        alunoRepository.salvar(aluno);
        return disciplina;
    }

    public List<Disciplina> listar(Aluno aluno) {
        return aluno.getDisciplinas();
    }

    public void remover(Aluno aluno, Disciplina disciplina) {
        aluno.removerDisciplina(disciplina);
        alunoRepository.salvar(aluno);
    }
}
