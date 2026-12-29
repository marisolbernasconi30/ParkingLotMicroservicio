package com.example.customer_service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.customer_service.entity.Customer;
import com.example.customer_service.repository.CustomerRepository;
import com.example.customer_service.dto.CustomerDTO;

@Service

public class CustomerService {
    
    private final CustomerRepository CustomerRepository;


    public CustomerService(CustomerRepository CustomerRepository) {
        this.CustomerRepository = CustomerRepository;
    }

    public CustomerDTO createCustomer(CustomerDTO CustomerDTO) {
        // Convert CustomerDTO to Customer entity
        Customer Customer = new Customer();
        Customer.setIdCustomer(CustomerDTO.getIdCustomer());
        Customer.setName(CustomerDTO.getName());
        Customer.setLastname(CustomerDTO.getLastname());
        Customer.setPhone(CustomerDTO.getPhone());
        Customer.setVehiclePlate(CustomerDTO.getVehiclePlate());

        // Save the Customer entity to the database
        Customer savedCustomer = CustomerRepository.save(Customer);

        // Convert the saved Customer entity back to CustomerDTO
        CustomerDTO savedCustomerDTO = new CustomerDTO();
        savedCustomerDTO.setIdCustomer(savedCustomer.getIdCustomer());
        savedCustomerDTO.setName(savedCustomer.getName());
        savedCustomerDTO.setLastname(savedCustomer.getLastname());
        savedCustomerDTO.setPhone(savedCustomer.getPhone());
        savedCustomerDTO.setVehiclePlate(savedCustomer.getVehiclePlate());

        return savedCustomerDTO;
    }

    public List<Customer> getAllCustomers() { //@GetMapping("/all")
        return CustomerRepository.findAll();
    }

    public Customer getCustomerById(Long idCustomer) { //@GetMapping("/readId/{idCustomer}")
        return CustomerRepository.findById(idCustomer).orElseThrow(() -> new RuntimeException("Id for Customer not found"));
    }

    public Optional<Customer> getCustomerByVehiclePlate(String vehiclePlate) { //@GetMapping("/readVehiclePlate/{vehiclePlate}")
        return CustomerRepository.findByVehiclePlate(vehiclePlate);
    }

    public Customer updateCustomer(Long idCustomer, Customer Customer) { //  @PutMapping("/update/{idCustomer}")
        Customer existingCustomer = CustomerRepository.findById(idCustomer).orElseThrow(() -> new RuntimeException("Customer not found"));
        existingCustomer.setName(Customer.getName());
        existingCustomer.setLastname(Customer.getLastname());
        existingCustomer.setPhone(Customer.getPhone());
        existingCustomer.setVehiclePlate(Customer.getVehiclePlate());
        return CustomerRepository.save(existingCustomer);
         
    }

    public void deleteCustomer(Long idCustomer) {
        Customer existingCustomer = CustomerRepository.findById(idCustomer).orElseThrow(() -> new RuntimeException("Customer not found"));
        CustomerRepository.delete(existingCustomer);
    }

}
