package klu.fsadproject.repository;

import klu.fsadproject.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByPatientEmail(String patientEmail);

    List<Appointment> findByDoctorEmail(String doctorEmail);
}