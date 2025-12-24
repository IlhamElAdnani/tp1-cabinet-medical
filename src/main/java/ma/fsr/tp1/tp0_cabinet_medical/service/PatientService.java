package ma.fsr.tp1.tp0_cabinet_medical.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ma.fsr.tp1.tp0_cabinet_medical.model.Patient;
import ma.fsr.tp1.tp0_cabinet_medical.repository.PatientRepository;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Patient findById(Long id) {
    return patientRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found"));
}

}
