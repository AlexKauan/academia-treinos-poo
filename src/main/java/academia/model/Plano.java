package academia.model;

import academia.util.Formatador;
import academia.util.Validador;

public class Plano implements Identificavel {

    private int id;
    private String nome;
    private int duracaoMeses;
    private double valor;

    public void cadastrarPlano(String nome, int duracaoMeses, double valor) {
        definirDados(nome, duracaoMeses, valor);
    }

    public void atualizarPlano(String nome, int duracaoMeses, double valor) {
        definirDados(nome, duracaoMeses, valor);
    }

    private void definirDados(String nome, int duracaoMeses, double valor) {
        this.nome = Validador.texto(nome, "Nome do plano");
        this.duracaoMeses = Validador.positivo(duracaoMeses, "Duracao");
        this.valor = Validador.positivo(valor, "Valor");
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public int getDuracaoMeses() {
        return duracaoMeses;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Plano #" + id
                + " | " + nome
                + " | " + duracaoMeses + " mes(es)"
                + " | " + Formatador.moeda(valor);
    }
}
