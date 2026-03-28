package com.sprint.orderInventory.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentProductCountDTO {
    private String shipmentStatus;
    private Long productsSold;
}