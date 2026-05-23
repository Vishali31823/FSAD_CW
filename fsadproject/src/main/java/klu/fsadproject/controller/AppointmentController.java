package klu.fsadproject.controller;

import klu.fsadproject.model.Appointment;
import klu.fsadproject.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    // ✅ PATIENT BOOK
    @PostMapping("/book")
    public Appointment book(@RequestBody Appointment a) {
        return service.saveAppointment(a);
    }

    // ✅ PATIENT VIEW
    @GetMapping("/patient/{email}")
    public List<Appointment> getPatientAppointments(@PathVariable String email) {
        return service.getByPatient(email);
    }

    // ✅ DOCTOR VIEW
    @GetMapping("/doctor/{email}")
    public List<Appointment> getDoctorAppointments(@PathVariable String email) {
        return service.getByDoctor(email);
    }

    // ✅ DOCTOR ADD PRESCRIPTION
    @PutMapping("/prescription/{id}")
    public Appointment addPrescription(@PathVariable Long id, @RequestBody Appointment req) {
        return service.addPrescription(id, req.getPrescription());
    }
}