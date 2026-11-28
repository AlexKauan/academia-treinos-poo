package academia.view;

import academia.app.Academia;
import academia.model.Instrutor;

public class MenuAreaInstrutor extends Menu {

    private final Instrutor instrutor;

    public MenuAreaInstrutor(Console console, Academia academia, Instrutor instrutor) {
        super("AREA DO INSTRUTOR - " + instrutor.getNome(), console, academia);
        this.instrutor = instrutor;
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Meus dados", "Gerenciar alunos", "Gerenciar planos", "Gerenciar matriculas",
                "Gerenciar treinos" };
    }

    @Override
    protected String textoSaida() {
        return "Sair da conta";
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                console.mensagem(instrutor.consultarDados());
                break;
            case 2:
                new MenuAlunos(console, academia).abrir();
                break;
            case 3:
                new MenuPlanos(console, academia).abrir();
                break;
            case 4:
                new MenuMatriculas(console, academia).abrir();
                break;
            case 5:
                new MenuTreinos(console, academia, instrutor).abrir();
                break;
        }
    }
}
