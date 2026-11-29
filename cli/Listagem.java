/**
 * Executa os itens do menu de listagem.
 */
class Listagem {

    public static void listarResultadosConceito(Sistema sistema) {
        if (sistema.getSizeCursos() == 0) {
            System.out.println("Ainda não há nenhum curso cadastrado.");
            return;
        }

        int conceito;
        conceito = Entrada.lerInteiro("Digite o conceito desejado (1 a 5): ");

        if (conceito < 1 || conceito > 5) {
            System.out.println("Valor inválido.");
            return;
        }

        System.out.println("Cursos com conceito " + conceito + ":");
        sistema.listarResultados(conceito);
    }

    public static void listarResultadosArea(Sistema sistema) {
        if (sistema.getSizeCursos() == 0) {
            System.out.println("Ainda não há nenhum curso cadastrado.");
            return;
        }

        System.out.println("Áreas cadastradas:");
        sistema.listarAreas();

        String nome = Entrada.lerLinha("Digite o nome da área: ");
        Area area = sistema.obterAreaPorNome(nome);

        if (area == null) {
            System.out.println("Área não encontrada.");
            return;
        }

        System.out.println("Conceitos dos cursos da área " + area.toStringListagem() + ":");
        sistema.listarResultados(area);
    }

    public static void listarAlunosIrregulares(Sistema sistema) {
        if (sistema.getSizeAlunos() == 0) {
            System.out.println("Ainda não há nenhum aluno cadastrado.");
            return;
        }

        System.out.println("Alunos irregulares com o ENADE:");
        sistema.listarAlunosIrregulares();
    }
}
