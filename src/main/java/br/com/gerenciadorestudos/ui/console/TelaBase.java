package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.model.Aluno;

import java.util.Optional;

/** Comportamento comum às telas: acesso ao console e as validações "tem aluno / tem disciplina". */
abstract class TelaBase {

    protected final ConsoleIO io;
    protected final ContextoUsuario contexto;

    protected TelaBase(ConsoleIO io, ContextoUsuario contexto) {
        this.io = io;
        this.contexto = contexto;
    }

    protected Optional<Aluno> exigirAluno() {
        if (!contexto.temAluno()) {
            io.escrever("Cadastre um aluno primeiro!");
            return Optional.empty();
        }
        return Optional.of(contexto.getAluno());
    }

    protected Optional<Aluno> exigirAlunoComDisciplinas() {
        return exigirAluno().filter(aluno -> {
            if (aluno.getDisciplinas().isEmpty()) {
                io.escrever("Nenhuma disciplina cadastrada!");
                return false;
            }
            return true;
        });
    }
}
