package com.henrychristian;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Clock {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy");

    public void displayCurrentTime() {
        while (true) {
            Date now = new Date();
            System.out.println(dateFormat.format(now));
            try {
                Thread.sleep(1000); // Update every 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

