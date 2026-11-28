package academia.app;

import java.time.LocalDate;
import java.util.Arrays;

import academia.model.Aluno;
import academia.model.Exercicio;
import academia.model.Instrutor;
import academia.model.Plano;

public final class DadosIniciais {

    private DadosIniciais() {
    }

    public static void carregar(Academia academia) {
        if (!academia.getPlanoService().listar().isEmpty()) {
            return;
        }

        Instrutor instrutor = academia.getInstrutorService().cadastrar("Carlos Souza", "000001-G/RN", "Manha", "1234");

        Plano mensal = academia.getPlanoService().cadastrar("Mensal", 1, 99.90);
        academia.getPlanoService().cadastrar("Trimestral", 3, 269.90);
        academia.getPlanoService().cadastrar("Anual", 12, 899.90);

        Aluno aluno = academia.getAlunoService().cadastrar(
                "Ana Lima", "11111111111", LocalDate.of(2000, 5, 10), "84999990000", "1234");

        academia.getMatriculaService().matricular(aluno.getId(), mensal.getId());

        academia.getTreinoService().criar(instrutor, aluno, "Hipertrofia", Arrays.asList(
                new Exercicio("Supino reto", "Peito", 4, 10, 30),
                new Exercicio("Agachamento livre", "Pernas", 4, 12, 40),
                new Exercicio("Puxada frontal", "Costas", 3, 12, 35)));
    }
}
