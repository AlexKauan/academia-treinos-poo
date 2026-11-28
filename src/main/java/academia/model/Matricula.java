package academia.model;

import java.time.LocalDate;

import academia.exception.RegraNegocioException;
import academia.util.Formatador;

public class Matricula implements Identificavel {

    private int id;
    private int idAluno;
    private int idPlano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private boolean statusAtiva;

    public Matricula(Aluno aluno, Plano plano) {
        this.idAluno = aluno.getId();
        this.idPlano = plano.getId();
        this.dataInicio = LocalDate.now();
        this.dataFim = dataInicio.plusMonths(plano.getDuracaoMeses());
        ativar();
    }

    public Matricula(int id, int idAluno, int idPlano, LocalDate dataInicio, LocalDate dataFim, boolean statusAtiva) {
        this.id = id;
        this.idAluno = idAluno;
        this.idPlano = idPlano;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.statusAtiva = statusAtiva;
    }

    public void ativar() {
        if (statusAtiva) {
            throw new RegraNegocioException("A matricula ja esta ativa.");
        }
        if (estaVencida()) {
            throw new RegraNegocioException("A matricula venceu em " + Formatador.data(dataFim) + ".");
        }
        statusAtiva = true;
    }

    public void cancelar() {
        if (!statusAtiva) {
            throw new RegraNegocioException("A matricula ja esta cancelada.");
        }
        statusAtiva = false;
    }

    public boolean consultarSituacao() {
        return statusAtiva && !estaVencida();
    }

    private boolean estaVencida() {
        return LocalDate.now().isAfter(dataFim);
    }

    private String descreverSituacao() {
        if (consultarSituacao()) {
            return "ATIVA";
        }
        return statusAtiva ? "VENCIDA" : "CANCELADA";
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public int getIdPlano() {
        return idPlano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public boolean isStatusAtiva() {
        return statusAtiva;
    }

    @Override
    public String toString() {
        return "Matricula #" + id
                + " | Aluno #" + idAluno
                + " | Plano #" + idPlano
                + " | " + Formatador.data(dataInicio) + " ate " + Formatador.data(dataFim)
                + " | " + descreverSituacao();
    }
}
