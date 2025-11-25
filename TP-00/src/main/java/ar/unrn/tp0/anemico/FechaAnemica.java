package ar.unrn.tp0.anemico;

import java.time.LocalDate;

public class FechaAnemica {
    private LocalDate fecha;

    public FechaAnemica() {
        this.fecha = LocalDate.now();
    }

    public LocalDate getFecha() {
        return this.fecha;
    }

    public void setFecha(LocalDate nuevaFecha) {
        this.fecha = nuevaFecha;
    }
}
