package ma.fsr.tp1.tp0_cabinet_medical.repository;


import ma.fsr.tp1.tp0_cabinet_medical.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {}
