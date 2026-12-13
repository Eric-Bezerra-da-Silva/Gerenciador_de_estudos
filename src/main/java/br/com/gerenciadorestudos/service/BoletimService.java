package br.com.gerenciadorestudos.service;

import br.com.gerenciadorestudos.model.Aluno;
import br.com.gerenciadorestudos.model.Avaliacao;
import br.com.gerenciadorestudos.model.Disciplina;
import br.com.gerenciadorestudos.service.dto.BoletimDisciplina;
import br.com.gerenciadorestudos.service.dto.NotaAvaliacao;

import java.util.ArrayList;
import java.util.List;

public class BoletimService {

    /** Somente leitura: gerar o boletim não altera nenhuma disciplina. */
    public List<BoletimDisciplina> gerar(Aluno aluno) {
        List<BoletimDisciplina> boletim = new ArrayList<>();

        for (Disciplina disciplina : aluno.getDisciplinas()) {
            List<NotaAvaliacao> notas = new ArrayList<>();
            for (Avaliacao avaliacao : disciplina.getAvaliacoes()) {
                notas.add(new NotaAvaliacao(avaliacao.getTipo(), avaliacao.calcularNota()));
            }
            boletim.add(new BoletimDisciplina(
                    disciplina.getNome(),
                    disciplina.getProfessor(),
                    notas,
                    disciplina.calcularMedia(),
                    disciplina.getStatus()));
        }
        return boletim;
    }
}
