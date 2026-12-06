package cli;

import exceptions.RegistroPreRequisitoNaoCadastrado;
import exceptions.BuscaSemResultadosException;
import exceptions.EntradaInvalidaException;
import exceptions.RegistroNaoEncontradoException;
import model.Area;
import model.Sistema;

/**
 * Executa os itens do menu de listagem.
 */
class Listagem {

    public static void listarResultadosConceito(Sistema sistema) throws
        RegistroPreRequisitoNaoCadastrado,
        RegistroNaoEncontradoException,
        NumberFormatException,
        EntradaInvalidaException 
    {
        if (sistema.getSizeCursos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("curso");
        }

        int conceito = Entrada.lerInteiro("Digite o conceito desejado (1 a 5): ");

        if (conceito < 1 || conceito > 5) {
            throw new EntradaInvalidaException("O conceito deve ser um número inteiro de 1 a 5");
        }

        System.out.println("Cursos com conceito " + conceito + ":");
        try {
            sistema.listarResultados(conceito);
        }
        catch (BuscaSemResultadosException exc) {
            System.out.println("Nenhum curso com conceito " + conceito + " foi encontrado.");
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

        String nome = Entrada.lerLinha("Digite o nome da área: ");
        String msgErroSemResultados = "Nenhum curso na área " + nome + " foi encontrado.";

        Area area;
        try {
            area = sistema.obterAreaPorNome(nome);
        }
        catch (RegistroNaoEncontradoException exc) {
            System.out.println(msgErroSemResultados);
            return;
        }

        System.out.println("Conceitos dos cursos da área " + area.toStringListagem() + ":");
        try {
            sistema.listarResultados(area);
        }
        catch (BuscaSemResultadosException exc) {
            System.out.println(msgErroSemResultados);
        }
    }

    public static void listarAlunosIrregulares(Sistema sistema)
        throws RegistroPreRequisitoNaoCadastrado, RegistroNaoEncontradoException
    {
        if (sistema.getSizeAlunos() == 0) {
            throw new RegistroPreRequisitoNaoCadastrado("aluno");
        }

        System.out.println("Alunos irregulares com o ENADE:");
        sistema.listarAlunosIrregulares();
    }
}
