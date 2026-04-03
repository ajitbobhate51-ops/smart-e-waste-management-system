package com.ewaste.service;

// ✅ YE SARE IMPORTS DALO
import com.ewaste.model.EwasteRequest;
import com.ewaste.model.User;
import com.ewaste.repository.RequestRepository;
import com.ewaste.dto.RequestDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private UserService userService;

    public EwasteRequest createRequest(RequestDto requestDto) {
        User currentUser = userService.getCurrentUser();

        EwasteRequest request = new EwasteRequest();
        request.setUser(currentUser);
        request.setDeviceType(requestDto.getDeviceType());
        request.setBrand(requestDto.getBrand());
        request.setQuantity(requestDto.getQuantity());
        request.setPickupAddress(requestDto.getPickupAddress());
        request.setPickupDate(requestDto.getPickupDate());
        request.setStatus("PENDING");

        return requestRepository.save(request);
    }

    public List<EwasteRequest> getCurrentUserRequests() {
        User currentUser = userService.getCurrentUser();
        return requestRepository.findByUser(currentUser);
    }

    public EwasteRequest getRequestById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    public List<EwasteRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public EwasteRequest updateRequestStatus(Long id, String status) {
        EwasteRequest request = getRequestById(id);
        request.setStatus(status);
        return requestRepository.save(request);
    }

    public long getPendingRequestsCount() {
        return requestRepository.countByStatus("PENDING");
    }

    public long getCompletedRequestsCount() {
        return requestRepository.countByStatus("COMPLETED");
    }
}