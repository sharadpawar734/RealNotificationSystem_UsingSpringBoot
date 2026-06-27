package com.example.RealTimeNotificationSystem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Notification {

    public Notification(String message){
        this.message = message;
        this.timeStamp = System.currentTimeMillis();
    }

    private String message;
    private  long timeStamp;
}
