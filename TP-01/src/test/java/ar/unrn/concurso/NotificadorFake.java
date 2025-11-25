package ar.unrn.concurso;

public class NotificadorFake implements Notificador {
    private String mensaje;

    @Override
    public void notificar(String receptor) {
        this.mensaje = "Se ha inscripto correctamente al concurso a: " + receptor;
    }

    public String obtenerMensaje() {
        return this.mensaje;
    }
}
