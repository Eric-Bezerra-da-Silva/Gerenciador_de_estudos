package br.com.gerenciadorestudos.service;

import br.com.gerenciadorestudos.exception.AlunoInvalidoException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.repository.AlunoRepository;

public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno cadastrar(String nome, String matricula, String curso, int semestre)
            throws AlunoInvalidoException {
        Aluno aluno = new Aluno(nome, matricula, curso, semestre);
        exigirMatriculaLivre(aluno.getMatricula(), null);
        return alunoRepository.salvar(aluno);
    }

    public void alterarNome(Aluno aluno, String nome) throws AlunoInvalidoException {
        aluno.setNome(nome);
        alunoRepository.salvar(aluno);
    }

    public void alterarMatricula(Aluno aluno, String matricula) throws AlunoInvalidoException {
        String antiga = aluno.getMatricula();
        aluno.setMatricula(matricula);
        try {
            exigirMatriculaLivre(aluno.getMatricula(), aluno);
        } catch (AlunoInvalidoException e) {
            aluno.setMatricula(antiga);
            throw e;
        }
        alunoRepository.salvar(aluno);
    }

    public void alterarCurso(Aluno aluno, String curso) throws AlunoInvalidoException {
        aluno.setCurso(curso);
        alunoRepository.salvar(aluno);
    }

    public void alterarSemestre(Aluno aluno, int semestre) throws AlunoInvalidoException {
        aluno.setSemestre(semestre);
        alunoRepository.salvar(aluno);
    }

    private void exigirMatriculaLivre(String matricula, Aluno proprio) throws AlunoInvalidoException {
        boolean emUso = alunoRepository.buscarPorMatricula(matricula)
                .filter(outro -> outro != proprio)
                .isPresent();
        if (emUso) {
            throw new AlunoInvalidoException("Já existe um aluno com essa matrícula!");
        }
    }
}
