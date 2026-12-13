package br.com.gerenciadorestudos.ui.console;

/** Só desenha o menu e encaminha cada opção para a tela responsável. */
public class MenuPrincipal {

    private final ConsoleIO io;
    private final AlunoTela alunoTela;
    private final DisciplinaTela disciplinaTela;
    private final AvaliacaoTela avaliacaoTela;
    private final BoletimTela boletimTela;
    private final SessaoEstudoTela sessaoTela;

    public MenuPrincipal(ConsoleIO io, AlunoTela alunoTela, DisciplinaTela disciplinaTela,
                         AvaliacaoTela avaliacaoTela, BoletimTela boletimTela,
                         SessaoEstudoTela sessaoTela) {
        this.io = io;
        this.alunoTela = alunoTela;
        this.disciplinaTela = disciplinaTela;
        this.avaliacaoTela = avaliacaoTela;
        this.boletimTela = boletimTela;
        this.sessaoTela = sessaoTela;
    }

    public void executar() {
        int opcao;
        do {
            exibir();
            opcao = io.lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> alunoTela.cadastrar();
                case 2 -> disciplinaTela.cadastrar();
                case 3 -> disciplinaTela.listar();
                case 4 -> avaliacaoTela.lancarNotas();
                case 5 -> boletimTela.consultar();
                case 6 -> sessaoTela.iniciar();
                case 7 -> sessaoTela.finalizar();
                case 8 -> alunoTela.visualizarPerfil();
                case 9 -> alunoTela.editarPerfil();
                case 0 -> io.escrever("Encerrando sistema...");
                default -> io.escrever("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void exibir() {
        io.escrever("\n===== GERENCIADOR DE ESTUDOS =====");
        io.escrever("1 - Cadastrar aluno");
        io.escrever("2 - Cadastrar disciplina");
        io.escrever("3 - Visualizar disciplinas");
        io.escrever("4 - Gerenciar avaliações e atividades");
        io.escrever("5 - Consultar boletim");
        io.escrever("6 - Iniciar sessão de estudo");
        io.escrever("7 - Finalizar sessão de estudo");
        io.escrever("8 - Visualizar meu perfil");
        io.escrever("9 - Editar meu perfil");
        io.escrever("0 - Sair");
    }
}
