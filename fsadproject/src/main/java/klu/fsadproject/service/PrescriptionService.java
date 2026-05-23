package klu.fsadproject.service;

import klu.fsadproject.model.Prescription;
import klu.fsadproject.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrescriptionService {

    @Autowired
    private PrescriptionRepository repo;

    public Prescription save(Prescription p) {
        return repo.save(p);
    }

    public List<Prescription> getAll() {
        return repo.findAll();
    }
}