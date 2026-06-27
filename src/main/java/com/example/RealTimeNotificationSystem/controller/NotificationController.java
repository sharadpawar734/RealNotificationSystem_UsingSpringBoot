package com.example.RealTimeNotificationSystem.controller;

import com.example.RealTimeNotificationSystem.Notification;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

import java.time.Duration;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final Sinks.Many<Notification> notificationSinks =
            Sinks.many().multicast().onBackpressureBuffer();
//
//    @GetMapping("/send")
//    public String publishNotification(@RequestParam String message) {
//
//        Notification notification = new Notification(message);
//
//        System.out.println("Sending Notification: " + message);
//
//        notificationSinks.tryEmitNext(notification);
//
//        return "Notification Sent : " + message;
//    }

    @GetMapping("/send")
    public String publishNotification(@RequestParam String message) {

        Notification notification = new Notification(message);

        Sinks.EmitResult result =
                notificationSinks.tryEmitNext(notification);

        System.out.println("Notification Sent: " + message);
        System.out.println("Emit Result: " + result);

        return "Notification Sent : " + message;
    }

    @GetMapping(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> streamNotifications() {
        return Flux.interval(Duration.ofSeconds(1))
                .map(i -> "Notification " + i);
    }
}