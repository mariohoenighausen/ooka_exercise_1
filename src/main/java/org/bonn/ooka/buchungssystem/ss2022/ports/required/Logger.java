package org.bonn.ooka.buchungssystem.ss2022.ports.required;

import org.bonn.ooka.buchungssystem.ss2022.interfaces.required.Logging;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger implements Logging {
    private static volatile Logger instance = null;

    private Logger(){

    }
    public static Logger getInstance(){
        if(instance == null){
            synchronized (Logger.class){
                if (instance == null){
                    instance = new Logger();
                }
            }
        }
        return instance;
    }
    @Override
    public void log(String methodName, String searchWord) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
        System.out.println(now.format(formatter) + ": Zugriff auf Buchungssystem über Methode "+ methodName + ". Suchwort: " + searchWord);
    }
}
