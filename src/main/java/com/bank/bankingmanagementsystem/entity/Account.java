package com.bank.bankingmanagementsystem.entity;

/*
 * @Entity
 * Marks this class as a JPA entity so Hibernate maps it to a database table.
 *
 * @Table
 * Specifies the name of the database table.
 *
 * @Data
 * Lombok annotation that automatically generates getters, setters,
 * toString(), equals(), and hashCode() methods.
 *
 * @NoArgsConstructor
 * Generates a default constructor with no parameters.
 *
 * @AllArgsConstructor
 * Generates a constructor with all class fields as parameters.
 */

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Account {
    /*
     * @Id
     * Marks this field as the primary key of the table.
     *
     * @GeneratedValue(strategy = GenerationType.IDENTITY)
     * Automatically generates the primary key value using the
     * database's auto-increment feature.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private double balance;

}
