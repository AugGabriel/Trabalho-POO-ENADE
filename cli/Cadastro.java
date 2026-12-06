package cli;

import dao.AlunoDAO;
import dao.AreaDAO;
import dao.CursoDAO;
import exceptions.EntradaInvalidaException;
import exceptions.PreRequisitoNaoAtendidoException;
import exceptions.RegistroNaoEncontradoException;
import exceptions.RegistroPreRequisitoNaoCadastrado;
import exceptions.RegistroDuplicadoException;
import exceptions.RegistroEstadoInvalidoException;
import model.*;

import java.io.IOException;

/**
 * Executa os itens do menu de cadastro.
 */
class Cadastro {

    public static void cadastrarArea(Sistema sistema)
            throws RegistroDuplicadoException, IOException {
        String nome = Entrada.lerLinha("Digite o nome da área: ");
        String codigo = Entrada.lerLinha("Digite o código da área: ");

        try {
            sistema.obterAreaPorCodigo(codigo);

            throw new RegistroDuplicadoException("área", "código");
        }
        catch (RegistroNaoEncontradoException exc) {}

        Area novaArea = new Area(nome, codigo);
        AreaDAO.salvar(novaArea);
        sistema.cadastrarArea(novaArea);

        System.out.println("Área cadastrada com sucesso!");
    }

    public static void cadastrarCurso(Sistema sistema) throws
            RegistroPreRequisitoNaoCadastrado,
            RegistroDuplicadoException,
            RegistroNaoEncontradoException, IOException {
        // Validação de pré-requisitos
        if (sistema.getSizeAreas() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("área");
        }

        // Entrada das informações básicas
        String nome = Entrada.lerLinha("Digite o nome do curso: ");
        String codigo = Entrada.lerLinha("Digite o código do curso: ");

        // Garante que o código é único
        try {
            sistema.obterCurso(codigo);

            throw new RegistroDuplicadoException("curso", "código");
        }
        catch (RegistroNaoEncontradoException exc) {}

        // Entrada da área
        System.out.println("Áreas cadastradas:");
        sistema.listarAreas();

        Area area = sistema.obterAreaPorCodigo(
            Entrada.lerLinha("Digite o código da área do curso: ")
        );

        // Cadastro efetivo do curso
        Curso novoCurso = new Curso(codigo, nome);
        CursoDAO.salvar(novoCurso, area);
        sistema.cadastrarCurso(novoCurso, area);

        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void cadastrarAluno(Sistema sistema, boolean ehIngressante) throws
            RegistroPreRequisitoNaoCadastrado,
            RegistroNaoEncontradoException,
            RegistroDuplicadoException,
            NumberFormatException, IOException {
        // Validação de pré-requisitos
        if (sistema.getSizeCursos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("curso");
        }

        // Declaração de variáveis
        int semestreIngresso = -1;
        Aluno aluno;

        String tipo = ehIngressante ?  Ingressante.TIPO_STRING : Concluinte.TIPO_STRING;
        tipo = tipo.toLowerCase();

        // Entrada de dados
        String nome = Entrada.lerLinha("Digite o nome do " + tipo + ": ");
        String matricula = Entrada.lerLinha("Digite a matrícula do aluno: ");

        try {
            sistema.obterAluno(matricula);

            throw new RegistroDuplicadoException("aluno", "matrícula");
        }
        catch (RegistroNaoEncontradoException exc) {}

        // Especificidades de ingressantes
        if (ehIngressante) {
            semestreIngresso = Entrada.lerInteiro("Digite o semestre de ingresso: ");
        }

        // Escolha do curso
        System.out.println("Cursos cadastrados:");
        sistema.listarCursos();

        Curso curso = sistema.obterCurso(
            Entrada.lerLinha("Digite o código do curso do aluno: ")
        );

        // Cadastro dos alunos
        if (ehIngressante) {
            aluno = new Ingressante(nome, matricula, semestreIngresso);
        }
        else {
            aluno = new Concluinte(nome, matricula);
        }

        AlunoDAO.salvar(aluno, curso);
        sistema.cadastrarAluno(aluno, curso);

        System.out.println("Aluno " + tipo + " cadastrado com sucesso!");
    }

    public static void cadastrarIngressante(Sistema sistema) throws
            RegistroPreRequisitoNaoCadastrado,
            RegistroNaoEncontradoException,
            RegistroDuplicadoException,
            NumberFormatException, IOException {
        Cadastro.cadastrarAluno(sistema, true);
    }

    public static void cadastrarConcluinte(Sistema sistema) throws
        RegistroPreRequisitoNaoCadastrado,
        RegistroNaoEncontradoException,
        RegistroDuplicadoException,
        NumberFormatException,
        IOException
    {
        Cadastro.cadastrarAluno(sistema, false);
    }

    public static void cadastrarResposta(Sistema sistema) throws
            PreRequisitoNaoAtendidoException,
            RegistroNaoEncontradoException,
            RegistroEstadoInvalidoException, IOException {
        if (sistema.getSizeAlunosNaoResponderam() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno cadastrado que não respondeu o questionário."
            );
        }

        System.out.println("Alunos cadastrados:");
        sistema.listarAlunosNaoResponderam();

        Aluno aluno = sistema.obterAluno(
            Entrada.lerLinha(
                "Digite a matrícula do aluno que respondeu ao questionário: "
            )
        );
        if (aluno.getQuestionarioRespondido()) {
            throw new RegistroEstadoInvalidoException (
                "O aluno informado já respondeu o questionário."
            );
        }

        aluno.cadastrarResposta();
        AlunoDAO.atualizar(aluno, sistema.obterCursoPorAluno(aluno));

        System.out.println("Resposta cadastrada com sucesso!");
    }

    public static void cadastrarResultadoProva(Sistema sistema) throws
        PreRequisitoNaoAtendidoException,
        RegistroEstadoInvalidoException,
        RegistroNaoEncontradoException,
        EntradaInvalidaException,
        NumberFormatException,
        IOException
    {
        // Verificação dos pré-requisitos
        if (sistema.getSizeConcluintesNaoPresentes() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno concluinte cadastrado que não esteve presente."
            );
        }

        // Obtenção do concluinte
        System.out.println("Concluintes cadastrados:");
        sistema.listarConcluintesNaoPresentes();

        String matricula = Entrada.lerLinha(
            "Digite a matrícula do aluno que realizou a prova: "
        );
        Concluinte concluinte = sistema.obterConcluinte(matricula);

        if (concluinte.getPresente()) {
            throw new RegistroEstadoInvalidoException(
                "O concluinte informado já realizou a prova."
            );
        }

        // Entrada das informações básicas
        String mensagemErro = "A nota deve estar entre 0 e 10.";

        double notaFormacaoGeral = Entrada.lerDouble(
            "Digite o valor da nota de formação geral: "
        );
        if (notaFormacaoGeral > 10 || notaFormacaoGeral < 0) {
            throw new EntradaInvalidaException(mensagemErro);
        }

        double notaComponenteEspecifico = Entrada.lerDouble(
            "Digite o valor da nota de conhecimentos específicos: "
        );
        if (notaComponenteEspecifico > 10 || notaComponenteEspecifico < 0) {
            throw new EntradaInvalidaException(mensagemErro);
        }

        // Cadastro efetivo
        concluinte.cadastrarProva(notaFormacaoGeral, notaComponenteEspecifico);
        AlunoDAO.atualizar(concluinte, sistema.obterCursoPorAluno(concluinte));

        // Saída de resultado
        System.out.println("Prova cadastrada com sucesso!");
    }
}
