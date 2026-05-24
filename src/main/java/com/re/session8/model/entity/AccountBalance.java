package com.re.session8.model.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "account_balance")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountBalance {

    @Id
    private String username;

    private Double cashAvailable;
}
