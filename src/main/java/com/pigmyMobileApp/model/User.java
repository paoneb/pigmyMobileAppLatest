package com.pigmyMobileApp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "user")
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class User {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "account_number")
    private String accountNumber;


    @Column(name = "current_balance")
    private long currentBalance;

    @Column(name = "last_deposit_date")
    private String lastDepositDate;

    @Column
    private String schemeId;

    @Column
    private Integer agentCode;

    @Column
    private String bankCode;

    @Column
    private String mobilenumber;

    @Column
    @JsonIgnore
    private LocalDate createdDate;

    @Column
    @JsonIgnore
    private LocalDateTime lastUploadDate;

}