package br.com.gerenciadorestudos.repository;

import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.SessaoEstudo;

import java.util.List;
import java.util.Optional;

public interface SessaoEstudoRepository {

    SessaoEstudo salvar(SessaoEstudo sessao);

    /** Sessão ainda não finalizada do aluno, se houver. */
    Optional<SessaoEstudo> buscarAtivaPorAluno(Aluno aluno);

    List<SessaoEstudo> listarPorAluno(Aluno aluno);
}
