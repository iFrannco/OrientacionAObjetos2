package ar.unrn.restaurante;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        Tarjeta tarjeta = new TarjetaVisa();
        Bebida bebida1 = new Bebida("coca-cola", 5000f);
        Bebida bebida2 = new Bebida("fernet", 5000f);
        Comida comida1 = new Comida("pizza", 8000f);

        Map<Bebida, Integer> bebidas = new HashMap<>();
        Map<Comida, Integer> comidas = new HashMap<>();

        bebidas.put(bebida1, 1);
        bebidas.put(bebida2, 1);
        comidas.put(comida1, 1);

        var exportador = new ExportadorArchivo("/home/franco/registro_comidas.txt");
        var proveedorFechas = new ProveedorDeFechasReal();
        Dispositivo dispositivo = new Dispositivo(bebidas, comidas, tarjeta, Propina.BAJO, exportador, proveedorFechas);

        float total = dispositivo.calcularCostoTotal();
    }
}
