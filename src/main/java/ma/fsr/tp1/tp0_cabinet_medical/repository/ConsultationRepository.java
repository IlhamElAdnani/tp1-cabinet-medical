package ma.fsr.tp1.tp0_cabinet_medical.repository;

import ma.fsr.tp1.tp0_cabinet_medical.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {}

