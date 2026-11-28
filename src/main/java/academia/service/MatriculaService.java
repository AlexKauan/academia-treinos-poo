package academia.service;

import java.util.ArrayList;
import java.util.List;

import academia.exception.NaoEncontradoException;
import academia.exception.RegraNegocioException;
import academia.model.Aluno;
import academia.model.Matricula;
import academia.model.Plano;
import academia.repository.Repositorio;

public class MatriculaService {

    private final Repositorio<Matricula> repositorio;
    private final AlunoService alunoService;
    private final PlanoService planoService;

    public MatriculaService(Repositorio<Matricula> repositorio, AlunoService alunoService, PlanoService planoService) {
        this.repositorio = repositorio;
        this.alunoService = alunoService;
        this.planoService = planoService;
    }

    public Matricula matricular(int idAluno, int idPlano) {
        Aluno aluno = alunoService.buscar(idAluno);
        Plano plano = planoService.buscar(idPlano);
        garantirSemMatriculaAtiva(idAluno);
        return repositorio.salvar(new Matricula(aluno, plano));
    }

    public void cancelar(int id) {
        Matricula matricula = buscar(id);
        matricula.cancelar();
        repositorio.salvar(matricula);
    }

    public void reativar(int id) {
        Matricula matricula = buscar(id);
        garantirSemMatriculaAtiva(matricula.getIdAluno());
        matricula.ativar();
        repositorio.salvar(matricula);
    }

    public Matricula buscarAtiva(int idAluno) {
        for (Matricula matricula : listarPorAluno(idAluno)) {
            if (matricula.consultarSituacao()) {
                return matricula;
            }
        }
        return null;
    }

    public List<Matricula> listarPorAluno(int idAluno) {
        List<Matricula> doAluno = new ArrayList<>();
        for (Matricula matricula : repositorio.listarTodos()) {
            if (matricula.getIdAluno() == idAluno) {
                doAluno.add(matricula);
            }
        }
        return doAluno;
    }

    public Matricula buscar(int id) {
        Matricula matricula = repositorio.buscarPorId(id);
        if (matricula == null) {
            throw new NaoEncontradoException("Matricula nao encontrada.");
        }
        return matricula;
    }

    public List<Matricula> listar() {
        return repositorio.listarTodos();
    }

    private void garantirSemMatriculaAtiva(int idAluno) {
        if (buscarAtiva(idAluno) != null) {
            throw new RegraNegocioException("Este aluno ja possui uma matricula ativa.");
        }
    }
}
