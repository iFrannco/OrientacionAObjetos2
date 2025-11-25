package ejercicio2;

public class Main {
    public static void main(String[] args) {
        var weatherChannelService = new WeatherChannelService();
        var medidor = new Medidor(weatherChannelService);
        var medirYNotificar = new MedirMasNotificacion(medidor);
        medirYNotificar.addObserver(new ObservadorArchivo("/home/franco/clima.txt"));
        medirYNotificar.addObserver(new ObservadorConsola());

        medirYNotificar.leerTemperatura();
    }
}