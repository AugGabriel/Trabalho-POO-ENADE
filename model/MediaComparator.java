package model;

import java.util.Comparator;

public class MediaComparator implements Comparator<Curso> {
    
    @Override
    public int compare(Curso curso1, Curso curso2) {
        int comparacaoMedia = Double.compare(
            curso2.calcularMedia(), curso1.calcularMedia()
        );

        if (comparacaoMedia != 0) {
            return comparacaoMedia;
        }

        return curso1.compareTo(curso2);
    }
}
