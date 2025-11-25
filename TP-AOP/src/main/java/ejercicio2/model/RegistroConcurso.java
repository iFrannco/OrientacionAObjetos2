package ejercicio2.model;

import java.util.List;
import java.util.Optional;

public interface RegistroConcurso {
    Optional<Concurso> obtenerConcurso(int idConcurso);

    List<Concurso> obtenerConcursos();
}
