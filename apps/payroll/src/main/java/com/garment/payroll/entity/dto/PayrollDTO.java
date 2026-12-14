package com.garment.payroll.entity.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PayrollDTO {
    private Long id;
    private Long userId;
    private String employeeName;
    private String period;
    private BigDecimal baseSalary;
    private BigDecimal overtimePay;
    private BigDecimal bonus;
    private BigDecimal deduction;
    private BigDecimal totalSalary;
    private String status;
    private String remark;
}
