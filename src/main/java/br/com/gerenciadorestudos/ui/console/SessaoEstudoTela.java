package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.exception.GerenciadorException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.model.SessaoEstudo;
import br.com.gerenciadorestudos.service.SessaoEstudoService;

import java.util.Optional;

public class SessaoEstudoTela extends TelaBase {

    private final SessaoEstudoService sessaoService;
    private final DisciplinaTela disciplinaTela;

    public SessaoEstudoTela(ConsoleIO io, ContextoUsuario contexto,
                            SessaoEstudoService sessaoService, DisciplinaTela disciplinaTela) {
        super(io, contexto);
        this.sessaoService = sessaoService;
        this.disciplinaTela = disciplinaTela;
    }

    public void iniciar() {
        Optional<Aluno> aluno = exigirAlunoComDisciplinas();
        if (aluno.isEmpty()) {
            return;
        }
        if (sessaoService.possuiSessaoAtiva(aluno.get())) {
            io.escrever("Já existe uma sessão de estudo em andamento!");
            return;
        }

        Optional<Disciplina> disciplina = disciplinaTela.escolher("INICIAR SESSÃO DE ESTUDO");
        if (disciplina.isEmpty()) {
            return;
        }

        String assunto = io.lerTexto("Digite o assunto estudado: ");
        try {
            sessaoService.iniciar(aluno.get(), disciplina.get(), assunto);
            io.escrever("Sessão de estudo iniciada com sucesso!");
        } catch (GerenciadorException e) {
            io.escrever("Erro: " + e.getMessage());
        }
    }

    public void finalizar() {
        exigirAluno().ifPresent(aluno -> {
            try {
                SessaoEstudo sessao = sessaoService.finalizar(aluno);
                io.escrever("Tempo estudado: " + Formatador.duracao(sessao.getDuracao()));
                io.escrever("O assunto estudado foi: " + sessao.getAssunto());
                io.escrever("Sessão finalizada com sucesso!");
            } catch (GerenciadorException e) {
                io.escrever(e.getMessage());
            }
        });
    }
}
