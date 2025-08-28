package org.example.Observer;

import org.example.Observable.StockObserver;

public class EmailAlertObserver implements NotificationAlertObserver{

    String emailId;
    StockObserver stockObserver;
    public EmailAlertObserver(String emailId, StockObserver stockObserver){
        this.emailId = emailId;
        this.stockObserver = stockObserver;
    }

    @Override
    public void update() {
        if(stockObserver.getStockCount() > 0){
            sendEmail(emailId, "Stock is available");
        }
    }

    public void sendEmail(String emailId, String message){
        System.out.println("Email sent to " + emailId + " with message " + message);
    }
}
