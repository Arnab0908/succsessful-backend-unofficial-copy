package com.sprint.orderInventory.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerResponseDTO {
    private Integer customerId;
    private String fullName;
    private String emailAddress;

}