package br.com.gerenciadorestudos.service;

import br.com.gerenciadorestudos.exception.NotaInvalidaException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Atividade;
import br.com.gerenciadorestudos.model.Avaliacao;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.repository.AlunoRepository;

import java.util.List;

public class AvaliacaoService {

    private final AlunoRepository alunoRepository;

    public AvaliacaoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Avaliacao> listarAvaliacoes(Disciplina disciplina) {
        return disciplina.getAvaliacoes();
    }

    /** A validação (0 a nota máxima) fica na própria Atividade; aqui só orquestramos e salvamos. */
    public void lancarNota(Aluno aluno, Atividade atividade, double nota)
            throws NotaInvalidaException {
        atividade.setNotaObtida(nota);
        alunoRepository.salvar(aluno);
    }
}
