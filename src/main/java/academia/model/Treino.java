package academia.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import academia.exception.RegraNegocioException;
import academia.util.Formatador;
import academia.util.Validador;

public class Treino implements Identificavel {

    private int id;
    private int idAluno;
    private int idInstrutor;
    private String objetivo;
    private LocalDate dataCriacao;
    private final List<Exercicio> exercicios = new ArrayList<>();

    public Treino(int idAluno, int idInstrutor, String objetivo) {
        this(0, idAluno, idInstrutor, objetivo, LocalDate.now());
    }

    public Treino(int id, int idAluno, int idInstrutor, String objetivo, LocalDate dataCriacao) {
        this.id = id;
        this.idAluno = idAluno;
        this.idInstrutor = idInstrutor;
        this.objetivo = Validador.texto(objetivo, "Objetivo");
        this.dataCriacao = dataCriacao;
    }

    public void adicionarExercicio(Exercicio exercicio) {
        exercicio.setIdTreino(id);
        exercicios.add(exercicio);
    }

    public boolean removerExercicio(Exercicio exercicio) {
        if (exercicios.size() == 1 && exercicios.contains(exercicio)) {
            throw new RegraNegocioException("O treino precisa ter pelo menos um exercicio.");
        }
        return exercicios.remove(exercicio);
    }

    public List<Exercicio> consultarExercicios() {
        return new ArrayList<>(exercicios);
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
        for (Exercicio exercicio : exercicios) {
            exercicio.setIdTreino(id);
        }
    }

    public int getIdAluno() {
        return idAluno;
    }

    public int getIdInstrutor() {
        return idInstrutor;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    @Override
    public String toString() {
        return "Treino #" + id
                + " | Objetivo: " + objetivo
                + " | Aluno #" + idAluno
                + " | Instrutor #" + idInstrutor
                + " | Criado em " + Formatador.data(dataCriacao);
    }
}
