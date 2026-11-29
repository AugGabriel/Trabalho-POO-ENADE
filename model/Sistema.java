import java.util.ArrayList;

public class Sistema {

    private ArrayList<Area> areas;
    private ArrayList<Curso> cursos;
    private ArrayList<Aluno> alunos;

    public Sistema() {
        this.areas = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }

    // =========================================
    // Métodos de leitura de variáveis internas
    // =========================================

    public int getSizeAreas() { return this.areas.size(); }
    
    public int getSizeConcluintesNaoPresentes() {
        return this.getConcluintesNaoPresentes().size();
    }

    public int getSizeAlunosNaoResponderam() {
        return this.getAlunosNaoResponderam().size();
    }

    public int getSizeAlunos() { return this.alunos.size(); }

    public int getSizeCursos() { return this.cursos.size(); }

    // =======================
    // Métodos de cadastro
    // =======================

    public void cadastrarArea(Area area) { this.areas.add(area); }

    public void cadastrarCurso(Curso curso, Area area) {
        this.cursos.add(curso);
        area.adicionarCurso(curso);
    }

    public void cadastrarAluno(Aluno aluno, Curso curso) {
        this.alunos.add(aluno);
        curso.adicionarAluno(aluno);
    }

    // =======================
    // Métodos de listagem
    // =======================

    public void listarAreas() {
        for (Area area : this.areas) {
            System.out.println(area.toStringListagem());
        }
    }

    public void listarCursos() {
        for (Curso curso : this.cursos) {
            System.out.println(curso.toStringListagem());
        }
    }

    public void listarAlunosIrregulares() {
        for (Curso curso : this.cursos) {
            for (Aluno aluno : curso.getAlunos()) {
                if (!aluno.regular()) {
                    System.out.println(aluno.toString() + " - Curso: " + curso.toStringListagem());
                }
            }
        }
    }

    public void listarAlunosNaoResponderam(boolean apenasConcluintes) {
        for (Aluno aluno : this.alunos) {
            if (
                aluno.getQuestionarioRespondido()
                && (!apenasConcluintes || aluno instanceof Concluinte)
            ) {
                System.out.println(aluno.toString());
            }
        }
    }

    public void listarAlunosNaoResponderam() {
        for (Aluno aluno : this.getAlunosNaoResponderam()) {
            System.out.println(aluno.toString());
        }
    }

    public void listarConcluintesNaoPresentes() {
        for (Concluinte aluno : this.getConcluintesNaoPresentes()) {
            System.out.println(aluno.toString());
        }
    }

    public void listarResultados(int conceito) {
        boolean houveCorrespondencia = false;

        for (Curso curso : this.cursos) {
            if (curso.calcularConceito() == conceito) {
                houveCorrespondencia = true;
                Area area = this.getAreaPorCurso(curso);
                System.out.println(curso.toStringListagem() + " - Área: " + area.toStringListagem());
            }
        }

        if (!houveCorrespondencia) {
            System.out.println("Nenhum curso com conceito " + conceito + " foi encontrado.");
        }
    }

    public void listarResultados(Area area) {
        if (area.getCursos().size() == 0) {
            System.out.println("Nenhum curso na área " + area.getCodigo() + " foi encontrado.");
            return;
        }

        for (Curso curso : area.getCursos()) {
            System.out.println(curso.toStringListagem() + ": " + curso.calcularConceito());
        }
    }

    // =======================
    // Métodos de obtenção
    // =======================

    public Area getAreaPorCurso(Curso curso) {
        for (Area area : this.areas) {
            if (area.getCursos().contains(curso)) {
                return area;
            }
        }

        return null;
    }

    public Area getAreaPorCodigo(String codigo) {
        for (Area area : this.areas) {
            if (area.getCodigo().equals(codigo)) {
                return area;
            }
        }
        
        return null;
    }

    public Area getAreaPorNome(String nome) {
        for (Area area : this.areas) {
            if (area.getNome().equals(nome)) {
                return area;
            }
        }

        return null;
    }

    public Curso getCurso(String codigo) {
        for (Curso curso : this.cursos) {
            if (curso.getCodigo().equals(codigo)) {
                return curso;
            }
        }
        
        return null;
    }

    public Aluno getAluno(String matricula) {
        for (Aluno aluno : this.alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        
        return null;
    }

    private ArrayList<Aluno> getAlunosNaoResponderam() {
        ArrayList<Aluno> alunosNaoResponderam = new ArrayList<>();

        for (Aluno aluno : this.alunos) {
            if (!aluno.getQuestionarioRespondido()) {
                alunosNaoResponderam.add(aluno);
            }
        }

        return alunosNaoResponderam;
    }

    private ArrayList<Concluinte> getConcluintesNaoPresentes() {
        ArrayList<Concluinte> concluintesNaoPresentes = new ArrayList<>();

        for (Aluno aluno : this.alunos) {
            if (aluno instanceof Concluinte) {
                Concluinte concluinte = (Concluinte)aluno;

                if (!concluinte.getPresente()) {
                    concluintesNaoPresentes.add(concluinte);
                }
            }
        }

        return concluintesNaoPresentes;
    }

    public Concluinte getConcluinte(String matricula) {
        for (Aluno aluno : this.alunos) {
            if (aluno instanceof Concluinte && aluno.getMatricula().equals(matricula)) {
                return (Concluinte)aluno;
            }
        }
        
        return null;
    }
}
