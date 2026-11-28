package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import academia.model.Plano;

public class PlanoRepositorioJdbc extends RepositorioJdbc<Plano> {

    private static final String INSERIR =
            "INSERT INTO plano (nome, duracao_meses, valor) VALUES (?, ?, ?)";
    private static final String ATUALIZAR =
            "UPDATE plano SET nome = ?, duracao_meses = ?, valor = ? WHERE id = ?";

    public PlanoRepositorioJdbc() {
        super("plano");
    }

    @Override
    protected void inserir(Connection conexao, Plano plano) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, plano);
            plano.setId(executarInsercao(comando));
        }
    }

    @Override
    protected void atualizar(Connection conexao, Plano plano) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(ATUALIZAR)) {
            preencher(comando, plano);
            comando.setInt(4, plano.getId());
            comando.executeUpdate();
        }
    }

    @Override
    protected Plano montar(Connection conexao, ResultSet linha) throws SQLException {
        Plano plano = new Plano();
        plano.cadastrarPlano(
                linha.getString("nome"),
                linha.getInt("duracao_meses"),
                linha.getDouble("valor"));
        plano.setId(linha.getInt("id"));
        return plano;
    }

    private void preencher(PreparedStatement comando, Plano plano) throws SQLException {
        comando.setString(1, plano.getNome());
        comando.setInt(2, plano.getDuracaoMeses());
        comando.setDouble(3, plano.getValor());
    }
}
