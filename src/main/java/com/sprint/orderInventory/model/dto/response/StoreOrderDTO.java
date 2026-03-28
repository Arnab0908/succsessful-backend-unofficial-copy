package com.sprint.orderInventory.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StoreOrderDTO {
    private Integer orderId;
    private String orderStatus;
    private String storeName;
    private String webAddress;
}