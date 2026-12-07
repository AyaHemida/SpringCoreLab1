package org.example;

public class EmailMessageSender implements MessageSender{
    @Override
    public void sendMessage(String message) {
        System.out.println("Email message sent" + message);
    }
}
