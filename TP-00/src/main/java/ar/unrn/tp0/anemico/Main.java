package ar.unrn.tp0.anemico;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Esta clase es no anémica porque puede hacer las cosas por su cuenta
        // no tiene getters y setters para que otros realicen una operación
        // sobre sus datos, sino que ella misma realiza esas operaciones
        var fecha = new FechaNoAnemica(); // la fecha se podria pasar por constructor
        System.out.println("Clase no anemica: ");
        fecha.fechaCorta();
        fecha.fechaLarga();

        // En cámbio esta clase si es anémica porque no hace nada por sí sola
        // simplemente retorna los atributos y además expone sus implementaciones
        var otraFecha = new FechaAnemica(); // la fecha se podria pasar por constructor
        System.out.println("\nClase anemica:");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        var fechaFormateada = otraFecha.getFecha().format(formatter);
        fechaFormateada = fechaFormateada.substring(0, 1).toUpperCase() + fechaFormateada.substring(1);


        System.out.println(otraFecha.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println(fechaFormateada);
    }
}