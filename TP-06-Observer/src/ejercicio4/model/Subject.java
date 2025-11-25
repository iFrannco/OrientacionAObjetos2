package ejercicio4.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    List<Suscriptor> suscriptores;

    public Subject() {
        this.suscriptores = new ArrayList<>();
    }

    public void agregarSuscriptor(Suscriptor suscriptor) {
        suscriptores.add(suscriptor);
    }

    public void notify(Participante participante) {
        for (Suscriptor suscriptor : suscriptores) {
            suscriptor.update(participante);
        }
    }
}
