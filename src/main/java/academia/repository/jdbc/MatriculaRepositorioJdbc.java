package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import academia.model.Matricula;

public class MatriculaRepositorioJdbc extends RepositorioJdbc<Matricula> {

    private static final String INSERIR =
            "INSERT INTO matricula (id_aluno, id_plano, data_inicio, data_fim, status_ativa) VALUES (?, ?, ?, ?, ?)";
    private static final String ATUALIZAR =
            "UPDATE matricula SET id_aluno = ?, id_plano = ?, data_inicio = ?, data_fim = ?, status_ativa = ? WHERE id = ?";

    public MatriculaRepositorioJdbc() {
        super("matricula");
    }

    @Override
    protected void inserir(Connection conexao, Matricula matricula) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, matricula);
            matricula.setId(executarInsercao(comando));
        }
    }

    @Override
    protected void atualizar(Connection conexao, Matricula matricula) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(ATUALIZAR)) {
            preencher(comando, matricula);
            comando.setInt(6, matricula.getId());
            comando.executeUpdate();
        }
    }

    @Override
    protected Matricula montar(Connection conexao, ResultSet linha) throws SQLException {
        return new Matricula(
                linha.getInt("id"),
                linha.getInt("id_aluno"),
                linha.getInt("id_plano"),
                LocalDate.parse(linha.getString("data_inicio")),
                LocalDate.parse(linha.getString("data_fim")),
                linha.getBoolean("status_ativa"));
    }

    private void preencher(PreparedStatement comando, Matricula matricula) throws SQLException {
        comando.setInt(1, matricula.getIdAluno());
        comando.setInt(2, matricula.getIdPlano());
        comando.setString(3, matricula.getDataInicio().toString());
        comando.setString(4, matricula.getDataFim().toString());
        comando.setBoolean(5, matricula.isStatusAtiva());
    }
}
