package klu.fsadproject.controller;

import klu.fsadproject.model.Prescription;
import klu.fsadproject.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @PostMapping
    public Prescription create(@RequestBody Prescription p) {
        return service.save(p);
    }

    @GetMapping
    public List<Prescription> getAll() {
        return service.getAll();
    }
}