package com.emsi.project08.entities;

import com.emsi.project08.enums.CustomerState;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String address;

    @Enumerated(EnumType.STRING)
    private CustomerState customerState = CustomerState.NEW;

    @OneToMany(mappedBy = "customer")
    private List<Order1> orders = new ArrayList<>();
    
    public void setCustomerState(CustomerState customerState) {
    this.customerState = customerState;
}
}