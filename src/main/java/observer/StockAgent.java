package observer;

import observer.interfaces.Observer;

import java.util.ArrayList;
import java.util.List;

public class StockAgent {

    private List<Observer> observers = new ArrayList<>();
    private double currentPrice;

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void stockMarketUp(double newValue) {
        this.currentPrice = newValue;
        notifyObservers("Stock market went UP to " + newValue);
    }

    public void stockMarketDown(double newValue) {
        this.currentPrice = newValue;
        notifyObservers("Stock market went DOWN to " + newValue);
    }

    private void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

}
