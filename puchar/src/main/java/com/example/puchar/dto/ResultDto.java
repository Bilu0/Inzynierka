package com.example.puchar.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultDto {
    private Integer id;
    private String imie;
    private String nazwisko;
    private Integer punkty;
}
