package academia.service;

import java.util.List;

import academia.exception.NaoEncontradoException;
import academia.model.Plano;
import academia.repository.Repositorio;

public class PlanoService {

    private final Repositorio<Plano> repositorio;

    public PlanoService(Repositorio<Plano> repositorio) {
        this.repositorio = repositorio;
    }

    public Plano cadastrar(String nome, int duracaoMeses, double valor) {
        Plano plano = new Plano();
        plano.cadastrarPlano(nome, duracaoMeses, valor);
        return repositorio.salvar(plano);
    }

    public void atualizar(int id, String nome, int duracaoMeses, double valor) {
        Plano plano = buscar(id);
        plano.atualizarPlano(nome, duracaoMeses, valor);
        repositorio.salvar(plano);
    }

    public Plano buscar(int id) {
        Plano plano = repositorio.buscarPorId(id);
        if (plano == null) {
            throw new NaoEncontradoException("Plano nao encontrado.");
        }
        return plano;
    }

    public List<Plano> listar() {
        return repositorio.listarTodos();
    }
}
