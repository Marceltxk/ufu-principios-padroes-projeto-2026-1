import java.util.ArrayList;
import java.util.List;

public class CET implements Subject {

    private List<Observer> observers = new ArrayList<>();

    private double temperatura;
    private double umidade;
    private double vento;

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {

        for (Observer observer : observers) {
            observer.update(temperatura, umidade, vento);
        }

    }

    public void setMedidas(double temperatura, double umidade, double vento) {
        
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.vento = vento;

        notifyObservers();
    }

}