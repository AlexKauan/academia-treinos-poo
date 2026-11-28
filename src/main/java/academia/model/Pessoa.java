package academia.model;

import academia.util.Validador;

public abstract class Pessoa implements Identificavel {

    private int id;
    private String nome;
    private String senha;

    public abstract String getLogin();

    public abstract String consultarDados();

    public boolean autenticar(String login, String senha) {
        return getLogin().equals(login) && this.senha.equals(senha);
    }

    protected void definirNomeESenha(String nome, String senha) {
        this.nome = Validador.texto(nome, "Nome");
        this.senha = Validador.texto(senha, "Senha");
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

    @Override
    public String toString() {
        return consultarDados();
    }
}
