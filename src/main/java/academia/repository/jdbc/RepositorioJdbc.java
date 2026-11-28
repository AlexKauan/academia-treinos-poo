package academia.repository.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import academia.exception.BancoDadosException;
import academia.model.Identificavel;
import academia.repository.Repositorio;

public abstract class RepositorioJdbc<T extends Identificavel> implements Repositorio<T> {

    private final String tabela;

    protected RepositorioJdbc(String tabela) {
        this.tabela = tabela;
    }

    protected abstract void inserir(Connection conexao, T entidade) throws SQLException;

    protected abstract void atualizar(Connection conexao, T entidade) throws SQLException;

    protected abstract T montar(Connection conexao, ResultSet linha) throws SQLException;

    @Override
    public T salvar(T entidade) {
        try (Connection conexao = ConexaoBanco.abrir()) {
            conexao.setAutoCommit(false);
            if (entidade.getId() == 0) {
                inserir(conexao, entidade);
            } else {
                atualizar(conexao, entidade);
            }
            conexao.commit();
            return entidade;
        } catch (SQLException e) {
            throw new BancoDadosException("Erro ao salvar em " + tabela + ".", e);
        }
    }

    @Override
    public T buscarPorId(int id) {
        List<T> encontrados = consultar("SELECT * FROM " + tabela + " WHERE id = ?", id);
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    @Override
    public List<T> listarTodos() {
        return consultar("SELECT * FROM " + tabela + " ORDER BY id");
    }

    protected int executarInsercao(PreparedStatement comando) throws SQLException {
        comando.executeUpdate();
        try (ResultSet chaves = comando.getGeneratedKeys()) {
            chaves.next();
            return chaves.getInt(1);
        }
    }

    private List<T> consultar(String sql, Object... parametros) {
        try (Connection conexao = ConexaoBanco.abrir();
                PreparedStatement comando = conexao.prepareStatement(sql)) {
            for (int i = 0; i < parametros.length; i++) {
                comando.setObject(i + 1, parametros[i]);
            }
            List<T> resultado = new ArrayList<>();
            try (ResultSet linhas = comando.executeQuery()) {
                while (linhas.next()) {
                    resultado.add(montar(conexao, linhas));
                }
            }
            return resultado;
        } catch (SQLException e) {
            throw new BancoDadosException("Erro ao consultar " + tabela + ".", e);
        }
    }
}
