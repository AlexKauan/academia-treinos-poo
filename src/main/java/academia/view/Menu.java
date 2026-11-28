package academia.view;

import java.util.List;

import academia.app.Academia;
import academia.exception.AcademiaException;
import academia.model.Exercicio;
import academia.model.Treino;

public abstract class Menu {

    protected final Console console;
    protected final Academia academia;
    private final String titulo;

    protected Menu(String titulo, Console console, Academia academia) {
        this.titulo = titulo;
        this.console = console;
        this.academia = academia;
    }

    protected abstract String[] opcoes();

    protected abstract void executar(int opcao);

    protected String textoSaida() {
        return "Voltar";
    }

    public void abrir() {
        int opcao;
        do {
            exibirOpcoes();
            opcao = console.lerOpcao(0, opcoes().length);
            if (opcao != 0) {
                executarComSeguranca(opcao);
            }
        } while (opcao != 0);
    }

    private void exibirOpcoes() {
        console.titulo(titulo);
        String[] opcoes = opcoes();
        for (int i = 0; i < opcoes.length; i++) {
            console.mensagem((i + 1) + ") " + opcoes[i]);
        }
        console.mensagem("0) " + textoSaida());
    }

    private void executarComSeguranca(int opcao) {
        try {
            executar(opcao);
        } catch (AcademiaException e) {
            console.erro(e.getMessage());
        }
    }

    protected void exibirTreinos(List<Treino> treinos) {
        if (treinos.isEmpty()) {
            console.mensagem("Nenhum treino encontrado.");
            return;
        }
        for (Treino treino : treinos) {
            console.mensagem(treino.toString());
            for (Exercicio exercicio : treino.consultarExercicios()) {
                console.mensagem("   - " + exercicio.consultarExercicio());
            }
        }
    }
}
