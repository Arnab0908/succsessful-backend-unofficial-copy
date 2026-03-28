package com.sprint.orderInventory.model.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class OrderInventoryDetailsDTO {

    private String productName;
    private String customerName;
    private String storeName;
    private String physicalAddress;
    private String shipmentStatus;
    private BigDecimal totalAmount;


    public OrderInventoryDetailsDTO(String productName, String customerName,
                                    String storeName, String physicalAddress,
                                    String shipmentStatus, BigDecimal totalAmount) {
        this.productName = productName;
        this.customerName = customerName;
        this.storeName = storeName;
        this.physicalAddress = physicalAddress;
        this.shipmentStatus = shipmentStatus;
        this.totalAmount = totalAmount != null ? totalAmount : BigDecimal.ZERO;
    }

    public OrderInventoryDetailsDTO(String productName, String customerName,
                                    String storeName, String physicalAddress,
                                    String shipmentStatus, Double totalAmount) {
        this.productName = productName;
        this.customerName = customerName;
        this.storeName = storeName;
        this.physicalAddress = physicalAddress;
        this.shipmentStatus = shipmentStatus;
        this.totalAmount = totalAmount != null ? BigDecimal.valueOf(totalAmount) : BigDecimal.ZERO;
    }

    public OrderInventoryDetailsDTO(String productName, String customerName,
                                    String storeName, String physicalAddress,
                                    String shipmentStatus, Integer totalAmount) {
        this.productName = productName;
        this.customerName = customerName;
        this.storeName = storeName;
        this.physicalAddress = physicalAddress;
        this.shipmentStatus = shipmentStatus;
        this.totalAmount = totalAmount != null ? new BigDecimal(totalAmount) : BigDecimal.ZERO;
    }
}
