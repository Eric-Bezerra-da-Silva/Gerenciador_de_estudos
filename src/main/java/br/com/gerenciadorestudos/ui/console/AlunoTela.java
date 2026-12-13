package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.exception.GerenciadorException;
import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.service.AlunoService;

public class AlunoTela extends TelaBase {

    private final AlunoService alunoService;
    private final DisciplinaTela disciplinaTela;

    public AlunoTela(ConsoleIO io, ContextoUsuario contexto,
                     AlunoService alunoService, DisciplinaTela disciplinaTela) {
        super(io, contexto);
        this.alunoService = alunoService;
        this.disciplinaTela = disciplinaTela;
    }

    public void cadastrar() {
        io.escrever("===== CADASTRAR ALUNO =====");

        String nome = io.lerTexto("Digite seu nome: ");
        String matricula = io.lerTexto("Digite sua matrícula: ");
        String curso = io.lerTexto("Digite seu curso: ");
        int semestre = io.lerInt("Digite seu semestre: ");

        try {
            Aluno aluno = alunoService.cadastrar(nome, matricula, curso, semestre);
            contexto.setAluno(aluno);
            io.escrever("Aluno cadastrado com sucesso!");
        } catch (GerenciadorException e) {
            io.escrever("Erro: " + e.getMessage());
        }
    }

    public void visualizarPerfil() {
        exigirAluno().ifPresent(aluno -> {
            io.escrever("===== MEU PERFIL =====");
            io.escrever("Nome: " + aluno.getNome());
            io.escrever("Matrícula: " + aluno.getMatricula());
            io.escrever("Curso: " + aluno.getCurso());
            io.escrever("Semestre: " + aluno.getSemestre());
            io.escrever("Disciplinas cadastradas: " + aluno.getDisciplinas().size());
        });
    }

    public void editarPerfil() {
        exigirAluno().ifPresent(aluno -> {
            io.escrever("===== GERENCIAR PERFIL =====");
            io.escrever("1 - Alterar nome");
            io.escrever("2 - Alterar matrícula");
            io.escrever("3 - Alterar curso");
            io.escrever("4 - Alterar semestre");
            io.escrever("5 - Remover disciplina");
            io.escrever("0 - Voltar");

            int escolha = io.lerInt("Escolha uma opção: ");
            try {
                switch (escolha) {
                    case 1 -> {
                        alunoService.alterarNome(aluno, io.lerTexto("Digite o novo nome: "));
                        io.escrever("Nome atualizado com sucesso!");
                    }
                    case 2 -> {
                        alunoService.alterarMatricula(aluno, io.lerTexto("Digite a nova matrícula: "));
                        io.escrever("Matrícula atualizada com sucesso!");
                    }
                    case 3 -> {
                        alunoService.alterarCurso(aluno, io.lerTexto("Digite o novo curso: "));
                        io.escrever("Curso atualizado com sucesso!");
                    }
                    case 4 -> {
                        alunoService.alterarSemestre(aluno, io.lerInt("Digite o novo semestre: "));
                        io.escrever("Semestre atualizado com sucesso!");
                    }
                    case 5 -> disciplinaTela.remover();
                    case 0 -> io.escrever("Voltando ao menu principal...");
                    default -> io.escrever("Opção inválida!");
                }
            } catch (GerenciadorException e) {
                io.escrever("Erro: " + e.getMessage());
            }
        });
    }
}
