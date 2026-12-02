import exceptions.PreRequisitoNaoAtendidoException;
import exceptions.RegistroEstadoInvalidoException;
import exceptions.RegistroNaoEncontradoException;
import exceptions.RegistroPreRequisitoNaoCadastrado;

/**
 * Executa os itens do menu de cadastro.
 */
class Cadastro {

    public static void cadastrarArea(Sistema sistema) throws RegistroNaoEncontradoException {
        String nome = Entrada.lerLinha("Digite o nome da área: ");
        String codigo = obterCodigoAreaSemDuplicata();

        sistema.cadastrarArea(new Area(nome, codigo));
        System.out.println("Área cadastrada com sucesso!");
    }

    public static void cadastrarCurso(Sistema sistema) throws 
        RegistroPreRequisitoNaoCadastrado,
        RegistroNaoEncontradoException
    {
        if (sistema.getSizeAreas() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("área");
        }

        String nome = Entrada.lerLinha("Digite o nome do curso: ");
        String codigo = obterCodigoCursoSemDuplicata();

        System.out.println("Áreas cadastradas:");
        sistema.listarAreas();
        String codigoArea = Entrada.lerLinha("Digite o código da área do curso: ");
        Area area = sistema.obterAreaPorCodigo(codigoArea);

        if (area == null) {
            System.out.println("Não foi possível encontrar a área.");
            return;
        }

        sistema.cadastrarCurso(new Curso(codigo, nome), area);
        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void cadastrarAluno(Sistema sistema, boolean ehIngressante) throws 
        RegistroPreRequisitoNaoCadastrado, RegistroNaoEncontradoException
    {
        // Validação de pré-requisitos
        if (sistema.getSizeCursos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("curso");
        }

        // Declaração de variáveis
        int semestreIngresso = -1;
        Aluno aluno;

        String tipo = ehIngressante ? "ehIngressante" : "concluinte";

        // Entrada de dados
        String nome = Entrada.lerLinha("Digite o nome do " + tipo + ": ");
        String matricula = obterMatriculaAlunoSemDuplicata();

        // Especificidades de ingressantes
        if (ehIngressante) {
            semestreIngresso = Entrada.lerInteiro("Digite o semestre de ingresso: ");
        }

        // Escolha do curso
        System.out.println("Cursos cadastrados:");
        sistema.listarCursos();
        String codigoCurso = Entrada.lerLinha("Digite o código do curso do aluno: ");
        Curso curso = sistema.obterCurso(codigoCurso);
        
        if (curso == null) {
            System.out.println("Não foi possível encontrar o curso.");
            return;
        }

        // Cadastro dos alunos
        if (ehIngressante) {
            aluno = new Ingressante(nome, matricula, semestreIngresso);
        }
        else {
            aluno = new Concluinte(nome, matricula);
        }
        
        sistema.cadastrarAluno(aluno, curso);
        System.out.println("Aluno " + tipo + " cadastrado com sucesso!");
    }
    
    public static void cadastrarIngressante(Sistema sistema) throws
        RegistroPreRequisitoNaoCadastrado, RegistroNaoEncontradoException
    {
        Cadastro.cadastrarAluno(sistema, true);
    }

    public static void cadastrarConcluinte(Sistema sistema) throws
        RegistroPreRequisitoNaoCadastrado, RegistroNaoEncontradoException
    {
        Cadastro.cadastrarAluno(sistema, false);
    }

    public static void cadastrarResposta(Sistema sistema) throws 
        PreRequisitoNaoAtendidoException,
        RegistroEstadoInvalidoException,
        RegistroNaoEncontradoException
    {
        if (sistema.getSizeAlunosNaoResponderam() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno cadastrado que não respondeu o questionário."
            );
        }

        System.out.println("Alunos cadastrados:");
        sistema.listarAlunosNaoResponderam();

        String matricula = Entrada.lerLinha(
            "Digite a matrícula do aluno que respondeu ao questionário: "
        );
        Aluno aluno = sistema.obterAluno(matricula);

        if (aluno == null) {
            System.out.println("Não foi possível encontrar o aluno.");
            return;
        }
        if (aluno.getQuestionarioRespondido()) {
            throw new RegistroEstadoInvalidoException(
                "O aluno informado já respondeu o questionário."
            );
        }

        aluno.cadastrarResposta();
        System.out.println("Resposta cadastrada com sucesso!");
    }

    public static void cadastrarResultadoProva(Sistema sistema) throws
        PreRequisitoNaoAtendidoException,
        RegistroEstadoInvalidoException,
        RegistroNaoEncontradoException
    {
        if (sistema.getSizeConcluintesNaoPresentes() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno concluinte cadastrado que não esteve presente."
            );
        }

        System.out.println("Concluintes cadastrados:");
        sistema.listarConcluintesNaoPresentes();

        String matricula = Entrada.lerLinha("Digite a matrícula do aluno que realizou a prova: ");
        Concluinte concluinte = sistema.obterConcluinte(matricula);

        if (concluinte == null) {
            System.out.println("Não foi possível encontrar o concluinte.");
            return;
        }
        if (concluinte.getPresente()) {
            throw new RegistroEstadoInvalidoException(
                "O concluinte informado já realizou a prova."
            );
        }

        double notaFormacaoGeral = Entrada.lerDouble(
            "Digite o valor da nota de formação geral: "
        );
        double notaComponenteEspecifico = Entrada.lerDouble(
            "Digite o valor da nota de conhecimentos específicos: "
        );
        concluinte.cadastrarProva(notaFormacaoGeral, notaComponenteEspecifico);
        System.out.println("Prova cadastrada com sucesso!");
    }

    private static String obterCodigoAreaSemDuplicata(Sistema sistema) {
        String codigo;

        while (true) {
            codigo = Entrada.lerLinha("Digite o código da área: ");
            try {
                sistema.obterAreaPorCodigo(codigo);
            }
            catch (RegistroNaoEncontradoException exc) {
                break;
            }

            System.out.println("Já existe uma área com esse código.");
        }

        return codigo;
    }

    private static String obterCodigoCursoSemDuplicata(Sistema sistema) {
        String codigo;

        while (true) {
            codigo = Entrada.lerLinha("Digite o código do curso: ");
            try {
                sistema.obterCurso(codigo);
            }
            catch (RegistroNaoEncontradoException exc) {
                break;
            }

            System.out.println("Já existe um curso com esse código.");
        }

        return codigo;
    }

    private static String obterMatriculaAlunoSemDuplicata(Sistema sistema) {
        String matricula;

        while (true) {
            matricula = Entrada.lerLinha("Digite a matrícula do aluno: ");
            try {
                sistema.obterAluno(matricula);
            }
            catch (RegistroNaoEncontradoException exc) {
                break;
            }

            System.out.println("Já existe um aluno com essa matrícula.");
        }

        return matricula;
    }
}
