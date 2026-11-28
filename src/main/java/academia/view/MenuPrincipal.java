package academia.view;

import academia.app.Academia;
import academia.model.Aluno;
import academia.model.Instrutor;

public class MenuPrincipal extends Menu {

    public MenuPrincipal(Console console, Academia academia) {
        super("ACADEMIA - MENU PRINCIPAL", console, academia);
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Entrar como aluno", "Entrar como instrutor", "Cadastrar instrutor" };
    }

    @Override
    protected String textoSaida() {
        return "Sair do sistema";
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                entrarComoAluno();
                break;
            case 2:
                entrarComoInstrutor();
                break;
            case 3:
                cadastrarInstrutor();
                break;
        }
    }

    private void entrarComoAluno() {
        String cpf = console.lerTexto("CPF: ");
        String senha = console.lerTexto("Senha: ");
        Aluno aluno = academia.getAlunoService().autenticar(cpf, senha);
        new MenuAreaAluno(console, academia, aluno).abrir();
    }

    private void entrarComoInstrutor() {
        String cref = console.lerTexto("CREF: ");
        String senha = console.lerTexto("Senha: ");
        Instrutor instrutor = academia.getInstrutorService().autenticar(cref, senha);
        new MenuAreaInstrutor(console, academia, instrutor).abrir();
    }

    private void cadastrarInstrutor() {
        String nome = console.lerTexto("Nome: ");
        String cref = console.lerTexto("CREF: ");
        String turno = console.lerTexto("Turno (Manha/Tarde/Noite): ");
        String senha = console.lerTexto("Senha: ");
        Instrutor instrutor = academia.getInstrutorService().cadastrar(nome, cref, turno, senha);
        console.sucesso("Instrutor cadastrado: " + instrutor.consultarDados());
    }
}
