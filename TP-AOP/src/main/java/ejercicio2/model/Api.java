package ejercicio2.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Api {

    private RegistroInscripcion registroInscripcion;
    private RegistroConcurso registroConcursos;
    private ProveedorDeFechas proveedorDeFechas;

    public Api(RegistroInscripcion registroInscripcion, RegistroConcurso registroConcursos, ProveedorDeFechas proveedorDeFechas) {
        this.registroInscripcion = registroInscripcion;
        this.registroConcursos = registroConcursos;
        this.proveedorDeFechas = proveedorDeFechas;
    }

    @Log
    public void guardarInscripcion(String nombre, String apellido, String dni, String email, String telefono, int idConcurso) {
        Optional<Concurso> concurso = registroConcursos.obtenerConcurso(idConcurso);
        if (concurso.isPresent()) {
            registroInscripcion.guardarInscripcion(new Inscripcion(nombre, apellido, dni, email, telefono, concurso.get()));
        } else {
            throw new RuntimeException("No se encontro un concurso con ese id");
        }
    }

    @Log
    public List<ConcursoRecord> obtenerConcursosActivos() {
        List<ConcursoRecord> concursos = new ArrayList<>();
        for (Concurso concurso : registroConcursos.obtenerConcursos()) {
            if (concurso.estaActivo(proveedorDeFechas.obtenerFecha())) {
                concursos.add(new ConcursoRecord(concurso.obtenerId(), concurso.obtenerNombre()));
            }
        }
        return concursos;
    }
}
