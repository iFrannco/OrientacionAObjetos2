package ar.unrn.concurso;

import java.time.LocalDate;

public interface Registrador {
    void registrar(LocalDate fecha, int idConcurso, int idParticipante);
}
