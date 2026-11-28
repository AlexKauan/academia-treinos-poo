package academia.app;

import academia.repository.jdbc.AlunoRepositorioJdbc;
import academia.repository.jdbc.InstrutorRepositorioJdbc;
import academia.repository.jdbc.MatriculaRepositorioJdbc;
import academia.repository.jdbc.PlanoRepositorioJdbc;
import academia.repository.jdbc.TreinoRepositorioJdbc;
import academia.service.AlunoService;
import academia.service.InstrutorService;
import academia.service.MatriculaService;
import academia.service.PlanoService;
import academia.service.TreinoService;

public class Academia {

    private final AlunoService alunoService;
    private final InstrutorService instrutorService;
    private final PlanoService planoService;
    private final MatriculaService matriculaService;
    private final TreinoService treinoService;

    public Academia() {
        alunoService = new AlunoService(new AlunoRepositorioJdbc());
        instrutorService = new InstrutorService(new InstrutorRepositorioJdbc());
        planoService = new PlanoService(new PlanoRepositorioJdbc());
        matriculaService = new MatriculaService(new MatriculaRepositorioJdbc(), alunoService, planoService);
        treinoService = new TreinoService(new TreinoRepositorioJdbc());
    }

    public AlunoService getAlunoService() {
        return alunoService;
    }

    public InstrutorService getInstrutorService() {
        return instrutorService;
    }

    public PlanoService getPlanoService() {
        return planoService;
    }

    public MatriculaService getMatriculaService() {
        return matriculaService;
    }

    public TreinoService getTreinoService() {
        return treinoService;
    }
}
