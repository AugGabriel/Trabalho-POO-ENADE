import cli.Entrada;
import dao.ArquivoHelper;
import exceptions.RegistroNaoEncontradoException;
import model.Sistema;

import javax.management.InvalidAttributeValueException;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        Entrada.abrirEntrada();

        Sistema sistema = new Sistema();
        try {
            ArquivoHelper.lerArquivo(sistema);
        } catch (IOException | RegistroNaoEncontradoException | IllegalArgumentException exc) {
            System.out.println("Erro ao carregar dados do arquivo: " + exc.getMessage());
            Entrada.fecharEntrada();
            return;
        }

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
