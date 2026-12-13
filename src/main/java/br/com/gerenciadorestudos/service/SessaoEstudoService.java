package br.com.gerenciadorestudos.service;

import br.com.gerenciadorestudos.exception.SessaoEstudoException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.model.SessaoEstudo;
import br.com.gerenciadorestudos.repository.SessaoEstudoRepository;

import java.time.Duration;
import java.util.List;

public class SessaoEstudoService {

    private final SessaoEstudoRepository sessaoRepository;

    public SessaoEstudoService(SessaoEstudoRepository sessaoRepository) {
        this.sessaoRepository = sessaoRepository;
    }

    public boolean possuiSessaoAtiva(Aluno aluno) {
        return sessaoRepository.buscarAtivaPorAluno(aluno).isPresent();
    }

    public SessaoEstudo iniciar(Aluno aluno, Disciplina disciplina, String assunto)
            throws SessaoEstudoException {
        if (possuiSessaoAtiva(aluno)) {
            throw new SessaoEstudoException("Já existe uma sessão de estudo em andamento!");
        }
        if (assunto == null || assunto.isBlank()) {
            throw new SessaoEstudoException("O assunto estudado não pode ficar vazio!");
        }
        return sessaoRepository.salvar(new SessaoEstudo(aluno, disciplina, assunto));
    }

    public SessaoEstudo finalizar(Aluno aluno) throws SessaoEstudoException {
        SessaoEstudo sessao = sessaoRepository.buscarAtivaPorAluno(aluno)
                .orElseThrow(() -> new SessaoEstudoException("Nenhuma sessão de estudo em andamento!"));
        sessao.finalizar();
        return sessaoRepository.salvar(sessao);
    }

    public List<SessaoEstudo> historico(Aluno aluno) {
        return sessaoRepository.listarPorAluno(aluno);
    }

    /** Total estudado pelo aluno (já pronto para relatórios futuros). */
    public Duration tempoTotalEstudado(Aluno aluno) {
        return sessaoRepository.listarPorAluno(aluno).stream()
                .filter(s -> !s.isAtiva())
                .map(SessaoEstudo::getDuracao)
                .reduce(Duration.ZERO, Duration::plus);
    }
}
