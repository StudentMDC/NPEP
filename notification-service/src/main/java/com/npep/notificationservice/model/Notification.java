package com.npep.notificationservice.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq")
    @SequenceGenerator(name = "seq", sequenceName = "seq_notification_id", allocationSize = 1)
    private Integer id;

    private Integer userId;
    private String message;

    @Column(name = "is_read", nullable = false)
    private boolean isRead = false;
//    @Enumerated(EnumType.STRING)
//    private NotificationType type;
//    public enum NotificationType {
//        EMAIL,
//        SMS,
//        PUSH
//    }

    @CreationTimestamp
    @Column(updatable = false, name = "created_at")
    private Date createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Date updatedAt;
}
