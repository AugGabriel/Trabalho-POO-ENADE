/**
 * Executa os itens do menu de cadastro.
 */
class Cadastro {

    public static void cadastrarArea(Sistema sistema) {
        String nome = Entrada.lerLinha("Digite o nome da área: ");
        String codigo = Entrada.lerLinha("Digite o código da área: ");

        if (sistema.obterAreaPorCodigo(codigo) != null) {
            System.out.println("Uma área com esse código já foi cadastrada.");
            return;
        }

        sistema.cadastrarArea(new Area(nome, codigo));
        System.out.println("Área cadastrada com sucesso!");
    }

    public static void cadastrarCurso(Sistema sistema) {
        if (sistema.getSizeAreas() == 0) {
            System.out.println("Cadastre uma área primeiro.");
            return;
        }

        String nome = Entrada.lerLinha("Digite o nome do curso: ");
        String codigo = Entrada.lerLinha("Digite o código do curso: ");

        if (sistema.obterCurso(codigo) != null) {
            System.out.println("Um curso com esse código já foi cadastrado.");
            return;
        }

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

    private static void cadastrarAluno(Sistema sistema, boolean ingressante) {
        // Validação de pré-requisitos
        if (sistema.getSizeCursos() == 0) {
            System.out.println("Cadastre um curso primeiro.");
            return;
        }

        // Declaração de variáveis
        int semestreIngresso = -1;
        Aluno aluno;

        String tipo = ingressante ? "ingressante" : "concluinte";

        // Entrada de dados
        String nome = Entrada.lerLinha("Digite o nome do " + tipo + ": ");
        String matricula = Entrada.lerLinha("Digite a matrícula do " + tipo + ": ");

        // Validação da entrada
        if (sistema.obterAluno(matricula) != null) {
            System.out.println("Um aluno com essa matrícula já foi cadastrado.");
            return;
        }

        // Especificidades de ingressantes
        if (ingressante) {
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
        if (ingressante) {
            aluno = new Ingressante(nome, matricula, semestreIngresso);
        }
        else {
            aluno = new Concluinte(nome, matricula);
        }
        
        sistema.cadastrarAluno(aluno, curso);
        System.out.println("Aluno " + tipo + " cadastrado com sucesso!");
    }
    
    public static void cadastrarIngressante(Sistema sistema) {
        Cadastro.cadastrarAluno(sistema, true);
    }

    public static void cadastrarConcluinte(Sistema sistema) {
        Cadastro.cadastrarAluno(sistema, false);
    }

    public static void cadastrarResposta(Sistema sistema) {
        if (sistema.getSizeAlunosNaoResponderam() == 0) {
            System.out.println(
                "Não há nenhum aluno cadastrado que não respondeu o questionário."
            );
            return;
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
            System.out.println("O aluno informado já respondeu o questionário.");
            return;
        }

        aluno.cadastrarResposta();
        System.out.println("Resposta cadastrada com sucesso!");
    }

    public static void cadastrarResultadoProva(Sistema sistema) {
        if (sistema.getSizeConcluintesNaoPresentes() == 0) {
            System.out.println(
                "Não há nenhum aluno concluinte cadastrado que não esteve presente."
            );
            return;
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
            System.out.println("O concluinte informado já realizou a prova.");
            return;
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
}
