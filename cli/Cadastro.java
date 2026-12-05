package cli;

import dao.SistemaDAO;
import exceptions.PreRequisitoNaoAtendidoException;
import exceptions.RegistroNaoEncontradoException;
import exceptions.RegistroPreRequisitoNaoCadastrado;
import model.*;

import java.io.IOException;

/**
 * Executa os itens do menu de cadastro.
 */
class Cadastro {

    public static void cadastrarArea(Sistema sistema) {
        String nome = Entrada.lerLinha("Digite o nome da área: ");
        String codigo = obterCodigoAreaSemDuplicata(sistema);

        sistema.cadastrarArea(new Area(nome, codigo));
        System.out.println("Área cadastrada com sucesso!");
    }

    public static void cadastrarCurso(Sistema sistema) throws RegistroPreRequisitoNaoCadastrado {
        if (sistema.getSizeAreas() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("área");
        }

        String nome = Entrada.lerLinha("Digite o nome do curso: ");
        String codigo = obterCodigoCursoSemDuplicata(sistema);

        System.out.println("Áreas cadastradas:");
        sistema.listarAreas();
        Area area = obterAreaCadastrada(sistema);

        sistema.cadastrarCurso(new Curso(codigo, nome), area);
        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void cadastrarAluno(Sistema sistema, boolean ehIngressante) 
        throws RegistroPreRequisitoNaoCadastrado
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
        String matricula = obterMatriculaAlunoSemDuplicata(sistema);

        // Especificidades de ingressantes
        if (ehIngressante) {
            semestreIngresso = Entrada.lerInteiro("Digite o semestre de ingresso: ");
        }

        // Escolha do curso
        System.out.println("Cursos cadastrados:");
        sistema.listarCursos();
        Curso curso = obterCursoCadastrado(sistema);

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
    
    public static void cadastrarIngressante(Sistema sistema) 
        throws RegistroPreRequisitoNaoCadastrado
    {
        Cadastro.cadastrarAluno(sistema, true);
    }

    public static void cadastrarConcluinte(Sistema sistema) 
        throws RegistroPreRequisitoNaoCadastrado
    {
        Cadastro.cadastrarAluno(sistema, false);
    }

    public static void cadastrarResposta(Sistema sistema) 
        throws PreRequisitoNaoAtendidoException 
    {
        if (sistema.getSizeAlunosNaoResponderam() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno cadastrado que não respondeu o questionário."
            );
        }

        System.out.println("Alunos cadastrados:");
        sistema.listarAlunosNaoResponderam();

        Aluno aluno = obterAlunoValido(sistema);
        aluno.cadastrarResposta();
        System.out.println("Resposta cadastrada com sucesso!");
    }

    public static void cadastrarResultadoProva(Sistema sistema)
        throws PreRequisitoNaoAtendidoException
    {
        if (sistema.getSizeConcluintesNaoPresentes() == 0) {
            throw new PreRequisitoNaoAtendidoException(
                "Não há nenhum aluno concluinte cadastrado que não esteve presente."
            );
        }

        System.out.println("Concluintes cadastrados:");
        sistema.listarConcluintesNaoPresentes();

        Concluinte concluinte = obterConcluinteValido(sistema);

        double notaFormacaoGeral = Entrada.lerDouble(
            "Digite o valor da nota de formação geral: "
        );
        double notaComponenteEspecifico = Entrada.lerDouble(
            "Digite o valor da nota de conhecimentos específicos: "
        );
        concluinte.cadastrarProva(notaFormacaoGeral, notaComponenteEspecifico);
        System.out.println("Prova cadastrada com sucesso!");
    }

    // ========================
    // Auxiliares privados
    // ========================

    private static Area obterAreaCadastrada(Sistema sistema) {
        String codigo;

        while (true) {
            codigo = Entrada.lerLinha("Digite o código da área do curso: ");

            try {
                return sistema.obterAreaPorCodigo(codigo);
            }
            catch (RegistroNaoEncontradoException exc) {
                System.out.println("Área não encontrada.");
            }
        }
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

    private static Curso obterCursoCadastrado(Sistema sistema) {
        String codigo;

        while (true) {
            codigo = Entrada.lerLinha("Digite o código do curso do aluno: ");

            try {
                return sistema.obterCurso(codigo);
            }
            catch (RegistroNaoEncontradoException exc) {
                System.out.println("Curso não encontrado.");
            }
        }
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

    private static Aluno obterAlunoValido(Sistema sistema) {
        while (true) {
            String matricula = Entrada.lerLinha(
                "Digite a matrícula do aluno que respondeu ao questionário: "
            );

            try {
                Aluno aluno = sistema.obterAluno(matricula);

                if (!aluno.getQuestionarioRespondido()) {
                    return aluno;
                }

                System.out.println("O aluno informado já respondeu o questionário.");
            } 
            catch (RegistroNaoEncontradoException exc) {
                System.out.println("Aluno não encontrado.");
            }
        }
    }

    private static Concluinte obterConcluinteValido(Sistema sistema) {
        while (true) {
            String matricula = Entrada.lerLinha(
                "Digite a matrícula do aluno que realizou a prova: "
            );

            try {
                Concluinte concluinte = sistema.obterConcluinte(matricula);

                if (!concluinte.getPresente()) {
                    return concluinte;
                }

                System.out.println("O concluinte informado já realizou a prova.");
            } 
            catch (RegistroNaoEncontradoException exc) {
                System.out.println("Concluinte não encontrado.");
            }
        }
    }
}
