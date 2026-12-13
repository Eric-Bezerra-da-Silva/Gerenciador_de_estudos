package br.com.gerenciadorestudos;

import br.com.gerenciadorestudos.repository.AlunoRepository;
import br.com.gerenciadorestudos.repository.SessaoEstudoRepository;
import br.com.gerenciadorestudos.repository.memoria.AlunoRepositoryMemoria;
import br.com.gerenciadorestudos.repository.memoria.SessaoEstudoRepositoryMemoria;
import br.com.gerenciadorestudos.service.AlunoService;
import br.com.gerenciadorestudos.service.AvaliacaoService;
import br.com.gerenciadorestudos.service.BoletimService;
import br.com.gerenciadorestudos.service.DisciplinaService;
import br.com.gerenciadorestudos.service.SessaoEstudoService;
import br.com.gerenciadorestudos.ui.console.AlunoTela;
import br.com.gerenciadorestudos.ui.console.AvaliacaoTela;
import br.com.gerenciadorestudos.ui.console.BoletimTela;
import br.com.gerenciadorestudos.ui.console.ConsoleIO;
import br.com.gerenciadorestudos.ui.console.ContextoUsuario;
import br.com.gerenciadorestudos.ui.console.DisciplinaTela;
import br.com.gerenciadorestudos.ui.console.MenuPrincipal;
import br.com.gerenciadorestudos.ui.console.SessaoEstudoTela;

import java.util.NoSuchElementException;

/**
 * Raiz de composição: o único lugar que conhece todas as implementações
 * e as conecta. Trocar memória por banco = mudar só as duas primeiras linhas.
 */
public class Main {

    public static void main(String[] args) {
        // Persistência (trocar por JDBC/JPA no futuro)
        AlunoRepository alunoRepository = new AlunoRepositoryMemoria();
        SessaoEstudoRepository sessaoRepository = new SessaoEstudoRepositoryMemoria();

        // Regras de negócio
        AlunoService alunoService = new AlunoService(alunoRepository);
        DisciplinaService disciplinaService = new DisciplinaService(alunoRepository);
        AvaliacaoService avaliacaoService = new AvaliacaoService(alunoRepository);
        BoletimService boletimService = new BoletimService();
        SessaoEstudoService sessaoService = new SessaoEstudoService(sessaoRepository);

        // Interface com o usuário (trocar/adicionar web no futuro)
        try (ConsoleIO io = new ConsoleIO(System.in, System.out)) {
            ContextoUsuario contexto = new ContextoUsuario();

            DisciplinaTela disciplinaTela = new DisciplinaTela(io, contexto, disciplinaService);
            AlunoTela alunoTela = new AlunoTela(io, contexto, alunoService, disciplinaTela);
            AvaliacaoTela avaliacaoTela = new AvaliacaoTela(io, contexto, avaliacaoService, disciplinaTela);
            BoletimTela boletimTela = new BoletimTela(io, contexto, boletimService);
            SessaoEstudoTela sessaoTela = new SessaoEstudoTela(io, contexto, sessaoService, disciplinaTela);

            new MenuPrincipal(io, alunoTela, disciplinaTela, avaliacaoTela, boletimTela, sessaoTela)
                    .executar();
        } catch (NoSuchElementException e) {
            System.out.println("\nEntrada encerrada. Até logo!");
        }
    }
}
