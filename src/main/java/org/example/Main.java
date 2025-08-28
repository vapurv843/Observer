package org.example;

import org.example.Observable.IphoneObervable;
import org.example.Observable.StockObserver;
import org.example.Observer.EmailAlertObserver;
import org.example.Observer.NotificationAlertObserver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StockObserver Iphone = new IphoneObervable();
        NotificationAlertObserver apurv = new EmailAlertObserver("apurv@gmail.com", Iphone);
        NotificationAlertObserver Anjali = new EmailAlertObserver("apurv@gmail.com", Iphone);
        NotificationAlertObserver summu = new EmailAlertObserver("apurv@gmail.com", Iphone);
        Iphone.add(apurv);
        Iphone.add(Anjali);
        Iphone.add(summu);
        Iphone.setStockCount(10);

    }
}