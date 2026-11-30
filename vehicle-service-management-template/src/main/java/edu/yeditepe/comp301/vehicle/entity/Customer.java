package edu.yeditepe.comp301.vehicle.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Entity
@Table(name = "Customers")
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "full name is required")
    @Column(nullable = false)
    private String fullName;

    @Email(message = "email must be valid")
    @NotBlank(message = "email is required")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "phone is required")
    @Column(nullable = false)
    private String phone;

    @JsonIgnore
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehicle> vehicles = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "customer",  cascade = CascadeType.ALL)
    private List<ServiceAppointment> appointments = new ArrayList<>();

    protected Customer() {
    }

    public Customer(String n, String e, String p) {
        this.fullName = n;
        this.email = e;
        this.phone = p;
    }



    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
