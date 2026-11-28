package academia.view;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import academia.util.Formatador;

public class Console {

    private final Scanner scanner;

    public Console(Scanner scanner) {
        this.scanner = scanner;
    }

    public void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }

    public void mensagem(String texto) {
        System.out.println(texto);
    }

    public void sucesso(String texto) {
        System.out.println("[OK] " + texto);
    }

    public void erro(String texto) {
        System.out.println("[ERRO] " + texto);
    }

    public void listar(List<?> itens, String mensagemSeVazio) {
        if (itens.isEmpty()) {
            mensagem(mensagemSeVazio);
            return;
        }
        for (Object item : itens) {
            mensagem(item.toString());
        }
    }

    public String lerTexto(String rotulo) {
        System.out.print(rotulo);
        return scanner.nextLine().trim();
    }

    public int lerInteiro(String rotulo) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(rotulo));
            } catch (NumberFormatException e) {
                erro("Digite um numero inteiro.");
            }
        }
    }

    public double lerDecimal(String rotulo) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(rotulo).replace(',', '.'));
            } catch (NumberFormatException e) {
                erro("Digite um numero valido.");
            }
        }
    }

    public LocalDate lerData(String rotulo) {
        while (true) {
            try {
                return LocalDate.parse(lerTexto(rotulo), Formatador.FORMATO_DATA);
            } catch (DateTimeParseException e) {
                erro("Use o formato dd/mm/aaaa.");
            }
        }
    }

    public int lerOpcao(int minimo, int maximo) {
        while (true) {
            int opcao = lerInteiro("Escolha: ");
            if (opcao >= minimo && opcao <= maximo) {
                return opcao;
            }
            erro("Opcao invalida.");
        }
    }

    public boolean confirmar(String pergunta) {
        return lerTexto(pergunta + " (s/n): ").equalsIgnoreCase("s");
    }
}
