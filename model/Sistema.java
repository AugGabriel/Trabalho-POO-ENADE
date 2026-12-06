package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import exceptions.RegistroNaoEncontradoException;
import exceptions.BuscaSemResultadosException;

public class Sistema {

    private List<Area> areas;
    private List<Curso> cursos;
    private List<Aluno> alunos;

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
        return this.obterConcluintesNaoPresentes().size();
    }

    public int getSizeAlunosNaoResponderam() {
        return this.obterAlunosNaoResponderam().size();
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
            List<Aluno> irregulares = new ArrayList<>();

            for (Aluno aluno : curso.obterAlunos()) {
                if (!aluno.regular()) {
                    irregulares.add(aluno);
                }
            }

            irregulares.sort(null);

            for (Aluno aluno : irregulares) {
                System.out.println(
                    aluno.toString() + " - Curso: " + curso.toStringListagem()
                );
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
        for (Aluno aluno : this.obterAlunosNaoResponderam()) {
            System.out.println(aluno.toString());
        }
    }

    public void listarConcluintesNaoPresentes() {
        for (Concluinte aluno : this.obterConcluintesNaoPresentes()) {
            System.out.println(aluno.toString());
        }
    }

    public void listarResultados(int conceito) 
        throws BuscaSemResultadosException, RegistroNaoEncontradoException
    {
        boolean houveCorrespondencia = false;

        List<Curso> cursosListagem = Collections.unmodifiableList(cursos);
        cursosListagem.sort(null);

        for (Curso curso : cursosListagem) {
            if (curso.calcularConceito() == conceito) {
                houveCorrespondencia = true;
                Area area = this.obterAreaPorCurso(curso);
                System.out.println(
                    curso.toStringListagem() + " - Área: " + area.toStringListagem()
                );
            }
        }

        if (!houveCorrespondencia) {
            throw new BuscaSemResultadosException(
                "curso", "conceito", String.valueOf(conceito)
            );
        }
    }

    public void listarResultados(Area area) throws BuscaSemResultadosException {
        if (area.obterCursos().size() == 0) {
            throw new BuscaSemResultadosException("curso", "área", area.toString());
        }

        List<Curso> cursosListagem = Collections.unmodifiableList(area.obterCursos());
        cursosListagem.sort(new MediaComparator());

        for (Curso curso : cursosListagem) {
            System.out.println(
                curso.toStringListagem()
                + " - Média: " + String.format("%.2f", curso.calcularMedia())
                + " - Conceito: " + curso.calcularConceito()
            );
        }
    }

    // =======================
    // Métodos de obtenção
    // =======================

    public List<Area> obterAreas() {
        return Collections.unmodifiableList(this.areas);
    }

    public Area obterAreaPorCurso(Curso curso) throws RegistroNaoEncontradoException {
        for (Area area : this.areas) {
            if (area.obterCursos().contains(curso)) {
                return area;
            }
        }

        throw new RegistroNaoEncontradoException(
            "área", "curso", curso.toString()
        );
    }

    public Area obterAreaPorCodigo(String codigo) throws RegistroNaoEncontradoException {
        for (Area area : this.areas) {
            if (area.getCodigo().equals(codigo)) {
                return area;
            }
        }
        
        throw new RegistroNaoEncontradoException(
            "área", "código", codigo
        );
    }

    public Area obterAreaPorNome(String nome) throws RegistroNaoEncontradoException {
        for (Area area : this.areas) {
            if (area.getNome().equals(nome)) {
                return area;
            }
        }

        throw new RegistroNaoEncontradoException(
            "área", "nome", nome
        );
    }

    public Curso obterCurso(String codigo) throws RegistroNaoEncontradoException {
        for (Curso curso : this.cursos) {
            if (curso.getCodigo().equals(codigo)) {
                return curso;
            }
        }
        
        throw new RegistroNaoEncontradoException(
            "curso", "código", codigo
        );
    }

    public Curso obterCursoPorAluno(Aluno aluno) throws RegistroNaoEncontradoException {
        for (Curso curso : this.cursos) {
            for (Aluno a : curso.obterAlunos()) {
                if (a == aluno) {
                    return curso;
                }
            }
        }

        throw new RegistroNaoEncontradoException(
                "curso", "aluno", aluno.toString()
        );
    }

    public Aluno obterAluno(String matricula) throws RegistroNaoEncontradoException {
        for (Aluno aluno : this.alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        
        throw new RegistroNaoEncontradoException(
            "aluno", "matrícula", matricula
        );
    }

    public Concluinte obterConcluinte(String matricula) throws RegistroNaoEncontradoException {
        for (Aluno aluno : this.alunos) {
            if (aluno instanceof Concluinte && aluno.getMatricula().equals(matricula)) {
                return (Concluinte)aluno;
            }
        }
        
        throw new RegistroNaoEncontradoException(
            "aluno concluinte", "matrícula", matricula
        );
    }

    private List<Aluno> obterAlunosNaoResponderam() {
        List<Aluno> alunosNaoResponderam = new ArrayList<>();

        for (Aluno aluno : this.alunos) {
            if (!aluno.getQuestionarioRespondido()) {
                alunosNaoResponderam.add(aluno);
            }
        }

        return alunosNaoResponderam;
    }

    private List<Concluinte> obterConcluintesNaoPresentes() {
        List<Concluinte> concluintesNaoPresentes = new ArrayList<>();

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
}
