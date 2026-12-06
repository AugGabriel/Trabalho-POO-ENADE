import cli.Entrada;
import model.Sistema;

public class Main {

    public static void main(String[] args) {
        Entrada.abrirEntrada();

        Sistema sistema = new Sistema();
        int operacao;

        do {
            try {
                operacao = Entrada.menu();

                switch(operacao) {
                    case 1 -> Entrada.menuCadastro(sistema);
                    case 2 -> Entrada.menuRelatorios(sistema);
                    case 0 -> {}
                    default -> System.out.println("Opção inválida.");
                }
            }
            catch (NumberFormatException exc) {
                System.out.println("Entrada inválida.");
                operacao = -1;
            }
        } while (operacao != 0);

        Entrada.fecharEntrada();
    }
}
