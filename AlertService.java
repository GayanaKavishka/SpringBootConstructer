package com.example.demo;

public abstract class AlertService {

    private Notifier notifier;

    public AlertService(Notifier notifier) {
        this.notifier = notifier;
    }
}
