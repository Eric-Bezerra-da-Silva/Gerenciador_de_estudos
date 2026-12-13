package br.com.gerenciadorestudos.repository.memoria;

import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.SessaoEstudo;
import br.com.gerenciadorestudos.repository.SessaoEstudoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class SessaoEstudoRepositoryMemoria implements SessaoEstudoRepository {

    private final List<SessaoEstudo> sessoes = new ArrayList<>();
    private final AtomicLong sequencia = new AtomicLong(1);

    @Override
    public SessaoEstudo salvar(SessaoEstudo sessao) {
        if (sessao.getId() == null) {
            sessao.setId(sequencia.getAndIncrement());
            sessoes.add(sessao);
        }
        return sessao;
    }

    @Override
    public Optional<SessaoEstudo> buscarAtivaPorAluno(Aluno aluno) {
        return sessoes.stream()
                .filter(s -> s.getAluno() == aluno && s.isAtiva())
                .findFirst();
    }

    @Override
    public List<SessaoEstudo> listarPorAluno(Aluno aluno) {
        return sessoes.stream().filter(s -> s.getAluno() == aluno).toList();
    }
}
