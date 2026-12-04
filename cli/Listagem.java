package cli;

import exceptions.RegistroPreRequisitoNaoCadastrado;
import exceptions.BuscaSemResultadosException;
import exceptions.RegistroNaoEncontradoException;
import model.Area;
import model.Sistema;

/**
 * Executa os itens do menu de listagem.
 */
class Listagem {

    public static void listarResultadosConceito(Sistema sistema)
        throws RegistroPreRequisitoNaoCadastrado
    {
        if (sistema.getSizeCursos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("curso");
        }

        int conceito;
        
        while (true) {
            conceito = Entrada.lerInteiro("Digite o conceito desejado (1 a 5): ");

            if (conceito >= 1 && conceito <= 5) {
                break;
            }

            System.out.println("O conceito deve ser um número inteiro de 1 a 5");
        }

        System.out.println("Cursos com conceito " + conceito + ":");
        try {
            sistema.listarResultados(conceito);
        }
        catch (BuscaSemResultadosException exc) {
            System.out.println("Nenhum curso com conceito" + conceito + " encontrado.");
        }
        catch (RegistroNaoEncontradoException exc) {
            System.out.println(
                "Não foi possível listar os registros: um curso sem área foi encontrado."
            );
        }
    }

    public static void listarResultadosArea(Sistema sistema) 
        throws RegistroPreRequisitoNaoCadastrado
    {
        if (sistema.getSizeCursos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("curso");
        }

        System.out.println("Áreas cadastradas:");
        sistema.listarAreas();
        Area area = obterAreaCadastrada(sistema);

        System.out.println("Conceitos dos cursos da área " + area.toStringListagem() + ":");
        try {
            sistema.listarResultados(area);
        }
        catch (BuscaSemResultadosException exc) {
            System.out.println("Nenhum curso cadastrado na área " + area.toStringListagem());
        }
    }

    public static void listarAlunosIrregulares(Sistema sistema) 
        throws RegistroPreRequisitoNaoCadastrado
    {
        if (sistema.getSizeAlunos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("aluno");
        }

        System.out.println("Alunos irregulares com o ENADE:");
        sistema.listarAlunosIrregulares();
    }

    // =======================
    // Auxiliares privados
    // =======================

    private static Area obterAreaCadastrada(Sistema sistema) {
        String codigo;

        while (true) {
            codigo = Entrada.lerLinha("Digite o nome da área: ");

            try {
                return sistema.obterAreaPorCodigo(codigo);
            }
            catch (RegistroNaoEncontradoException exc) {
                System.out.println("Área não encontrada.");
            }
        }
    }
}
