package ar.unrn.concurso;

import ar.unrn.restaurante.ProveedorDeFechas;
import ar.unrn.restaurante.ProveedorDeFechasReal;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Registrador registrador = new RegistradorEnArchivo("/home/franco/registro_concurso.txt");
        Notificador notificador = new NotificadorEmail("fcabeza91@gmail.com");
        ProveedorDeFechas proveedorFechas = new ProveedorDeFechasReal();
        var miConcurso = new Concurso(2, "otra rifa", LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 9), registrador, proveedorFechas, notificador);
        var participante = new Participante(2, "matias", "matias@gmail.com");

        miConcurso.inscribirParticipante(participante);
    }
}
