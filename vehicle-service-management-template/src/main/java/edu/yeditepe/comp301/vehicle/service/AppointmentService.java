package edu.yeditepe.comp301.vehicle.service;

import edu.yeditepe.comp301.vehicle.client.PartsInventoryClient;
import edu.yeditepe.comp301.vehicle.entity.*;
import edu.yeditepe.comp301.vehicle.repository.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.*;
import java.util.*;

@Service
public class AppointmentService {
    private final CustomerRepository customers;
    private final VehicleRepository vehicles;
    private final ServiceAppointmentRepository appointments;
    private final PartsInventoryClient inventory;

    public AppointmentService(CustomerRepository c, VehicleRepository v, ServiceAppointmentRepository a, PartsInventoryClient i) {
        customers = c;
        vehicles = v;
        appointments = a;
        inventory = i;
    }
    // TODO: create/retrieve appointment, validate customer/vehicle ownership, check every part remotely, calculate server-side totals and persist only if all stock checks pass. public List<ServiceAppointment> byCustomer(Long id){return appointments.findByCustomerIdJpql(id);} public List<ServiceAppointment> byVehicle(Long id){return appointments.findByVehicleOrdered(id);} public BigDecimal totalForCustomer(Long id){return appointments.totalByCustomer(id);}
    @Transactional(readOnly = true)
    public ServiceAppointment getAppointmentDetails(Long id) {

        return appointments.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Appointment not found"));
    }
    public List<ServiceAppointment> byCustomer(Long id) {
        return appointments.findByCustomerIdJpql(id);
    }
    public List<ServiceAppointment> byVehicle(Long id) {
        return appointments.findByVehicleOrdered(id);
    }
    public BigDecimal totalForCustomer(Long id) {
        return appointments.totalByCustomer(id);
    }
  }