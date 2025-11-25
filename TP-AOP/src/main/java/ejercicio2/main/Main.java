package ejercicio2.main;


import ejercicio2.model.Api;
import ejercicio2.model.ProveedorDeFechas;
import ejercicio2.model.ProveedorDeFechasReal;
import ejercicio2.persistencia.RegistroConcursoArchivo;
import ejercicio2.persistencia.RegistroInscripcionArchivo;
import ejercicio2.ui.PrimeraVentana;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main().start();
                } catch (Exception e) {
// log exception...
                    System.out.println(e);
                }
            }
        });
    }

    private void start() {
        RegistroInscripcionArchivo registroInscripcionArchivo = new RegistroInscripcionArchivo("/home/franco/inscriptos.txt");
        RegistroConcursoArchivo registroConcursoArchivo = new RegistroConcursoArchivo("/home/franco/concursos.txt");
        ProveedorDeFechas proveedorDeFechas = new ProveedorDeFechasReal();
        Api api = new Api(registroInscripcionArchivo, registroConcursoArchivo, proveedorDeFechas);
        new PrimeraVentana(api);
    }
}