package ejercicio2;

public class ObservadorConsola implements Observer {
    @Override
    public void update(String temperatura) {
        System.out.println("🌡️ Temperatura: " + temperatura + "°C");
        if (Double.parseDouble(temperatura) < 12) {
            System.out.println("Hace frio, se encenderá la caldera");
        }
        if (Double.parseDouble(temperatura) > 17) {
            System.out.println("Hace calor, se encenderá el aire acondicionado");
        }

    }
}
