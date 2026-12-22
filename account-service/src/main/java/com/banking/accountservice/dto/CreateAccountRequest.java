package com.banking.accountservice.dto;

import java.math.BigDecimal;

import com.banking.accountservice.entity.AccountType;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateAccountRequest {

    @NotBlank(message="Account holder name is required.")
    private String accountHolderName;

    @NotBlank(message="Phone number is required.")
    private String phone;

    @NotBlank(message="E-mail address is required.")
    @Email(message="Invalid e-mail format.")
    private String email;

    @NotNull(message="Account type is required.")
    private AccountType accountType;

    @NotNull(message="Initial deposit is required.")
    @Positive(message="Initial depost must be more than zero.")
    private BigDecimal initialDeposit;

}
