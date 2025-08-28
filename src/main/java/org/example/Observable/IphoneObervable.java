package org.example.Observable;

import org.example.Observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObervable implements StockObserver{
    List<NotificationAlertObserver> observerList = new ArrayList<>();
    int stockCount = 0;

    @Override
    public void add(NotificationAlertObserver observer) {
        observerList.add(observer);
    }

    @Override
    public void remove(NotificationAlertObserver observer) {
        observerList.remove(observer);
    }


    public void notifyObservers(){
        for(NotificationAlertObserver obs : observerList){
            obs.update();
        }
    }

    public void setStockCount(int newStockAdded){
        if(newStockAdded > 0){
            this.stockCount += newStockAdded;
            notifyObservers();
        }
    }

    @Override
    public int getStockCount() {
        return stockCount;
    }


}
