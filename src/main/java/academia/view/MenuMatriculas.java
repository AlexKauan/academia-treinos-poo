package academia.view;

import academia.app.Academia;
import academia.model.Matricula;

public class MenuMatriculas extends Menu {

    public MenuMatriculas(Console console, Academia academia) {
        super("GERENCIAR MATRICULAS", console, academia);
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Matricular aluno", "Listar matriculas", "Consultar situacao", "Cancelar matricula",
                "Reativar matricula" };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                matricular();
                break;
            case 2:
                listar();
                break;
            case 3:
                consultarSituacao();
                break;
            case 4:
                cancelar();
                break;
            case 5:
                reativar();
                break;
        }
    }

    private void matricular() {
        console.listar(academia.getAlunoService().listar(), "Nenhum aluno cadastrado.");
        int idAluno = console.lerInteiro("ID do aluno: ");
        console.listar(academia.getPlanoService().listar(), "Nenhum plano cadastrado.");
        int idPlano = console.lerInteiro("ID do plano: ");
        Matricula matricula = academia.getMatriculaService().matricular(idAluno, idPlano);
        console.sucesso("Matricula realizada: " + matricula);
    }

    private void listar() {
        console.listar(academia.getMatriculaService().listar(), "Nenhuma matricula cadastrada.");
    }

    private void consultarSituacao() {
        Matricula matricula = academia.getMatriculaService().buscar(console.lerInteiro("ID da matricula: "));
        console.mensagem(matricula.toString());
        console.mensagem(matricula.consultarSituacao() ? "Aluno liberado para treinar." : "Aluno sem acesso.");
    }

    private void cancelar() {
        listar();
        academia.getMatriculaService().cancelar(console.lerInteiro("ID da matricula: "));
        console.sucesso("Matricula cancelada.");
    }

    private void reativar() {
        listar();
        academia.getMatriculaService().reativar(console.lerInteiro("ID da matricula: "));
        console.sucesso("Matricula reativada.");
    }
}
