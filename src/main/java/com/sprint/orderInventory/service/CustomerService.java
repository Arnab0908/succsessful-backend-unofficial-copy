package com.sprint.orderInventory.service;

import com.sprint.orderInventory.model.dto.response.CustomerResponseDTO;
import com.sprint.orderInventory.model.entity.Customer;
import com.sprint.orderInventory.model.dto.response.ShipmentCustomerCountDTO;
import com.sprint.orderInventory.repository.CustomerRepository;
import com.sprint.orderInventory.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final ShipmentRepository shipmentRepository;


    private CustomerResponseDTO mapToDTO(Customer customer) {
        return new CustomerResponseDTO(
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getEmailAddress()
        );
    }



    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public Customer getCustomerById(Integer id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public Customer getCustomerByEmail(String email) {
        return customerRepository.findByEmailAddress(email)
                .orElseThrow(() -> new RuntimeException("Customer not found with email: " + email));
    }

    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> searchCustomersByName(String name) {
        return customerRepository.findByFullNameContainingIgnoreCase(name)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public Customer createCustomer(Customer customer) {
        if (customerRepository.findByEmailAddress(customer.getEmailAddress()).isPresent()) {
            throw new RuntimeException("Email already in use!");
        }
        return customerRepository.save(customer);
    }

    @Transactional
    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Transactional
    public void deleteCustomer(Integer id) {
        customerRepository.deleteById(id);
    }



    public List<ShipmentCustomerCountDTO> getShipmentStatusWiseCustomerCount() {
        return shipmentRepository.countCustomersByShipmentStatus();
    }

    public Object getCustomerWithOrders(Integer custId) {
        return getCustomerById(custId);
    }

    public Object getCustomerWithShipments(Integer custId) {
        return getCustomerById(custId);
    }


    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getCustomersWithPendingShipments() {
        return customerRepository.findAll().stream()
                .filter(customer -> customer.getShipments() != null &&
                        customer.getShipments().stream().anyMatch(shipment ->
                                shipment.getShipmentStatus().equalsIgnoreCase("CREATED") ||
                                        shipment.getShipmentStatus().equalsIgnoreCase("SHIPPED") ||
                                        shipment.getShipmentStatus().equalsIgnoreCase("IN-TRANSIT")
                        ))
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getCustomersWithCompletedOrders() {
        return customerRepository.findAll().stream()
                .filter(customer -> customer.getOrders() != null &&
                        customer.getOrders().stream().anyMatch(order ->
                                order.getOrderStatus().equalsIgnoreCase("COMPLETE")
                        ))
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> getCustomersByOrderQuantityRange(Integer min, Integer max) {
        return customerRepository.findAll().stream()
                .filter(customer -> {
                    if (customer.getOrders() == null) return min == 0;
                    int orderCount = customer.getOrders().size();
                    return orderCount >= min && orderCount <= max;
                })
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}