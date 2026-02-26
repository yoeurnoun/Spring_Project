package com.yoeurnoun.customers.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CustomerDto {
    private String customerNo;
    @NotBlank(message = "Customer Name is required")
    private String firstName;
    private String lastName;
    private String gender;
    private String dateOfBirth;
    private String address;
    private String residentType;
    private String customerType;
    private String customerStatus;
    private String phoneNo;
    private String customerName;
    private String registerBy;
    private String registerBranch;
    private String modifyBy;
}
