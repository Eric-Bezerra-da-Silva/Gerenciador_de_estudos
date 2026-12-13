package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.exception.GerenciadorException;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.service.DisciplinaService;

public class DisciplinaTela extends TelaBase {

    private final DisciplinaService disciplinaService;

    public DisciplinaTela(ConsoleIO io, ContextoUsuario contexto, DisciplinaService disciplinaService) {
        super(io, contexto);
        this.disciplinaService = disciplinaService;
    }

    public void cadastrar() {
        exigirAluno().ifPresent(aluno -> {
            io.escrever("===== CADASTRAR DISCIPLINA =====");
            String nome = io.lerTexto("Digite o nome da disciplina: ");
            String professor = io.lerTexto("Digite o nome do professor: ");

            try {
                disciplinaService.adicionar(aluno, nome, professor);
                io.escrever("Disciplina cadastrada com sucesso!");
            } catch (GerenciadorException e) {
                io.escrever("Erro: " + e.getMessage());
            }
        });
    }

    public void listar() {
        exigirAlunoComDisciplinas().ifPresent(aluno -> {
            io.escrever("===== DISCIPLINAS =====");
            for (Disciplina d : disciplinaService.listar(aluno)) {
                io.escrever(d.getNome());
            }
        });
    }

    public void remover() {
        exigirAlunoComDisciplinas().ifPresent(aluno ->
                io.escolher("REMOVER DISCIPLINA", "Escolha a disciplina: ",
                                disciplinaService.listar(aluno), Disciplina::getNome)
                        .ifPresentOrElse(selecionada -> {
                            if (io.confirmar("Deseja remover " + selecionada.getNome() + "?")) {
                                disciplinaService.remover(aluno, selecionada);
                                io.escrever("Disciplina removida com sucesso!");
                            } else {
                                io.escrever("Remoção cancelada!");
                            }
                        }, () -> io.escrever("Disciplina inválida!")));
    }

    /** Reutilizada por outras telas que precisam que o usuário escolha uma disciplina. */
    java.util.Optional<Disciplina> escolher(String titulo) {
        return exigirAlunoComDisciplinas().flatMap(aluno -> {
            var escolhida = io.escolher(titulo, "Escolha a disciplina: ",
                    disciplinaService.listar(aluno), Disciplina::getNome);
            if (escolhida.isEmpty()) {
                io.escrever("Disciplina inválida!");
            }
            return escolhida;
        });
    }
}
