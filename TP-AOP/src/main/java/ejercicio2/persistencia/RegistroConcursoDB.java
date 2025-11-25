package ejercicio2.persistencia;


import ejercicio2.model.Concurso;
import ejercicio2.model.RegistroConcurso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RegistroConcursoDB implements RegistroConcurso {
    private String url;
    private String user;
    private String password;

    public RegistroConcursoDB(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public Optional<Concurso> obtenerConcurso(int idConcurso) {
        String query = "SELECT * FROM concursos WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idConcurso);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Concurso(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDate("fecha_inicio").toLocalDate(),
                            rs.getDate("fecha_fin").toLocalDate()
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener el concurso", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Concurso> obtenerConcursos() {
        List<Concurso> concursos = new ArrayList<>();
        String query = "SELECT * FROM concursos";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                concursos.add(new Concurso(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_fin").toLocalDate()
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener los concursos", e);
        }
        return concursos;
    }
}
