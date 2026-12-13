package br.com.gerenciadorestudos.service.dto;

import br.com.gerenciadorestudos.model.StatusDisciplina;

import java.util.List;

/** Dados prontos para qualquer tela (console, web, API) exibir. */
public record BoletimDisciplina(
        String disciplina,
        String professor,
        List<NotaAvaliacao> avaliacoes,
        double media,
        StatusDisciplina situacao) {
}
