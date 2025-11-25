package ejercicio2;

public class MedirMasNotificacion extends Subject implements Sensor {
    private Medidor medidor;

    public MedirMasNotificacion(Medidor medidor) {
        this.medidor = medidor;
    }

    @Override
    public String leerTemperatura() {
        String lectura = medidor.leerTemperatura();
        notifyObserver(lectura);
        return lectura;
    }
}
