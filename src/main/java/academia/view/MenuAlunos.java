package academia.view;

import java.time.LocalDate;

import academia.app.Academia;
import academia.model.Aluno;
import academia.model.Matricula;

public class MenuAlunos extends Menu {

    public MenuAlunos(Console console, Academia academia) {
        super("GERENCIAR ALUNOS", console, academia);
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Cadastrar aluno", "Listar alunos", "Consultar aluno", "Atualizar telefone" };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                cadastrar();
                break;
            case 2:
                console.listar(academia.getAlunoService().listar(), "Nenhum aluno cadastrado.");
                break;
            case 3:
                consultar();
                break;
            case 4:
                atualizarTelefone();
                break;
        }
    }

    private void cadastrar() {
        String nome = console.lerTexto("Nome: ");
        String cpf = console.lerTexto("CPF: ");
        LocalDate dataNascimento = console.lerData("Data de nascimento (dd/mm/aaaa): ");
        String telefone = console.lerTexto("Telefone: ");
        String senha = console.lerTexto("Senha: ");
        Aluno aluno = academia.getAlunoService().cadastrar(nome, cpf, dataNascimento, telefone, senha);
        console.sucesso("Aluno cadastrado: " + aluno.consultarDados());
    }

    private void consultar() {
        Aluno aluno = academia.getAlunoService().buscar(console.lerInteiro("ID do aluno: "));
        Matricula ativa = academia.getMatriculaService().buscarAtiva(aluno.getId());
        console.mensagem(aluno.consultarDados());
        console.mensagem(ativa == null ? "Sem matricula ativa." : ativa.toString());
    }

    private void atualizarTelefone() {
        int id = console.lerInteiro("ID do aluno: ");
        String telefone = console.lerTexto("Novo telefone: ");
        academia.getAlunoService().atualizarTelefone(id, telefone);
        console.sucesso("Telefone atualizado.");
    }
}
