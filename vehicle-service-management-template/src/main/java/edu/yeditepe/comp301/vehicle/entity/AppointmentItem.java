package edu.yeditepe.comp301.vehicle.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.*;

import java.math.*;

@Entity
public class AppointmentItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    @Column (nullable = false)
    private String description;
    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Long partId;
    @NotNull
    @Min(1)
    @Column(nullable = false)
    private Integer quantity;
    @NotNull
    @DecimalMin("0.0")
    @Column(nullable = false,precision = 12, scale = 2)
    private BigDecimal unitPrice;
    @JsonIgnore
    @ManyToOne(optional = false)
    @JoinColumn(name = "appointment_id")
    private ServiceAppointment appointment;

    protected AppointmentItem() {
    }

    public AppointmentItem(String d, Long p, Integer q, BigDecimal u) {
        description = d;
        partId = p;
        quantity = q;
        unitPrice = u;
    }

    void setAppointment(ServiceAppointment a) {
        appointment = a;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public Long getPartId() {
        return partId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}