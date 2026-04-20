package com.handler.factory;

import com.handler.notifications.Notificacion;
import com.handler.notifications.NotificacionEmail;
import com.handler.notifications.NotificacionSMS;
import com.handler.notifications.NotificacionWhatsapp;

public class NotificacionFactory {
          
          public static Notificacion createNotificacion(String type){
                    if(type.equals("Email")){
                              return new NotificacionEmail();
                    }
                    else if(type.equals("SMS")){
                              return new NotificacionSMS();
                    }
                    else if (type.equals("WhatsApp")){
                              return new NotificacionWhatsapp();
                    }
                    else{
                              throw new IllegalArgumentException("No existe el tipo de notificacion "+ type);
                    }
          }

}
