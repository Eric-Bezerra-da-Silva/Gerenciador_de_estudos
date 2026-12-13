package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.model.StatusDisciplina;
import br.com.gerenciadorestudos.service.BoletimService;
import br.com.gerenciadorestudos.service.dto.BoletimDisciplina;
import br.com.gerenciadorestudos.service.dto.NotaAvaliacao;

public class BoletimTela extends TelaBase {

    private final BoletimService boletimService;

    public BoletimTela(ConsoleIO io, ContextoUsuario contexto, BoletimService boletimService) {
        super(io, contexto);
        this.boletimService = boletimService;
    }

    public void consultar() {
        exigirAlunoComDisciplinas().ifPresent(aluno -> {
            io.escrever("===== BOLETIM DO ALUNO =====");
            io.escrever("Aluno: " + aluno.getNome());

            for (BoletimDisciplina item : boletimService.gerar(aluno)) {
                io.escrever("\nDisciplina: " + item.disciplina());

                for (NotaAvaliacao nota : item.avaliacoes()) {
                    io.escrever(nota.tipo() + ": " + Formatador.nota(nota.nota()));
                }

                io.escrever("Média: " + Formatador.nota(item.media()));
                io.escrever("Situação: " + item.situacao());

                if (item.situacao() == StatusDisciplina.EM_ANDAMENTO) {
                    io.escrever("Ainda faltam notas a lançar!");
                }
            }
        });
    }
}
