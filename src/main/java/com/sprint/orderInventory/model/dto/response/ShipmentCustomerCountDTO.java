package com.sprint.orderInventory.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentCustomerCountDTO {
    private String shipmentStatus;
    private Long customerCount;
}