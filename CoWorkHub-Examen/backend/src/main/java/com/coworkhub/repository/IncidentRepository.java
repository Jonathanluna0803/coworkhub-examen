package com.coworkhub.repository;

import com.coworkhub.entity.Incident;
import com.coworkhub.entity.IncidentType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
    boolean existsByBookingId(Long bookingId);

    @EntityGraph(attributePaths = {"booking"})
    List<Incident> findByBookingRoomIdOrderByCreatedAtDesc(Long roomId);

    @Query("select i.type, count(i) from Incident i where i.booking.room.id = :roomId group by i.type")
    List<Object[]> countByTypeForRoom(@Param("roomId") Long roomId);
}
