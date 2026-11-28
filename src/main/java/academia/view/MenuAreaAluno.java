package academia.view;

import academia.app.Academia;
import academia.model.Aluno;

public class MenuAreaAluno extends Menu {

    private final Aluno aluno;

    public MenuAreaAluno(Console console, Academia academia, Aluno aluno) {
        super("AREA DO ALUNO - " + aluno.getNome(), console, academia);
        this.aluno = aluno;
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Meus dados", "Atualizar telefone", "Minhas matriculas", "Meus treinos" };
    }

    @Override
    protected String textoSaida() {
        return "Sair da conta";
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                console.mensagem(aluno.consultarDados());
                break;
            case 2:
                atualizarTelefone();
                break;
            case 3:
                console.listar(academia.getMatriculaService().listarPorAluno(aluno.getId()),
                        "Voce nao possui matriculas.");
                break;
            case 4:
                exibirTreinos(academia.getTreinoService().listarPorAluno(aluno.getId()));
                break;
        }
    }

    private void atualizarTelefone() {
        String telefone = console.lerTexto("Novo telefone: ");
        academia.getAlunoService().atualizarTelefone(aluno.getId(), telefone);
        console.sucesso("Telefone atualizado.");
    }
}
