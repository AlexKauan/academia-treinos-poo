package academia.model;

import academia.util.Validador;

public class Instrutor extends Pessoa {

    private String cref;
    private String turno;

    public void cadastrar(String nome, String cref, String turno, String senha) {
        definirNomeESenha(nome, senha);
        this.cref = Validador.texto(cref, "CREF");
        this.turno = Validador.texto(turno, "Turno");
    }

    public Treino criarTreino(Aluno aluno, String objetivo) {
        return new Treino(aluno.getId(), getId(), objetivo);
    }

    @Override
    public String consultarDados() {
        return "Instrutor #" + getId()
                + " | Nome: " + getNome()
                + " | CREF: " + cref
                + " | Turno: " + turno;
    }

    @Override
    public String getLogin() {
        return cref;
    }

    public String getCref() {
        return cref;
    }

    public String getTurno() {
        return turno;
    }
}
