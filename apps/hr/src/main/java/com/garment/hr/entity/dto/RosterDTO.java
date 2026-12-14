package com.garment.hr.entity.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class RosterDTO {
    private Long id;
    private Long userId;
    private String employeeName;
    private LocalDate scheduleDate;
    private String shift;
    private LocalTime startTime;
    private LocalTime endTime;
    private String department;
    private String position;
    private String remark;
}
