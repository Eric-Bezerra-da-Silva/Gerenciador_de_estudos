package br.com.gerenciadorestudos.ui.console;

import br.com.gerenciadorestudos.model.Aluno;

/** Guarda quem está usando o sistema agora (o antigo "alunoAtual" da Main). */
public class ContextoUsuario {

    private Aluno alunoAtual;

    public Aluno getAluno() { return alunoAtual; }
    public void setAluno(Aluno aluno) { this.alunoAtual = aluno; }
    public boolean temAluno() { return alunoAtual != null; }
}
