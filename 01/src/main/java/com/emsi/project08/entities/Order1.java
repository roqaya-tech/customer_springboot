package com.emsi.project08.entities;

import com.emsi.project08.enums.OrderState;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order1 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date creationDate;
    @Builder.Default
    private OrderState orderState =  OrderState.NEW;

    @OneToMany(mappedBy = "order2")
    private List<OrderDetails> orderDetails2 = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "order3")
    private List<Payment> payments   = new ArrayList<>();

}
