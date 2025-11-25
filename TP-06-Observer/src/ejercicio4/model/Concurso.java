package ejercicio4.model;

public class Concurso extends Subject {
    private RegistroParticipante registroParticipante;

    public Concurso(RegistroParticipante registroParticipante) {
        this.registroParticipante = registroParticipante;
    }

    public void registrarParticipante(String nombre, String telefono, String region, String email) {
        Participante participante = new Participante(nombre, telefono, region, email);
        this.registroParticipante.registrarParticipante(participante);

        // ejercicio 4 de observer
        notify(participante);
    }
}
