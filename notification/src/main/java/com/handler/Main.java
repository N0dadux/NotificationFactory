package com.handler;

import com.handler.factory.NotificacionFactory;
import com.handler.notifications.Notificacion;

public class Main {
    public static void main(String[] args) {
        Notificacion email = NotificacionFactory.createNotificacion("Email");
        Notificacion sms = NotificacionFactory.createNotificacion("SMS");
        Notificacion wapp = NotificacionFactory.createNotificacion("WhatsApp");

        email.sendNotifitation();
        sms.sendNotifitation();
        wapp.sendNotifitation();
    }
}