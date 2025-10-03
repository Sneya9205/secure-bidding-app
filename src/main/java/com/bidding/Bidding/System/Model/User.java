package com.bidding.Bidding.System.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="customer")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String name;
    private String email;
    private String phone;
    @Column(nullable = false)
    @JsonProperty(access= JsonProperty.Access.WRITE_ONLY)
    private String passwordHash;
    private LocalDateTime createdAt;
    private String role;
    private BigDecimal wallet;
    private Boolean isActive;

}
