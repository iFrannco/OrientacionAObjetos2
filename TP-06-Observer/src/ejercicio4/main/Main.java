package ejercicio4.main;

import ejercicio4.database.JDBCRegistroParticipante;
import ejercicio4.model.Concurso;
import ejercicio4.model.NotificarEmail;
import ejercicio4.ui.VentanaPrincipal;

import java.awt.*;
import java.sql.SQLException;

public class Main {
    public static final String CONNSTR = "jdbc:derby:memory:ventas;create=true";
    public static final String USERNAME = "app";
    public static final String PWD = "app";
    public static final String TO = "fcabeza91@gmail.com";


    public static void main(String[] args) throws SQLException {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    inicializarDatabase();
                    var registroParticipante = new JDBCRegistroParticipante(CONNSTR, USERNAME, PWD);
                    var concurso = new Concurso(registroParticipante);
                    concurso.agregarSuscriptor(new NotificarEmail(TO));
                    new VentanaPrincipal(concurso).AgregarParticipante();
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        });
    }

    private static void inicializarDatabase() {
        var jdbc = new SetUpDatabase(CONNSTR,
                USERNAME,
                PWD);
        jdbc.inicializar();
    }
}