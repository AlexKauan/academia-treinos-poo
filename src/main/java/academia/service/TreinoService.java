package academia.service;

import java.util.ArrayList;
import java.util.List;

import academia.exception.NaoEncontradoException;
import academia.exception.RegraNegocioException;
import academia.model.Aluno;
import academia.model.Exercicio;
import academia.model.Instrutor;
import academia.model.Treino;
import academia.repository.Repositorio;

public class TreinoService {

    private final Repositorio<Treino> repositorio;

    public TreinoService(Repositorio<Treino> repositorio) {
        this.repositorio = repositorio;
    }

    public Treino criar(Instrutor instrutor, Aluno aluno, String objetivo, List<Exercicio> exercicios) {
        if (exercicios.isEmpty()) {
            throw new RegraNegocioException("O treino precisa ter pelo menos um exercicio.");
        }
        Treino treino = instrutor.criarTreino(aluno, objetivo);
        for (Exercicio exercicio : exercicios) {
            treino.adicionarExercicio(exercicio);
        }
        return repositorio.salvar(treino);
    }

    public void adicionarExercicio(int idTreino, Exercicio exercicio) {
        Treino treino = buscar(idTreino);
        treino.adicionarExercicio(exercicio);
        repositorio.salvar(treino);
    }

    public void removerExercicio(int idTreino, int idExercicio) {
        Treino treino = buscar(idTreino);
        treino.removerExercicio(buscarExercicio(treino, idExercicio));
        repositorio.salvar(treino);
    }

    public void atualizarCarga(int idTreino, int idExercicio, double novaCarga) {
        Treino treino = buscar(idTreino);
        buscarExercicio(treino, idExercicio).atualizarCarga(novaCarga);
        repositorio.salvar(treino);
    }

    public List<Treino> listarPorAluno(int idAluno) {
        List<Treino> doAluno = new ArrayList<>();
        for (Treino treino : repositorio.listarTodos()) {
            if (treino.getIdAluno() == idAluno) {
                doAluno.add(treino);
            }
        }
        return doAluno;
    }

    public Treino buscar(int id) {
        Treino treino = repositorio.buscarPorId(id);
        if (treino == null) {
            throw new NaoEncontradoException("Treino nao encontrado.");
        }
        return treino;
    }

    private Exercicio buscarExercicio(Treino treino, int idExercicio) {
        for (Exercicio exercicio : treino.consultarExercicios()) {
            if (exercicio.getId() == idExercicio) {
                return exercicio;
            }
        }
        throw new NaoEncontradoException("Exercicio nao encontrado neste treino.");
    }
}
