# Gerenciador de Estudos

Projeto Java (17+) em camadas. O antigo `Main` de ~500 linhas foi dividido
para que banco, framework e UX possam ser conectados sem mexer nas regras de negócio.

## Estrutura

```
src/main/java/br/com/gerenciadorestudos/
├── Main.java                  Raiz de composição: cria e conecta tudo
├── model/                     Domínio: entidades e regras puras (sem I/O)
│   ├── Aluno, Disciplina, Avaliacao, SessaoEstudo
│   ├── Atividade (abstract) ← Prova, Trabalho, AtividadeEmSala
│   └── Calculavel, TipoAvaliacao, StatusDisciplina
├── exception/                 GerenciadorException e derivadas
├── repository/                CONTRATOS de persistência (interfaces)
│   └── memoria/               Implementações em memória (atuais)
├── service/                   Casos de uso / regras de aplicação
│   └── dto/                   BoletimDisciplina, NotaAvaliacao (records)
└── ui/console/                Interface de texto (única que usa Scanner/System.out)
    ├── ConsoleIO, Formatador, ContextoUsuario, MenuPrincipal
    └── AlunoTela, DisciplinaTela, AvaliacaoTela, BoletimTela, SessaoEstudoTela
```

## Regra de dependência (sempre de cima para baixo)

```
ui  →  service  →  repository (interface)  →  model
                        ↑
                repository/memoria (implementa)
```

- `model` não conhece ninguém. Não imprime, não lê, não persiste.
- `service` orquestra: valida, chama o modelo, manda salvar.
- `repository` é interface; quem decide memória/banco é o `Main`.
- `ui` só mostra e pergunta. Nenhuma regra de negócio mora aqui.

## Como rodar

IntelliJ: abrir o `pom.xml` como projeto e rodar `Main`.
Terminal:

```
javac -d out $(find src -name '*.java')
java -cp out br.com.gerenciadorestudos.Main
```

## Roteiro para conectar o resto

**Banco de dados** (nenhum service/UI muda):
1. Criar `AlunoRepositoryJdbc` / `SessaoEstudoRepositoryJdbc` (ou JPA) implementando as interfaces.
2. Trocar as duas linhas `new ...Memoria()` no `Main`.
   Tabelas sugeridas: `aluno`, `disciplina` (FK aluno), `avaliacao` (FK disciplina, tipo),
   `atividade` (FK avaliacao, tipo, nota_obtida, lancada), `sessao_estudo`.
   Os `id` (Long) já existem em Aluno, Disciplina e SessaoEstudo.

**Framework (ex.: Spring Boot)**:
- `repository/*` vira `@Repository` / Spring Data; `service/*` vira `@Service`;
  o `Main` desaparece (o Spring faz a injeção, que hoje é manual por construtor).
- Os `service` passam a receber `id` em vez de objetos `Aluno`.

**UX nova (web/API/desktop)**:
- Criar `ui/web` (controllers REST) ao lado de `ui/console`, reutilizando os mesmos services
  e os DTOs (`BoletimDisciplina`). O console pode continuar existindo.

## Mudanças de comportamento em relação à versão original

| Item | Antes | Agora |
|---|---|---|
| Entrada de dados | `nextInt()` quebrava com letras e deixava `\n` no buffer | Leitura por linha; reprompt em entrada inválida |
| Notas decimais | Dependia do locale (`6,5` podia falhar) | Aceita `6,5` e `6.5` |
| Situação da disciplina | Gravada ao consultar o boletim; sem notas = REPROVADO | Calculada na hora; `EM_ANDAMENTO` até todas as notas serem lançadas |
| Nota 0 vs. não lançada | Indistinguíveis | `Atividade.isLancada()` |
| Disciplina duplicada | Permitida (faltava `equals`) | Bloqueada por nome (sem diferenciar maiúsculas) |
| Validações de Aluno | Nenhuma | Nome, matrícula e curso não vazios; semestre ≥ 1; matrícula única |
| Duração da sessão | `LocalTime` (errava ao virar a meia-noite); `System.out` dentro do domínio | `LocalDateTime`; domínio só devolve `Duration` |
| Média | `soma / 3` fixo | `soma / nº de avaliações`; `MEDIA_APROVACAO` como constante |
| Mensagem sem aluno | Duas variações | Uma só: "Cadastre um aluno primeiro!" |

## Lacunas de CRUD identificadas (ainda não implementadas)

- Aluno: não há excluir nem trocar entre alunos (o repositório já suporta vários).
- Disciplina: não há editar (nome/professor).
- Sessões: o histórico e o tempo total já existem no service, mas não têm tela.

## Banco de dados (PostgreSQL)

```
cp .env.example .env        # opcional: os valores padrão já funcionam
docker compose up -d        # sobe o Postgres em localhost:5432
```

O esquema fica em `src/main/resources/db/migration` e é aplicado pelo Flyway ao iniciar
a aplicação Spring. Nunca edite uma migration já aplicada: crie `V2__...sql`, `V3__...sql`.
Senhas ficam em variáveis de ambiente / `.env`, nunca no git.
