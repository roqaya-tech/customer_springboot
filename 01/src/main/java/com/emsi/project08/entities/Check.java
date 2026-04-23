package com.emsi.project08.entities;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("CHECK")
public class Check extends Payment {
    private String bankName;
    private String bankId;
}