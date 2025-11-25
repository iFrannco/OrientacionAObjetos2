package ejercicio2;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ObservadorArchivo implements Observer {
    private String path;

    public ObservadorArchivo(String path) {
        this.path = path;
    }

    @Override
    public void update(String temperatura) {
        File file = new File(this.path);
        FileWriter fr = null;

        String datos = "🌡️ Temperatura: " + temperatura + "°C" + " - " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        try {
            fr = new FileWriter(file, true);
            fr.write(datos + System.lineSeparator());
            fr.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
