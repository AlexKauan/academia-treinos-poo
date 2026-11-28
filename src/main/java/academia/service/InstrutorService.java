package academia.service;

import academia.exception.DadosInvalidosException;
import academia.exception.RegraNegocioException;
import academia.model.Instrutor;
import academia.repository.Repositorio;

public class InstrutorService {

    private final Repositorio<Instrutor> repositorio;

    public InstrutorService(Repositorio<Instrutor> repositorio) {
        this.repositorio = repositorio;
    }

    public Instrutor cadastrar(String nome, String cref, String turno, String senha) {
        Instrutor instrutor = new Instrutor();
        instrutor.cadastrar(nome, cref, turno, senha);
        if (buscarPorCref(instrutor.getCref()) != null) {
            throw new RegraNegocioException("Ja existe um instrutor com este CREF.");
        }
        return repositorio.salvar(instrutor);
    }

    public Instrutor autenticar(String cref, String senha) {
        for (Instrutor instrutor : repositorio.listarTodos()) {
            if (instrutor.autenticar(cref.trim(), senha)) {
                return instrutor;
            }
        }
        throw new DadosInvalidosException("CREF ou senha invalidos.");
    }

    private Instrutor buscarPorCref(String cref) {
        for (Instrutor instrutor : repositorio.listarTodos()) {
            if (instrutor.getCref().equalsIgnoreCase(cref)) {
                return instrutor;
            }
        }
        return null;
    }
}
