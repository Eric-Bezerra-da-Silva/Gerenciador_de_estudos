package br.com.gerenciadorestudos.repository.memoria;

import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.repository.AlunoRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class AlunoRepositoryMemoria implements AlunoRepository {

    private final Map<Long, Aluno> alunos = new LinkedHashMap<>();
    private final AtomicLong sequenciaAluno = new AtomicLong(1);
    private final AtomicLong sequenciaDisciplina = new AtomicLong(1);

    @Override
    public Aluno salvar(Aluno aluno) {
        if (aluno.getId() == null) {
            aluno.setId(sequenciaAluno.getAndIncrement());
        }
        for (Disciplina disciplina : aluno.getDisciplinas()) {
            if (disciplina.getId() == null) {
                disciplina.setId(sequenciaDisciplina.getAndIncrement());
            }
        }
        alunos.put(aluno.getId(), aluno);
        return aluno;
    }

    @Override
    public Optional<Aluno> buscarPorId(Long id) {
        return Optional.ofNullable(alunos.get(id));
    }

    @Override
    public Optional<Aluno> buscarPorMatricula(String matricula) {
        return alunos.values().stream()
                .filter(a -> a.getMatricula().equalsIgnoreCase(matricula.trim()))
                .findFirst();
    }

    @Override
    public List<Aluno> listarTodos() {
        return new ArrayList<>(alunos.values());
    }

    @Override
    public void remover(Long id) {
        alunos.remove(id);
    }
}
