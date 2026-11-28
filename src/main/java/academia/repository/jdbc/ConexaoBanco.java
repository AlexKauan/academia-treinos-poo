package academia.repository.jdbc;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import academia.exception.BancoDadosException;

public final class ConexaoBanco {

    private static final String PASTA = "data";
    private static final String URL = "jdbc:sqlite:" + PASTA + "/academia.db";

    private static final String[] TABELAS = {
            "CREATE TABLE IF NOT EXISTS aluno ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " nome TEXT NOT NULL,"
                    + " cpf TEXT NOT NULL UNIQUE,"
                    + " data_nascimento TEXT NOT NULL,"
                    + " telefone TEXT NOT NULL,"
                    + " senha TEXT NOT NULL)",

            "CREATE TABLE IF NOT EXISTS instrutor ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " nome TEXT NOT NULL,"
                    + " cref TEXT NOT NULL UNIQUE,"
                    + " turno TEXT NOT NULL,"
                    + " senha TEXT NOT NULL)",

            "CREATE TABLE IF NOT EXISTS plano ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " nome TEXT NOT NULL,"
                    + " duracao_meses INTEGER NOT NULL,"
                    + " valor REAL NOT NULL)",

            "CREATE TABLE IF NOT EXISTS matricula ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " id_aluno INTEGER NOT NULL REFERENCES aluno(id),"
                    + " id_plano INTEGER NOT NULL REFERENCES plano(id),"
                    + " data_inicio TEXT NOT NULL,"
                    + " data_fim TEXT NOT NULL,"
                    + " status_ativa INTEGER NOT NULL)",

            "CREATE TABLE IF NOT EXISTS treino ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " id_aluno INTEGER NOT NULL REFERENCES aluno(id),"
                    + " id_instrutor INTEGER NOT NULL REFERENCES instrutor(id),"
                    + " objetivo TEXT NOT NULL,"
                    + " data_criacao TEXT NOT NULL)",

            "CREATE TABLE IF NOT EXISTS exercicio ("
                    + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + " id_treino INTEGER NOT NULL REFERENCES treino(id) ON DELETE CASCADE,"
                    + " nome TEXT NOT NULL,"
                    + " grupo_muscular TEXT NOT NULL,"
                    + " series INTEGER NOT NULL,"
                    + " repeticoes INTEGER NOT NULL,"
                    + " carga_sugerida REAL NOT NULL)"
    };

    private ConexaoBanco() {
    }

    public static Connection abrir() throws SQLException {
        Connection conexao = DriverManager.getConnection(URL);
        try (Statement comando = conexao.createStatement()) {
            comando.execute("PRAGMA foreign_keys = ON");
        }
        return conexao;
    }

    public static void inicializar() {
        new File(PASTA).mkdirs();
        try (Connection conexao = abrir(); Statement comando = conexao.createStatement()) {
            for (String tabela : TABELAS) {
                comando.execute(tabela);
            }
        } catch (SQLException e) {
            throw new BancoDadosException("Nao foi possivel criar o banco de dados.", e);
        }
    }
}
