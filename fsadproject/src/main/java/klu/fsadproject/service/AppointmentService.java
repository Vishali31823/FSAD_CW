package klu.fsadproject.service;

import klu.fsadproject.model.Appointment;
import klu.fsadproject.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    public Appointment saveAppointment(Appointment a) {
        return repo.save(a);
    }

    public List<Appointment> getByPatient(String email) {
        return repo.findByPatientEmail(email);
    }

    public List<Appointment> getByDoctor(String email) {
        return repo.findByDoctorEmail(email);
    }

    public Appointment addPrescription(Long id, String prescription) {
        Appointment a = repo.findById(id).orElse(null);
        if (a != null) {
            a.setPrescription(prescription);
            return repo.save(a);
        }
        return null;
    }
}