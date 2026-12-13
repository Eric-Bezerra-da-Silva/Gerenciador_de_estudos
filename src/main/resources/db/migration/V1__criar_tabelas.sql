-- Esquema inicial do Gerenciador de Estudos.
-- Regra de ouro: nunca edite uma migration já aplicada; crie V2, V3...

CREATE TABLE aluno (
    id        BIGSERIAL    PRIMARY KEY,
    nome      VARCHAR(150) NOT NULL,
    matricula VARCHAR(30)  NOT NULL,
    curso     VARCHAR(150) NOT NULL,
    semestre  INTEGER      NOT NULL CHECK (semestre >= 1)
);
-- Matrícula única sem diferenciar maiúsculas (igual ao repositório em memória).
CREATE UNIQUE INDEX uk_aluno_matricula ON aluno (LOWER(matricula));

CREATE TABLE disciplina (
    id        BIGSERIAL    PRIMARY KEY,
    aluno_id  BIGINT       NOT NULL REFERENCES aluno (id) ON DELETE CASCADE,
    nome      VARCHAR(150) NOT NULL,
    professor VARCHAR(150) NOT NULL DEFAULT ''
);
-- Um aluno não pode ter duas disciplinas com o mesmo nome.
CREATE UNIQUE INDEX uk_disciplina_aluno_nome ON disciplina (aluno_id, LOWER(nome));

CREATE TABLE avaliacao (
    id            BIGSERIAL   PRIMARY KEY,
    disciplina_id BIGINT      NOT NULL REFERENCES disciplina (id) ON DELETE CASCADE,
    tipo          VARCHAR(10) NOT NULL CHECK (tipo IN ('AV1', 'AV2', 'AV3')),
    CONSTRAINT uk_avaliacao_disciplina_tipo UNIQUE (disciplina_id, tipo)
);

-- Prova, Trabalho e AtividadeEmSala ficam numa tabela só (herança SINGLE_TABLE);
-- a coluna "tipo" diz qual subclasse é.
-- Notas em DOUBLE PRECISION para casar com o "double" do Java na validação do Hibernate.
CREATE TABLE atividade (
    id           BIGSERIAL        PRIMARY KEY,
    avaliacao_id BIGINT           NOT NULL REFERENCES avaliacao (id) ON DELETE CASCADE,
    tipo         VARCHAR(20)      NOT NULL CHECK (tipo IN ('PROVA', 'TRABALHO', 'ATIVIDADE_EM_SALA')),
    titulo       VARCHAR(100)     NOT NULL,
    nota_maxima  DOUBLE PRECISION NOT NULL,
    nota_obtida  DOUBLE PRECISION NOT NULL DEFAULT 0,
    lancada      BOOLEAN          NOT NULL DEFAULT FALSE,
    CONSTRAINT ck_atividade_nota CHECK (nota_obtida >= 0 AND nota_obtida <= nota_maxima)
);

-- Ao apagar uma disciplina, o histórico de sessões dela também é apagado.
CREATE TABLE sessao_estudo (
    id            BIGSERIAL    PRIMARY KEY,
    aluno_id      BIGINT       NOT NULL REFERENCES aluno (id) ON DELETE CASCADE,
    disciplina_id BIGINT       NOT NULL REFERENCES disciplina (id) ON DELETE CASCADE,
    assunto       VARCHAR(255) NOT NULL,
    inicio        TIMESTAMP    NOT NULL,
    fim           TIMESTAMP,
    CONSTRAINT ck_sessao_periodo CHECK (fim IS NULL OR fim >= inicio)
);
-- O próprio banco garante: no máximo UMA sessão em andamento (fim nulo) por aluno.
CREATE UNIQUE INDEX uk_sessao_ativa_por_aluno ON sessao_estudo (aluno_id) WHERE fim IS NULL;
