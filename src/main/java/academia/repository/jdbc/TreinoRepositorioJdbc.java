package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import academia.model.Exercicio;
import academia.model.Treino;

public class TreinoRepositorioJdbc extends RepositorioJdbc<Treino> {

    private static final String INSERIR =
            "INSERT INTO treino (id_aluno, id_instrutor, objetivo, data_criacao) VALUES (?, ?, ?, ?)";
    private static final String ATUALIZAR =
            "UPDATE treino SET id_aluno = ?, id_instrutor = ?, objetivo = ?, data_criacao = ? WHERE id = ?";

    private static final String INSERIR_EXERCICIO =
            "INSERT INTO exercicio (id, id_treino, nome, grupo_muscular, series, repeticoes, carga_sugerida)"
                    + " VALUES (?, ?, ?, ?, ?, ?, ?)";
    private static final String APAGAR_EXERCICIOS = "DELETE FROM exercicio WHERE id_treino = ?";
    private static final String BUSCAR_EXERCICIOS = "SELECT * FROM exercicio WHERE id_treino = ? ORDER BY id";

    public TreinoRepositorioJdbc() {
        super("treino");
    }

    @Override
    protected void inserir(Connection conexao, Treino treino) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(INSERIR, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, treino);
            treino.setId(executarInsercao(comando));
        }
        salvarExercicios(conexao, treino);
    }

    @Override
    protected void atualizar(Connection conexao, Treino treino) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(ATUALIZAR)) {
            preencher(comando, treino);
            comando.setInt(5, treino.getId());
            comando.executeUpdate();
        }
        try (PreparedStatement comando = conexao.prepareStatement(APAGAR_EXERCICIOS)) {
            comando.setInt(1, treino.getId());
            comando.executeUpdate();
        }
        salvarExercicios(conexao, treino);
    }

    @Override
    protected Treino montar(Connection conexao, ResultSet linha) throws SQLException {
        Treino treino = new Treino(
                linha.getInt("id"),
                linha.getInt("id_aluno"),
                linha.getInt("id_instrutor"),
                linha.getString("objetivo"),
                LocalDate.parse(linha.getString("data_criacao")));
        carregarExercicios(conexao, treino);
        return treino;
    }

    private void preencher(PreparedStatement comando, Treino treino) throws SQLException {
        comando.setInt(1, treino.getIdAluno());
        comando.setInt(2, treino.getIdInstrutor());
        comando.setString(3, treino.getObjetivo());
        comando.setString(4, treino.getDataCriacao().toString());
    }

    private void salvarExercicios(Connection conexao, Treino treino) throws SQLException {
        for (Exercicio exercicio : treino.consultarExercicios()) {
            try (PreparedStatement comando = conexao.prepareStatement(INSERIR_EXERCICIO, Statement.RETURN_GENERATED_KEYS)) {
                comando.setObject(1, exercicio.getId() == 0 ? null : exercicio.getId());
                comando.setInt(2, treino.getId());
                comando.setString(3, exercicio.getNome());
                comando.setString(4, exercicio.getGrupoMuscular());
                comando.setInt(5, exercicio.getSeries());
                comando.setInt(6, exercicio.getRepeticoes());
                comando.setDouble(7, exercicio.getCargaSugerida());
                exercicio.setId(executarInsercao(comando));
            }
        }
    }

    private void carregarExercicios(Connection conexao, Treino treino) throws SQLException {
        try (PreparedStatement comando = conexao.prepareStatement(BUSCAR_EXERCICIOS)) {
            comando.setInt(1, treino.getId());
            try (ResultSet linhas = comando.executeQuery()) {
                while (linhas.next()) {
                    Exercicio exercicio = new Exercicio(
                            linhas.getString("nome"),
                            linhas.getString("grupo_muscular"),
                            linhas.getInt("series"),
                            linhas.getInt("repeticoes"),
                            linhas.getDouble("carga_sugerida"));
                    exercicio.setId(linhas.getInt("id"));
                    treino.adicionarExercicio(exercicio);
                }
            }
        }
    }
}
