package academia.app;

import java.util.Scanner;

import academia.repository.jdbc.ConexaoBanco;
import academia.view.Console;
import academia.view.MenuPrincipal;

public class Main {

    public static void main(String[] args) {
        ConexaoBanco.inicializar();
        Academia academia = new Academia();
        DadosIniciais.carregar(academia);

        Console console = new Console(new Scanner(System.in));
        new MenuPrincipal(console, academia).abrir();

        console.mensagem("Ate logo!");
    }
}
