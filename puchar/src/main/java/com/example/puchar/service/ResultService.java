package com.example.puchar.service;

import com.example.puchar.dto.ResultDto;
import java.util.List;

public interface ResultService {
    List<ResultDto> getAllResults();
    List<ResultDto> getResultsByRiderId(Integer riderId);
    ResultDto createResult(ResultDto dto);
}
