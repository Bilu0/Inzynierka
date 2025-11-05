package com.example.puchar.service;

import com.example.puchar.dto.RiderDto;
import java.util.List;

public interface RiderService {
    List<RiderDto> getAllRiders();
    RiderDto getRider(Long id);
    RiderDto createRider(RiderDto dto);

    void deleteRider(Long id);
}

