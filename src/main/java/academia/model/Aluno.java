package academia.model;

import java.time.LocalDate;

import academia.util.Formatador;
import academia.util.Validador;

public class Aluno extends Pessoa {

    private String cpf;
    private LocalDate dataNascimento;
    private String telefone;

    public void cadastrar(String nome, String cpf, LocalDate dataNascimento, String telefone, String senha) {
        definirNomeESenha(nome, senha);
        this.cpf = Validador.cpf(cpf);
        this.dataNascimento = Validador.dataPassada(dataNascimento, "Data de nascimento");
        atualizarDados(telefone);
    }

    public void atualizarDados(String telefone) {
        this.telefone = Validador.texto(telefone, "Telefone");
    }

    @Override
    public String consultarDados() {
        return "Aluno #" + getId()
                + " | Nome: " + getNome()
                + " | CPF: " + cpf
                + " | Nascimento: " + Formatador.data(dataNascimento)
                + " | Telefone: " + telefone;
    }

    @Override
    public String getLogin() {
        return cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getTelefone() {
        return telefone;
    }
}
