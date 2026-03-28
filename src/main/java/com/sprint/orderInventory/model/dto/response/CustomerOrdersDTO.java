package com.sprint.orderInventory.model.dto.response;

import com.sprint.orderInventory.model.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOrdersDTO {
    private Integer customerId;
    private String fullName;
    private String emailAddress;
    private List<Order> orders;
}