import cli.Entrada;
import model.Sistema;

public class Main {

    public static void main(String[] args) {
        Entrada.abrirEntrada();
        Sistema sistema = new Sistema();

        while (true) {
            int operacao = Entrada.menu();

            if (operacao == 0) {
                break;
            }

            switch(operacao) {
                case 1 -> Entrada.menuCadastro(sistema);
                case 2 -> Entrada.menuRelatorios(sistema);
                default -> System.out.println("Opção inválida.");
            }
        }

        Entrada.fecharEntrada();
    }
}
