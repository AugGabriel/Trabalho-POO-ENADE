package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.lang.Comparable;

public class Curso implements Comparable<Curso> {

    private String codigo, nome;
    private List<Aluno> alunos;

    public Curso(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.alunos = new ArrayList<>();
    }

    public String getCodigo() { return this.codigo; }
    public String getNome() { return this.nome; }

    public List<Aluno> obterAlunos() {
        return Collections.unmodifiableList(this.alunos);
     }

    /**
     * Implementação de toString() conforme PDF de especificação da Atividade 2.
     */
    @Override
    public String toString() {
        return this.nome + " - " + this.codigo;
    }

    /**
     * Implementação de toString() conforme a "Saída correta", especificada na tarefa do AVA do Atividade 2.
     * Usado nas listagens.
     */
    public String toStringListagem() {
        return this.nome + " (" + this.codigo + ")";
    }

    @Override
    public int compareTo(Curso curso) {
        if (this.nome.compareTo(curso.nome) != 0) {
            return this.nome.compareTo(curso.nome);
        }

        return this.codigo.compareTo(curso.codigo);
    }

    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno);
    }

    public double calcularMedia() {
        double soma = 0;
        int quantidade = 0;

        for (Aluno aluno : this.alunos) {
            if (aluno instanceof Concluinte) {
                Concluinte concluinte = (Concluinte) aluno;

                // Concluinte que não realizou a prova conta com nota 0 na média
                if (concluinte.getPresente()) {
                    soma += concluinte.calcularNota();
                }
                quantidade++;
            }
        }

        return (quantidade > 0) ? (soma / quantidade) : 0;
    }

    public int calcularConceito() {
        double media = this.calcularMedia();

        if (media < 2.0) { return 1; }
        if (media < 4.0) { return 2; }
        if (media < 6.0) { return 3; }
        if (media < 8.0) { return 4; }
        return 5;
    }

    public List<Ingressante> ingressantes() {
        List<Ingressante> ingressantes = new ArrayList<>();
        
        for (Aluno aluno : this.alunos) {
            if (aluno instanceof Ingressante) {
                ingressantes.add((Ingressante)aluno);
            }
        }
        
        return ingressantes;
    }
    
    public List<Ingressante> ingressantes(int semestre) {
        List<Ingressante> ingressantes = this.ingressantes();
        List<Ingressante> ingressantesSemestre = new ArrayList<>();

        for (Ingressante ingressante : ingressantes) {
            if (ingressante.getSemestreIngresso() == semestre) {
                ingressantesSemestre.add(ingressante);
            }
        }

        return ingressantesSemestre;
    }
}
