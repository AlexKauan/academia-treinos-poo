package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import academia.model.Instrutor;

public class InstrutorRepositorioJdbc extends RepositorioJdbc<Instrutor> {

    private static final String INSERIR =
            "INSERT INTO instrutor (nome, cref, turno, senha) VALUES (?, ?, ?, ?)";
    private static final String ATUALIZAR =
            "UPDATE instrutor SET nome = ?, cref = ?, turno = ?, senha = ? WHERE id = ?";

    public InstrutorRepositorioJdbc() {
        super("instrutor");
    }

    @Override
    protected void inserir(Connection conexao, Instrutor instrutor) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, instrutor);
            instrutor.setId(executarInsercao(comando));
        }
    }

    @Override
    protected void atualizar(Connection conexao, Instrutor instrutor) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(ATUALIZAR)) {
            preencher(comando, instrutor);
            comando.setInt(5, instrutor.getId());
            comando.executeUpdate();
        }
    }

    @Override
    protected Instrutor montar(Connection conexao, ResultSet linha) throws SQLException {
        Instrutor instrutor = new Instrutor();
        instrutor.cadastrar(
                linha.getString("nome"),
                linha.getString("cref"),
                linha.getString("turno"),
                linha.getString("senha"));
        instrutor.setId(linha.getInt("id"));
        return instrutor;
    }

    private void preencher(PreparedStatement comando, Instrutor instrutor) throws SQLException {
        comando.setString(1, instrutor.getNome());
        comando.setString(2, instrutor.getCref());
        comando.setString(3, instrutor.getTurno());
        comando.setString(4, instrutor.getSenha());
    }
}
