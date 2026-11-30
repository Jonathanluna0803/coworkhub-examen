package com.coworkhub.service;

import com.coworkhub.dto.IncidentDtos.CreateIncidentRequest;
import com.coworkhub.dto.IncidentDtos.IncidentResponse;
import com.coworkhub.dto.IncidentDtos.IncidentSummary;
import com.coworkhub.entity.Booking;
import com.coworkhub.entity.Enums;
import com.coworkhub.entity.Incident;
import com.coworkhub.entity.IncidentType;
import com.coworkhub.repository.BookingRepository;
import com.coworkhub.repository.IncidentRepository;
import com.coworkhub.repository.RoomRepository;
import com.coworkhub.repository.UserAccountRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class IncidentServiceImpl implements IncidentService {
    private final IncidentRepository incidents;
    private final BookingRepository bookings;
    private final RoomRepository rooms;
    private final UserAccountRepository users;
    private final Clock clock;

    public IncidentServiceImpl(IncidentRepository incidents, BookingRepository bookings, RoomRepository rooms, UserAccountRepository users, Clock clock) {
        this.incidents = incidents;
        this.bookings = bookings;
        this.rooms = rooms;
        this.users = users;
        this.clock = clock;
    }

    @Override
    @Transactional
    public IncidentResponse report(Long bookingId, CreateIncidentRequest request, Authentication authentication) {
        Booking booking = bookings.findById(bookingId).orElseThrow(() -> new NoSuchElementException("Reserva no encontrada"));
        Long memberId = users.findByUsername(authentication.getName()).map(user -> user.member == null ? null : user.member.id).orElse(null);
        if (memberId == null || !memberId.equals(booking.member.id)) {
            throw new AccessDeniedException("Un miembro solo puede reportar incidencias de sus propias reservas");
        }
        if (booking.status != Enums.BookingStatus.CONFIRMED && booking.status != Enums.BookingStatus.COMPLETED) {
            throw new IncidentConflictException("EX-01", "Solo se permiten incidencias para reservas CONFIRMED o COMPLETED");
        }
        if (incidents.existsByBookingId(bookingId)) {
            throw new IncidentConflictException("EX-02", "La reserva ya tiene una incidencia registrada");
        }
        Incident incident = new Incident();
        incident.booking = booking;
        incident.type = request.tipo();
        incident.description = request.descripcion().trim();
        incident.createdAt = LocalDateTime.now(clock);
        try {
            return response(incidents.saveAndFlush(incident));
        } catch (DataIntegrityViolationException exception) {
            throw new IncidentConflictException("EX-02", "La reserva ya tiene una incidencia registrada");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<IncidentResponse> listByRoom(Long roomId) {
        requireRoom(roomId);
        return incidents.findByBookingRoomIdOrderByCreatedAtDesc(roomId).stream().map(this::response).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public IncidentSummary summaryByRoom(Long roomId) {
        requireRoom(roomId);
        Map<IncidentType, Long> byType = new EnumMap<>(IncidentType.class);
        for (Object[] row : incidents.countByTypeForRoom(roomId)) {
            byType.put((IncidentType) row[0], (Long) row[1]);
        }
        long total = byType.values().stream().mapToLong(Long::longValue).sum();
        return new IncidentSummary(roomId, total, byType);
    }

    private void requireRoom(Long roomId) {
        if (!rooms.existsById(roomId)) {
            throw new NoSuchElementException("Sala no encontrada");
        }
    }

    private IncidentResponse response(Incident incident) {
        return new IncidentResponse(incident.id, incident.booking.id, incident.type, incident.description, incident.createdAt);
    }
}
