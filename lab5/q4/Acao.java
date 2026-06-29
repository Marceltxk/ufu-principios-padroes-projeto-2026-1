import java.util.ArrayList;
import java.util.List;

public class Acao implements Subject {

    private String nome;
    private double preco;

    private List<Observer> observers = new ArrayList<>();

    public Acao(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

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
            observer.update(nome, preco);
        }

    }

    public void setPreco(double preco) {
        this.preco = preco;
        notifyObservers();
    }

}