package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {

    private List<Observer> suscriptores = new ArrayList<>();

    void addObserver(Observer observer) {
        suscriptores.add(observer);
    }

    void removeObserer(Observer observer) {
        suscriptores.remove(observer);
    }

    void notifyObserver(String temperatura) {
        for (Observer observer : suscriptores) {
            observer.update(temperatura);
        }
    }
}
