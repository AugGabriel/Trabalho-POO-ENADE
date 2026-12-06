package cli;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

import exceptions.EntradaInvalidaException;
import exceptions.PreRequisitoNaoAtendidoException;
import exceptions.RegistroDuplicadoException;
import exceptions.RegistroEstadoInvalidoException;
import exceptions.RegistroNaoEncontradoException;
import exceptions.RegistroPreRequisitoNaoCadastrado;
import model.Sistema;

/**
 * Classe com as rotinas de entrada e saída do projeto.
 * Funciona como um invólucro para um objeto do tipo Scanner e faz a interação com o usuário nos menus.
 * 
 * @author Hilario Seibel Junior, Gabriel Augusto Pereira e João Vitor Calmon
 */
public class Entrada {

    private static Scanner leitor;

    /**
     * Se houver um arquivo disabled.txt na pasta em que o projeto está sendo executado,
     * define que o Scanner vai ler deste arquivo e não do teclado.
     * Se o arquivo não existir, define que o Scanner vai ler da entrada padrão (teclado)
     */
    public static void abrirEntrada() {
        try {
            // Se houver um arquivo disabled.txt, o Scanner vai ler dele.
            leitor = new Scanner(new FileInputStream("input.txt")).useLocale(Locale.US);

        } catch (FileNotFoundException exc) {
            // Caso contrário, vai ler do teclado.
            // Locale.US para que o Java sempre leia double com "pontos" ao invés de "vírgulas"
            leitor = new Scanner(System.in).useLocale(Locale.US);
        }
    }

    /**
     * Fecha o Scanner antes de sair do programa.
     */
    public static void fecharEntrada() {
        leitor.close();
    }

    /**
     * Faz a leitura de uma linha inteira
     * @param mensagem: Mensagem que será exibida ao usuário
     * @return Uma String contendo a linha que foi lida
     */
    public static String lerLinha(String mensagem) {
        System.out.print(mensagem);
        return leitor.nextLine();
    }

    /**
     * Faz a leitura de um número inteiro
     * @param mensagem: Mensagem que será exibida ao usuário
     * @return O número digitado pelo usuário convertido para int
     */
    public static int lerInteiro(String mensagem) throws NumberFormatException {
        String linha = Entrada.lerLinha(mensagem);
        return Integer.parseInt(linha);
    }

    /**
     * Faz a leitura de um double
     * @param mensagem: Mensagem que será exibida ao usuário
     * @return O número digitado pelo usuário convertido para double
     */
    public static double lerDouble(String mensagem) throws NumberFormatException {
        String linha = Entrada.lerLinha(mensagem);
        return Double.parseDouble(linha);
    }

    /**
     * Imprime o menu principal, lê a opção escolhida pelo usuário e retorna a opção selecionada.
     * @return Inteiro contendo a opção escolhida pelo usuário
     */
    public static int menu() throws NumberFormatException {
        String mensagem = "\n" +
            "Escolha uma opção:\n" +
            "1) Cadastro\n" +
            "2) Relatórios\n" +
            "0) Sair\n";

        int operacao = Entrada.lerInteiro(mensagem);
        System.out.println();

        return operacao;
    }

    public static void menuCadastro(Sistema sistema) throws NumberFormatException {
        String mensagem = "" +
            "Escolha uma opção:\n" +
            "1) Cadastrar Área\n" +
            "2) Cadastrar Curso\n" +
            "3) Cadastrar Aluno Ingressante\n" +
            "4) Cadastrar Aluno Concluinte\n" +
            "5) Cadastrar Resposta de Questionário\n" +
            "6) Cadastrar Resultado de Prova\n" +
            "0) Voltar\n";

        int operacao = Entrada.lerInteiro(mensagem);
        System.out.println();

        try {
            switch(operacao) {
                case 1 -> Cadastro.cadastrarArea(sistema);
                case 2 -> Cadastro.cadastrarCurso(sistema);
                case 3 -> Cadastro.cadastrarIngressante(sistema);
                case 4 -> Cadastro.cadastrarConcluinte(sistema);
                case 5 -> Cadastro.cadastrarResposta(sistema);
                case 6 -> Cadastro.cadastrarResultadoProva(sistema);
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        }
        catch (
            RegistroPreRequisitoNaoCadastrado
            | PreRequisitoNaoAtendidoException
            | RegistroDuplicadoException
            | RegistroNaoEncontradoException
            | RegistroEstadoInvalidoException
            | EntradaInvalidaException
            exc
        ) {
            System.out.println(exc.getMessage());
        }
        catch (NumberFormatException exc) {
            System.out.println("Entrada inválida.");
        }
        catch (IOException exc) {
            System.out.println("Erro ao acessar o arquivo de dados.\n" + exc.getMessage());
        }

        System.out.println();
    }

    public static void menuRelatorios(Sistema sistema) throws NumberFormatException {
        String mensagem = "" +
            "1) Listar Resultados por Conceito\n" +
            "2) Listar Resultados por Área\n" +
            "3) Listar Alunos Irregulares\n" +
            "0) Voltar\n";

        int operacao = Entrada.lerInteiro(mensagem);
        System.out.println();

        try {
            switch (operacao) {
                case 1 -> Listagem.listarResultadosConceito(sistema);
                case 2 -> Listagem.listarResultadosArea(sistema);
                case 3 -> Listagem.listarAlunosIrregulares(sistema);
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        }
        catch (
            RegistroPreRequisitoNaoCadastrado
            | RegistroNaoEncontradoException
            | EntradaInvalidaException
            exc
        ) {
            System.out.println(exc.getMessage());
        }
        catch (NumberFormatException exc) {
            System.out.println("Entrada inválida.");
        }
    }
}
