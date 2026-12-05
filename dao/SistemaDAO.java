package dao;

import model.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SistemaDAO {
    public static void salvar(Sistema sistema) throws IOException {

        try (BufferedWriter arq = new BufferedWriter(new FileWriter("dados.txt"))) {

            for (Area ar : sistema.obterAreas()) {
                arq.write(
                "AREA;" +
                    ar.getCodigo() + ";" +
                    ar.getNome()
                );
                arq.newLine();

                for (Curso c : ar.obterCursos()) {
                    arq.write(
                    "CURSO;" +
                        c.getCodigo() + ";" +
                        c.getNome() + ";" +
                        ar.getCodigo()
                    );
                    arq.newLine();

                    for (Aluno al : c.obterAlunos()) {
                        arq.write(
                        al.getTipo() + ";" +
                            al.getMatricula() + ";" +
                            c.getCodigo() + ";" +
                            al.getNome() + ";" +
                            al.getQuestionarioRespondido() + ";"
                        );
                        if (al instanceof Ingressante) {
                            arq.write(Integer.toString( ((Ingressante) al).getSemestreIngresso() ));
                        }
                        else if (al instanceof Concluinte) {
                            arq.write(
                            ((Concluinte) al).getPresente() + ";" +
                                ((Concluinte) al).getNotaFormacaoGeral() + ";" +
                                ((Concluinte) al).getNotaComponenteEspecifico()
                            );
                        }
                        arq.newLine();
                    }

                }

            }

        }

    }
}
