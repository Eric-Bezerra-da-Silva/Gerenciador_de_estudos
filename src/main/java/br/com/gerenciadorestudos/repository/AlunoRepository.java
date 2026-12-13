package br.com.gerenciadorestudos.repository;

import br.com.gerenciadorestudos.model.Aluno;

import java.util.List;
import java.util.Optional;

/**
 * Contrato de persistência de alunos (e, pelo agregado, de suas disciplinas).
 * Hoje há uma implementação em memória; depois basta criar uma JDBC/JPA.
 */
public interface AlunoRepository {

    /** Insere (id nulo) ou atualiza (id preenchido) e devolve o aluno salvo. */
    Aluno salvar(Aluno aluno);

    Optional<Aluno> buscarPorId(Long id);

    Optional<Aluno> buscarPorMatricula(String matricula);

    List<Aluno> listarTodos();

    void remover(Long id);
}
