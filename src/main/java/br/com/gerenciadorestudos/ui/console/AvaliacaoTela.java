package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.exception.NotaInvalidaException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Atividade;
import br.com.gerenciadorestudos.model.Avaliacao;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.service.AvaliacaoService;

import java.util.Optional;

public class AvaliacaoTela extends TelaBase {

    private final AvaliacaoService avaliacaoService;
    private final DisciplinaTela disciplinaTela;

    public AvaliacaoTela(ConsoleIO io, ContextoUsuario contexto,
                         AvaliacaoService avaliacaoService, DisciplinaTela disciplinaTela) {
        super(io, contexto);
        this.avaliacaoService = avaliacaoService;
        this.disciplinaTela = disciplinaTela;
    }

    public void lancarNotas() {
        Optional<Aluno> aluno = exigirAlunoComDisciplinas();
        if (aluno.isEmpty()) {
            return;
        }

        Optional<Disciplina> disciplina = disciplinaTela.escolher("ESCOLHER DISCIPLINA");
        if (disciplina.isEmpty()) {
            return;
        }

        Optional<Avaliacao> avaliacao = io.escolher("ESCOLHER AVALIAÇÃO", "Escolha a avaliação: ",
                avaliacaoService.listarAvaliacoes(disciplina.get()),
                a -> a.getTipo().name());
        if (avaliacao.isEmpty()) {
            io.escrever("Avaliação inválida!");
            return;
        }

        io.escrever("\n===== NOTAS DA " + avaliacao.get().getTipo() + " =====");
        for (Atividade atividade : avaliacao.get().getAtividades()) {
            lerNotaDe(aluno.get(), atividade);
        }

        io.escrever("\n===== RESULTADO =====");
        io.escrever("Disciplina: " + disciplina.get().getNome());
        io.escrever("Avaliação: " + avaliacao.get().getTipo());
        io.escrever("Nota total: " + Formatador.nota(avaliacao.get().calcularNota()));
        io.escrever("Notas cadastradas com sucesso!");
    }

    /** Repete a pergunta até a nota ser aceita pela regra de negócio. */
    private void lerNotaDe(Aluno aluno, Atividade atividade) {
        io.escrever("\n" + atividade.getTitulo() + ": " + atividade.getDescricao());
        while (true) {
            double nota = io.lerDouble("Digite a nota de " + atividade.getTitulo()
                    + " (0 a " + atividade.getNotaMaxima() + "): ");
            try {
                avaliacaoService.lancarNota(aluno, atividade, nota);
                return;
            } catch (NotaInvalidaException e) {
                io.escrever("Erro: " + e.getMessage());
            }
        }
    }
}
