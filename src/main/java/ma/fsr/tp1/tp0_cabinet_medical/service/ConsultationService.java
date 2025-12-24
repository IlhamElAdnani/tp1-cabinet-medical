package ma.fsr.tp1.tp0_cabinet_medical.service;

import ma.fsr.tp1.tp0_cabinet_medical.model.Consultation;
import ma.fsr.tp1.tp0_cabinet_medical.repository.ConsultationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;

    public ConsultationService(ConsultationRepository consultationRepository) {
        this.consultationRepository = consultationRepository;
    }

    public Consultation createConsultation(Consultation consultation) {
        return consultationRepository.save(consultation);
    }

    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    public Consultation getConsultationById(Long id) {
        Optional<Consultation> optional = consultationRepository.findById(id);
        return optional.orElse(null);
    }

    public void deleteConsultation(Long id) {
        consultationRepository.deleteById(id);
    }
}
