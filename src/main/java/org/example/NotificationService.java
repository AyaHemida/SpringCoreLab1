package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


public class NotificationService {
    private final MessageSender messageSender;

    public NotificationService(@Qualifier("emailMessageSender") MessageSender messageSender){
        this.messageSender = messageSender;
    }

    public void notifyUser(String message){
        messageSender.sendMessage(message);
    }
}
