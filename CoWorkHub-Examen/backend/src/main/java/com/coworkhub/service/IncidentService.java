package com.coworkhub.service;

import com.coworkhub.dto.IncidentDtos.CreateIncidentRequest;
import com.coworkhub.dto.IncidentDtos.IncidentResponse;
import com.coworkhub.dto.IncidentDtos.IncidentSummary;
import org.springframework.security.core.Authentication;
import java.util.List;

public interface IncidentService {
    IncidentResponse report(Long bookingId, CreateIncidentRequest request, Authentication authentication);
    List<IncidentResponse> listByRoom(Long roomId);
    IncidentSummary summaryByRoom(Long roomId);
}
