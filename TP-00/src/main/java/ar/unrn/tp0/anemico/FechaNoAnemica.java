package ar.unrn.tp0.anemico;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FechaNoAnemica {
    private LocalDate fecha;

    public FechaNoAnemica() {
        this.fecha = LocalDate.now();
    }

    public void fechaCorta() {
        System.out.println(this.fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    public void fechaLarga() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        String fechaFormateada = fecha.format(formatter);
        fechaFormateada = fechaFormateada.substring(0, 1).toUpperCase() + fechaFormateada.substring(1);

        System.out.println(fechaFormateada);
    }
}
