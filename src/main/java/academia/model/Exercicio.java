package academia.model;

import academia.util.Validador;

public class Exercicio implements Identificavel {

    private int id;
    private int idTreino;
    private String nome;
    private String grupoMuscular;
    private int series;
    private int repeticoes;
    private double cargaSugerida;

    public Exercicio(String nome, String grupoMuscular, int series, int repeticoes, double cargaSugerida) {
        this.nome = Validador.texto(nome, "Nome do exercicio");
        this.grupoMuscular = Validador.texto(grupoMuscular, "Grupo muscular");
        this.series = Validador.positivo(series, "Series");
        this.repeticoes = Validador.positivo(repeticoes, "Repeticoes");
        atualizarCarga(cargaSugerida);
    }

    public void atualizarCarga(double cargaSugerida) {
        this.cargaSugerida = Validador.naoNegativo(cargaSugerida, "Carga sugerida");
    }

    public String consultarExercicio() {
        return "Exercicio #" + id
                + " | " + nome
                + " (" + grupoMuscular + ")"
                + " | " + series + "x" + repeticoes
                + " | Carga: " + cargaSugerida + " kg";
    }

    void setIdTreino(int idTreino) {
        this.idTreino = idTreino;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public int getIdTreino() {
        return idTreino;
    }

    public String getNome() {
        return nome;
    }

    public String getGrupoMuscular() {
        return grupoMuscular;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public double getCargaSugerida() {
        return cargaSugerida;
    }

    @Override
    public String toString() {
        return consultarExercicio();
    }
}
