package academia.view;

import java.util.ArrayList;
import java.util.List;

import academia.app.Academia;
import academia.model.Aluno;
import academia.model.Exercicio;
import academia.model.Instrutor;
import academia.model.Treino;

public class MenuTreinos extends Menu {

    private final Instrutor instrutor;

    public MenuTreinos(Console console, Academia academia, Instrutor instrutor) {
        super("GERENCIAR TREINOS", console, academia);
        this.instrutor = instrutor;
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Criar treino", "Listar treinos de um aluno", "Adicionar exercicio",
                "Remover exercicio", "Atualizar carga de exercicio" };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                criar();
                break;
            case 2:
                listarDoAluno();
                break;
            case 3:
                adicionarExercicio();
                break;
            case 4:
                removerExercicio();
                break;
            case 5:
                atualizarCarga();
                break;
        }
    }

    private void criar() {
        console.listar(academia.getAlunoService().listar(), "Nenhum aluno cadastrado.");
        Aluno aluno = academia.getAlunoService().buscar(console.lerInteiro("ID do aluno: "));
        String objetivo = console.lerTexto("Objetivo do treino: ");

        List<Exercicio> exercicios = new ArrayList<>();
        do {
            console.mensagem("-- Exercicio " + (exercicios.size() + 1) + " --");
            exercicios.add(lerExercicio());
        } while (console.confirmar("Adicionar outro exercicio?"));

        Treino treino = academia.getTreinoService().criar(instrutor, aluno, objetivo, exercicios);
        console.sucesso("Treino criado: " + treino);
    }

    private void listarDoAluno() {
        int idAluno = console.lerInteiro("ID do aluno: ");
        exibirTreinos(academia.getTreinoService().listarPorAluno(idAluno));
    }

    private void adicionarExercicio() {
        Treino treino = academia.getTreinoService().buscar(console.lerInteiro("ID do treino: "));
        console.mensagem(treino.toString());
        academia.getTreinoService().adicionarExercicio(treino.getId(), lerExercicio());
        console.sucesso("Exercicio adicionado.");
    }

    private void removerExercicio() {
        int idTreino = console.lerInteiro("ID do treino: ");
        int idExercicio = console.lerInteiro("ID do exercicio: ");
        academia.getTreinoService().removerExercicio(idTreino, idExercicio);
        console.sucesso("Exercicio removido.");
    }

    private void atualizarCarga() {
        int idTreino = console.lerInteiro("ID do treino: ");
        int idExercicio = console.lerInteiro("ID do exercicio: ");
        double carga = console.lerDecimal("Nova carga (kg): ");
        academia.getTreinoService().atualizarCarga(idTreino, idExercicio, carga);
        console.sucesso("Carga atualizada.");
    }

    private Exercicio lerExercicio() {
        String nome = console.lerTexto("Nome: ");
        String grupoMuscular = console.lerTexto("Grupo muscular: ");
        int series = console.lerInteiro("Series: ");
        int repeticoes = console.lerInteiro("Repeticoes: ");
        double carga = console.lerDecimal("Carga sugerida (kg): ");
        return new Exercicio(nome, grupoMuscular, series, repeticoes, carga);
    }
}
