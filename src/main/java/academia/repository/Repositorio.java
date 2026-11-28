package academia.repository;

import java.util.List;

import academia.model.Identificavel;

public interface Repositorio<T extends Identificavel> {

    T salvar(T entidade);

    T buscarPorId(int id);

    List<T> listarTodos();
}
