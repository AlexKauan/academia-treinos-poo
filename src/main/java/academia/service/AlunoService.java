package academia.service;

import java.time.LocalDate;
import java.util.List;

import academia.exception.DadosInvalidosException;
import academia.exception.NaoEncontradoException;
import academia.exception.RegraNegocioException;
import academia.model.Aluno;
import academia.repository.Repositorio;

public class AlunoService {

    private final Repositorio<Aluno> repositorio;

    public AlunoService(Repositorio<Aluno> repositorio) {
        this.repositorio = repositorio;
    }

    public Aluno cadastrar(String nome, String cpf, LocalDate dataNascimento, String telefone, String senha) {
        Aluno aluno = new Aluno();
        aluno.cadastrar(nome, cpf, dataNascimento, telefone, senha);
        if (buscarPorCpf(aluno.getCpf()) != null) {
            throw new RegraNegocioException("Ja existe um aluno com este CPF.");
        }
        return repositorio.salvar(aluno);
    }

    public void atualizarTelefone(int id, String telefone) {
        Aluno aluno = buscar(id);
        aluno.atualizarDados(telefone);
        repositorio.salvar(aluno);
    }

    public Aluno autenticar(String cpf, String senha) {
        String cpfNumeros = cpf.replaceAll("\\D", "");
        for (Aluno aluno : repositorio.listarTodos()) {
            if (aluno.autenticar(cpfNumeros, senha)) {
                return aluno;
            }
        }
        throw new DadosInvalidosException("CPF ou senha invalidos.");
    }

    public Aluno buscar(int id) {
        Aluno aluno = repositorio.buscarPorId(id);
        if (aluno == null) {
            throw new NaoEncontradoException("Aluno nao encontrado.");
        }
        return aluno;
    }

    public List<Aluno> listar() {
        return repositorio.listarTodos();
    }

    private Aluno buscarPorCpf(String cpf) {
        for (Aluno aluno : repositorio.listarTodos()) {
            if (aluno.getCpf().equals(cpf)) {
                return aluno;
            }
        }
        return null;
    }
}
