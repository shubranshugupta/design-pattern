package observer.impl;

import java.util.List;
import java.util.ArrayList;

import observer.Observable;
import observer.Observer;

public class NotificationObservable implements Observable {
    private final List<Observer> observers;

    public NotificationObservable() {
        observers = new ArrayList<>();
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
    public void notifyObservers(String message) {
        observers.forEach(observer -> notifySafely(observer, message));
    }

    private void notifySafely(Observer observer, String message) {
        try {
            observer.update(message);
        } catch (RuntimeException e) {
            System.err.println(observer.getClass().getSimpleName() + " failed: " + e.getMessage());
        }
    }
    
}
