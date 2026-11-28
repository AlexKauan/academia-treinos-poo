package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import academia.model.Aluno;

public class AlunoRepositorioJdbc extends RepositorioJdbc<Aluno> {

    private static final String INSERIR =
            "INSERT INTO aluno (nome, cpf, data_nascimento, telefone, senha) VALUES (?, ?, ?, ?, ?)";
    private static final String ATUALIZAR =
            "UPDATE aluno SET nome = ?, cpf = ?, data_nascimento = ?, telefone = ?, senha = ? WHERE id = ?";

    public AlunoRepositorioJdbc() {
        super("aluno");
    }

    @Override
    protected void inserir(Connection conexao, Aluno aluno) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, aluno);
            aluno.setId(executarInsercao(comando));
        }
    }

    @Override
    protected void atualizar(Connection conexao, Aluno aluno) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(ATUALIZAR)) {
            preencher(comando, aluno);
            comando.setInt(6, aluno.getId());
            comando.executeUpdate();
        }
    }

    @Override
    protected Aluno montar(Connection conexao, ResultSet linha) throws SQLException {
        Aluno aluno = new Aluno();
        aluno.cadastrar(
                linha.getString("nome"),
                linha.getString("cpf"),
                LocalDate.parse(linha.getString("data_nascimento")),
                linha.getString("telefone"),
                linha.getString("senha"));
        aluno.setId(linha.getInt("id"));
        return aluno;
    }

    private void preencher(PreparedStatement comando, Aluno aluno) throws SQLException {
        comando.setString(1, aluno.getNome());
        comando.setString(2, aluno.getCpf());
        comando.setString(3, aluno.getDataNascimento().toString());
        comando.setString(4, aluno.getTelefone());
        comando.setString(5, aluno.getSenha());
    }
}
