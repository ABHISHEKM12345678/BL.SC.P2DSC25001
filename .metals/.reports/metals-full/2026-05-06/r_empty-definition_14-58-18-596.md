error id: file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/Entity/Notification.java:java/time/LocalDateTime#
file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/Entity/Notification.java
empty definition using pc, found symbol in pc: java/time/LocalDateTime#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 418
uri: file:///C:/Users/HP/Downloads/vehicle-scheduler/vehicle-scheduler/src/main/java/com/example/vehicle_scheduler/Entity/Notification.java
text:
```scala
package com.example.vehicle_scheduler.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String title;
    private String message;

    private boolean isRead = false;

    private Long studentId;

    private LocalDa@@teTime createdAt = LocalDateTime.now();

    // Getters and Setters
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: java/time/LocalDateTime#