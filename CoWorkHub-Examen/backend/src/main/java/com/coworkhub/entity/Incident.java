package com.coworkhub.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidents", uniqueConstraints = @UniqueConstraint(name = "uk_incidents_booking", columnNames = "booking_id"))
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    public IncidentType type;

    @Column(nullable = false, length = 500)
    public String description;

    @Column(nullable = false)
    public LocalDateTime createdAt;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    public Booking booking;

    public Incident() {
    }
}
