package academia.view;

import academia.app.Academia;
import academia.model.Plano;

public class MenuPlanos extends Menu {

    public MenuPlanos(Console console, Academia academia) {
        super("GERENCIAR PLANOS", console, academia);
    }

    @Override
    protected String[] opcoes() {
        return new String[] { "Cadastrar plano", "Listar planos", "Atualizar plano" };
    }

    @Override
    protected void executar(int opcao) {
        switch (opcao) {
            case 1:
                cadastrar();
                break;
            case 2:
                console.listar(academia.getPlanoService().listar(), "Nenhum plano cadastrado.");
                break;
            case 3:
                atualizar();
                break;
        }
    }

    private void cadastrar() {
        String nome = console.lerTexto("Nome: ");
        int duracao = console.lerInteiro("Duracao (meses): ");
        double valor = console.lerDecimal("Valor: R$ ");
        Plano plano = academia.getPlanoService().cadastrar(nome, duracao, valor);
        console.sucesso("Plano cadastrado: " + plano);
    }

    private void atualizar() {
        console.listar(academia.getPlanoService().listar(), "Nenhum plano cadastrado.");
        int id = console.lerInteiro("ID do plano: ");
        String nome = console.lerTexto("Novo nome: ");
        int duracao = console.lerInteiro("Nova duracao (meses): ");
        double valor = console.lerDecimal("Novo valor: R$ ");
        academia.getPlanoService().atualizar(id, nome, duracao, valor);
        console.sucesso("Plano atualizado.");
    }
}
