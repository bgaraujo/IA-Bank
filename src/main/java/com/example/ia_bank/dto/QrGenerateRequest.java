package com.example.ia_bank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QrGenerateRequest {

    private Long destinationAccountId;
    private BigDecimal amount;
}
